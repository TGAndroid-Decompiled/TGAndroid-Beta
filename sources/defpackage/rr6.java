package defpackage;

import android.hardware.Camera;
import android.widget.TextView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraInfo;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
public final class rr6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public rr6(uv2 uv2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = uv2Var;
        this.e = hashMap;
        this.f = hashMap2;
        this.b = z;
        this.h = hashMap3;
        this.d = arrayList;
        this.n = hashMap4;
        this.r = zArr;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ot6 ot6Var = (ot6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                ej6 ej6Var = (ej6) this.n;
                ej6 ej6Var2 = (ej6) this.r;
                ot6Var.getMessagesController().j4((ArrayList) this.d, z7);
                ot6Var.getMessagesController().c4((ArrayList) this.e, z7);
                int size = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                    if ((y57.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (y57.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i4++;
                    }
                    int i6 = ot6Var.currentAccount;
                    if (i4 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(new y57(i6, message, ej6Var, ej6Var2, false, z));
                }
                gl.d3(new ds6(ot6Var, arrayList2, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                uv2 uv2Var = (uv2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList3 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                uv2Var.a0 = (HashMap) this.e;
                uv2Var.Z = (HashMap) this.f;
                uv2Var.e = false;
                uv2Var.r = true;
                if (z8) {
                    uv2Var.h = true;
                }
                if (!uv2Var.x.isEmpty() && uv2Var.h) {
                    uv2Var.c(uv2Var.x, null, null, null);
                    uv2Var.x.clear();
                }
                gl.d3(new gv2(uv2Var, hashMap, arrayList3, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.d(new yu2(uv2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                d51 d51Var = (d51) this.c;
                c cVar = (c) this.d;
                x55 x55Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                s55 s55Var = (s55) this.f;
                TextView textView = (TextView) this.h;
                de0 de0Var = (de0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    d51Var.setEnabled((!cVar.M() || cVar.x() == null || cVar.D() == null || d51Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList4 = x55Var.d;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj = arrayList4.get(i7);
                        i7++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            s55Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = s55Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !s55Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d51Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(sc6.V(null, null, 2131742803, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        de0Var.q(io5.p(g0d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(sc6.a0(str, str, 2131742625, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748525;
                    } else {
                        i2 = 2131742615;
                    }
                    textView2.setText(sc6.M0(i2, str));
                    return;
                } else {
                    x55Var.getClass();
                    if (x55.w(s55Var)) {
                        i = 2131742804;
                    } else {
                        i = 2131742806;
                    }
                    textView2.setText(sc6.M0(i, str));
                    return;
                }
            case 4:
                v27 v27Var = (v27) this.c;
                String str2 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                rg7 rg7Var = (rg7) this.n;
                String str4 = (String) this.r;
                a37 a37Var = v27Var.W;
                if (str2.equals(v27Var.s0)) {
                    v27Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        v27Var.T(false, user, str2, str3);
                    } else if (a37Var != null) {
                        a37Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            rg7Var.w1(str4, tL_messages_botResults);
                        }
                        v27Var.t0 = tL_messages_botResults.next_offset;
                        if (v27Var.U == null) {
                            v27Var.U = tL_messages_botResults.switch_pm;
                        }
                        v27Var.V = tL_messages_botResults.switch_webview;
                        int i8 = 0;
                        while (i8 < tL_messages_botResults.results.size()) {
                            TLRPC.BotInlineResult botInlineResult = tL_messages_botResults.results.get(i8);
                            if (!(botInlineResult.document instanceof TLRPC.TL_document) && !(botInlineResult.photo instanceof TLRPC.TL_photo) && !"game".equals(botInlineResult.type) && botInlineResult.content == null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageMediaAuto)) {
                                tL_messages_botResults.results.remove(i8);
                                i8--;
                            }
                            botInlineResult.query_id = tL_messages_botResults.query_id;
                            i8++;
                        }
                        if (v27Var.S != null && str3.length() != 0) {
                            v27Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                v27Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            v27Var.S = tL_messages_botResults.results;
                            v27Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        di6 di6Var = v27Var.q0;
                        if (di6Var != null) {
                            gl.r(di6Var);
                            v27Var.q0 = null;
                        }
                        v27Var.J = null;
                        v27Var.B0 = null;
                        v27Var.y = null;
                        v27Var.E = null;
                        v27Var.K = null;
                        v27Var.R = null;
                        v27Var.N = null;
                        v27Var.O = null;
                        v27Var.L = null;
                        v27Var.Q = null;
                        v27Var.p0 = false;
                        if (v27Var.S.isEmpty() && v27Var.U == null && v27Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        a37Var.a(z5);
                        if (z4) {
                            i3 = (v27Var.U == null && v27Var.V == null) ? 1 : 1;
                            v27Var.g(((v27Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            v27Var.p((v27Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        v27Var.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                eaa eaaVar = (eaa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z11 = this.b;
                y57 y57Var = (y57) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                cv1 cv1Var = (cv1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.d0(password);
                    eaaVar.m0(z11, y57Var, keyboardButtonProto, twoStepVerificationActivity.c0(), twoStepVerificationActivity, cv1Var);
                    return;
                }
                return;
        }
    }

    public rr6(eaa eaaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, y57 y57Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var) {
        this.a = (byte) 5;
        this.c = eaaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = y57Var;
        this.n = keyboardButtonProto;
        this.r = cv1Var;
    }

    public rr6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = serializable;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.h = serializable2;
        this.n = obj4;
        this.r = obj5;
    }

    public rr6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
        this.a = (byte) 1;
        this.c = cameraController;
        this.d = camera;
        this.e = cameraSession;
        this.b = z;
        this.f = file;
        this.h = cameraInfo;
        this.n = videoTakeCallback;
        this.r = runnable;
    }

    public rr6(boolean z, d51 d51Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, s55 s55Var, TextView textView, de0 de0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = d51Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = s55Var;
        this.h = textView;
        this.n = de0Var;
        this.r = textView2;
    }
}
