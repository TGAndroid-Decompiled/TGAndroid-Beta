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
public final class us6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public us6(wv2 wv2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = wv2Var;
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
                qu6 qu6Var = (qu6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                ik6 ik6Var = (ik6) this.n;
                ik6 ik6Var2 = (ik6) this.r;
                qu6Var.getMessagesController().j4((ArrayList) this.d, z7);
                qu6Var.getMessagesController().c4((ArrayList) this.e, z7);
                int size = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                    if ((a77.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (a77.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i4++;
                    }
                    int i6 = qu6Var.currentAccount;
                    if (i4 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(new a77(i6, message, ik6Var, ik6Var2, false, z));
                }
                hl.d3(new ft6(qu6Var, arrayList2, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                wv2 wv2Var = (wv2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList3 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                wv2Var.a0 = (HashMap) this.e;
                wv2Var.Z = (HashMap) this.f;
                wv2Var.e = false;
                wv2Var.r = true;
                if (z8) {
                    wv2Var.h = true;
                }
                if (!wv2Var.x.isEmpty() && wv2Var.h) {
                    wv2Var.c(wv2Var.x, null, null, null);
                    wv2Var.x.clear();
                }
                hl.d3(new iv2(wv2Var, hashMap, arrayList3, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.d(new av2(wv2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                d51 d51Var = (d51) this.c;
                c cVar = (c) this.d;
                a75 a75Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                v65 v65Var = (v65) this.f;
                TextView textView = (TextView) this.h;
                de0 de0Var = (de0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    d51Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || d51Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList4 = a75Var.d;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj = arrayList4.get(i7);
                        i7++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            v65Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = v65Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !v65Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d51Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(xd6.V(null, null, 2131742803, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        de0Var.q(mp5.p(y1d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(xd6.a0(str, str, 2131742566, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748525;
                    } else {
                        i2 = 2131742556;
                    }
                    textView2.setText(xd6.M0(i2, str));
                    return;
                } else {
                    a75Var.getClass();
                    if (a75.w(v65Var)) {
                        i = 2131742804;
                    } else {
                        i = 2131742806;
                    }
                    textView2.setText(xd6.M0(i, str));
                    return;
                }
            case 4:
                x37 x37Var = (x37) this.c;
                String str2 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                uh7 uh7Var = (uh7) this.n;
                String str4 = (String) this.r;
                c47 c47Var = x37Var.W;
                if (str2.equals(x37Var.s0)) {
                    x37Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        x37Var.T(false, user, str2, str3);
                    } else if (c47Var != null) {
                        c47Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            uh7Var.w1(str4, tL_messages_botResults);
                        }
                        x37Var.t0 = tL_messages_botResults.next_offset;
                        if (x37Var.U == null) {
                            x37Var.U = tL_messages_botResults.switch_pm;
                        }
                        x37Var.V = tL_messages_botResults.switch_webview;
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
                        if (x37Var.S != null && str3.length() != 0) {
                            x37Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                x37Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            x37Var.S = tL_messages_botResults.results;
                            x37Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        ij6 ij6Var = x37Var.q0;
                        if (ij6Var != null) {
                            hl.r(ij6Var);
                            x37Var.q0 = null;
                        }
                        x37Var.J = null;
                        x37Var.B0 = null;
                        x37Var.y = null;
                        x37Var.E = null;
                        x37Var.K = null;
                        x37Var.R = null;
                        x37Var.N = null;
                        x37Var.O = null;
                        x37Var.L = null;
                        x37Var.Q = null;
                        x37Var.p0 = false;
                        if (x37Var.S.isEmpty() && x37Var.U == null && x37Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        c47Var.a(z5);
                        if (z4) {
                            i3 = (x37Var.U == null && x37Var.V == null) ? 1 : 1;
                            x37Var.g(((x37Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            x37Var.p((x37Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        x37Var.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                kba kbaVar = (kba) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z11 = this.b;
                a77 a77Var = (a77) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                cv1 cv1Var = (cv1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    kbaVar.m0(z11, a77Var, keyboardButtonProto, twoStepVerificationActivity.d0(), twoStepVerificationActivity, cv1Var);
                    return;
                }
                return;
        }
    }

    public us6(kba kbaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, a77 a77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var) {
        this.a = (byte) 5;
        this.c = kbaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = a77Var;
        this.n = keyboardButtonProto;
        this.r = cv1Var;
    }

    public us6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public us6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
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

    public us6(boolean z, d51 d51Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, v65 v65Var, TextView textView, de0 de0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = d51Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = v65Var;
        this.h = textView;
        this.n = de0Var;
        this.r = textView2;
    }
}
