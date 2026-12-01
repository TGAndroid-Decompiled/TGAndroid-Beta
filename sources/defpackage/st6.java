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
public final class st6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public st6(pw2 pw2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
        this.a = (byte) 2;
        this.c = pw2Var;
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
                ov6 ov6Var = (ov6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                gl6 gl6Var = (gl6) this.n;
                gl6 gl6Var2 = (gl6) this.r;
                ov6Var.getMessagesController().j4((ArrayList) this.d, z7);
                ov6Var.getMessagesController().c4((ArrayList) this.e, z7);
                int size = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                    if ((a87.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (a87.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i4++;
                    }
                    int i6 = ov6Var.currentAccount;
                    if (i4 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(new a87(i6, message, gl6Var, gl6Var2, false, z));
                }
                gl.d3(new du6(ov6Var, arrayList2, (byte) 0));
                return;
            case 1:
                ((CameraController) this.c).lambda$recordVideo$14((Camera) this.d, (CameraSession) this.e, this.b, (File) this.f, (CameraInfo) this.h, (CameraController.VideoTakeCallback) this.n, (Runnable) this.r);
                return;
            case 2:
                pw2 pw2Var = (pw2) this.c;
                boolean z8 = this.b;
                HashMap hashMap = (HashMap) this.h;
                ArrayList arrayList3 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.n;
                boolean[] zArr = (boolean[]) this.r;
                pw2Var.a0 = (HashMap) this.e;
                pw2Var.Z = (HashMap) this.f;
                pw2Var.e = false;
                pw2Var.r = true;
                if (z8) {
                    pw2Var.h = true;
                }
                if (!pw2Var.x.isEmpty() && pw2Var.h) {
                    pw2Var.c(pw2Var.x, null, null, null);
                    pw2Var.x.clear();
                }
                gl.d3(new bw2(pw2Var, hashMap, arrayList3, hashMap2, (byte) 3));
                if (zArr[0]) {
                    Utilities.e.d(new tv2(pw2Var, (byte) 8), 300000L);
                    return;
                }
                return;
            case 3:
                boolean z9 = this.b;
                o51 o51Var = (o51) this.c;
                c cVar = (c) this.d;
                y75 y75Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                t75 t75Var = (t75) this.f;
                TextView textView = (TextView) this.h;
                ne0 ne0Var = (ne0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    o51Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || o51Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList4 = y75Var.d;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj = arrayList4.get(i7);
                        i7++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            t75Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = t75Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !t75Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o51Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(ve6.V(null, null, 2131742803, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        ne0Var.q(jq5.p(b3d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(ve6.a0(str, str, 2131742566, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748525;
                    } else {
                        i2 = 2131742556;
                    }
                    textView2.setText(ve6.M0(i2, str));
                    return;
                } else {
                    y75Var.getClass();
                    if (y75.w(t75Var)) {
                        i = 2131742804;
                    } else {
                        i = 2131742806;
                    }
                    textView2.setText(ve6.M0(i, str));
                    return;
                }
            case 4:
                w47 w47Var = (w47) this.c;
                String str2 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                vi7 vi7Var = (vi7) this.n;
                String str4 = (String) this.r;
                b57 b57Var = w47Var.W;
                if (str2.equals(w47Var.s0)) {
                    w47Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        w47Var.T(false, user, str2, str3);
                    } else if (b57Var != null) {
                        b57Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            vi7Var.w1(str4, tL_messages_botResults);
                        }
                        w47Var.t0 = tL_messages_botResults.next_offset;
                        if (w47Var.U == null) {
                            w47Var.U = tL_messages_botResults.switch_pm;
                        }
                        w47Var.V = tL_messages_botResults.switch_webview;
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
                        if (w47Var.S != null && str3.length() != 0) {
                            w47Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                w47Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            w47Var.S = tL_messages_botResults.results;
                            w47Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        pk6 pk6Var = w47Var.q0;
                        if (pk6Var != null) {
                            gl.r(pk6Var);
                            w47Var.q0 = null;
                        }
                        w47Var.J = null;
                        w47Var.B0 = null;
                        w47Var.y = null;
                        w47Var.E = null;
                        w47Var.K = null;
                        w47Var.R = null;
                        w47Var.N = null;
                        w47Var.O = null;
                        w47Var.L = null;
                        w47Var.Q = null;
                        w47Var.p0 = false;
                        if (w47Var.S.isEmpty() && w47Var.U == null && w47Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        b57Var.a(z5);
                        if (z4) {
                            i3 = (w47Var.U == null && w47Var.V == null) ? 1 : 1;
                            w47Var.g(((w47Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            w47Var.p((w47Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        w47Var.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                nca ncaVar = (nca) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z11 = this.b;
                a87 a87Var = (a87) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                ov1 ov1Var = (ov1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    ncaVar.m0(z11, a87Var, keyboardButtonProto, twoStepVerificationActivity.d0(), twoStepVerificationActivity, ov1Var);
                    return;
                }
                return;
        }
    }

    public st6(nca ncaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, a87 a87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var) {
        this.a = (byte) 5;
        this.c = ncaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = a87Var;
        this.n = keyboardButtonProto;
        this.r = ov1Var;
    }

    public st6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public st6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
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

    public st6(boolean z, o51 o51Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, t75 t75Var, TextView textView, ne0 ne0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = o51Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = t75Var;
        this.h = textView;
        this.n = ne0Var;
        this.r = textView2;
    }
}
