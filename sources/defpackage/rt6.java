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
public final class rt6 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public rt6(pw2 pw2Var, HashMap hashMap, HashMap hashMap2, boolean z, HashMap hashMap3, ArrayList arrayList, HashMap hashMap4, boolean[] zArr) {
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
                nv6 nv6Var = (nv6) this.c;
                boolean z7 = this.b;
                ArrayList arrayList = (ArrayList) this.f;
                ArrayList arrayList2 = (ArrayList) this.h;
                fl6 fl6Var = (fl6) this.n;
                fl6 fl6Var2 = (fl6) this.r;
                nv6Var.getMessagesController().j4((ArrayList) this.d, z7);
                nv6Var.getMessagesController().c4((ArrayList) this.e, z7);
                int size = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    TLRPC.Message message = (TLRPC.Message) arrayList.get(i5);
                    if ((z77.n1(message) instanceof TLRPC.TL_messageMediaDocument) || (z77.n1(message) instanceof TLRPC.TL_messageMediaPhoto)) {
                        i4++;
                    }
                    int i6 = nv6Var.currentAccount;
                    if (i4 < 30) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(new z77(i6, message, fl6Var, fl6Var2, false, z));
                }
                gl.d3(new cu6(nv6Var, arrayList2, (byte) 0));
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
                x75 x75Var = cVar.g;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                s75 s75Var = (s75) this.f;
                TextView textView = (TextView) this.h;
                ne0 ne0Var = (ne0) this.n;
                TextView textView2 = (TextView) this.r;
                if (z9) {
                    o51Var.setEnabled((!cVar.P() || cVar.y() == null || cVar.E() == null || o51Var.R) ? false : false);
                    return;
                }
                ArrayList arrayList4 = x75Var.d;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj = arrayList4.get(i7);
                        i7++;
                        TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                        if (tonconnectsession2.id == tonconnectsession.id) {
                            s75Var.e = tonconnectsession2;
                        }
                    }
                }
                TL_wallet.tonConnectSession tonconnectsession3 = s75Var.e;
                if (tonconnectsession3.manifest != null && tonconnectsession3.manifest_error == null && !tonconnectsession3.closed && !tonconnectsession3.closing) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !s75Var.f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o51Var.setEnabled(z3);
                TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession3.manifest;
                if (tonconnectmanifest != null) {
                    str = null;
                    textView.setText(ue6.V(null, null, 2131742801, tonconnectmanifest.name));
                    TLRPC.WebDocument webDocument = tonconnectsession3.manifest.icon;
                    if (webDocument != null) {
                        ne0Var.q(iq5.p(c3d.c(webDocument)), "76_76", null, tonconnectsession3.manifest);
                    }
                } else {
                    str = null;
                }
                Integer num = tonconnectsession3.manifest_error;
                if (num != null) {
                    textView2.setText(ue6.a0(str, str, 2131742564, num));
                    return;
                } else if (!z2) {
                    if (!tonconnectsession3.closed && !tonconnectsession3.closing) {
                        i2 = 2131748525;
                    } else {
                        i2 = 2131742554;
                    }
                    textView2.setText(ue6.M0(i2, str));
                    return;
                } else {
                    x75Var.getClass();
                    if (x75.w(s75Var)) {
                        i = 2131742802;
                    } else {
                        i = 2131742804;
                    }
                    textView2.setText(ue6.M0(i, str));
                    return;
                }
            case 4:
                v47 v47Var = (v47) this.c;
                String str2 = (String) this.d;
                boolean z10 = this.b;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str3 = (String) this.h;
                vi7 vi7Var = (vi7) this.n;
                String str4 = (String) this.r;
                a57 a57Var = v47Var.W;
                if (str2.equals(v47Var.s0)) {
                    v47Var.v0 = 0;
                    if (z10 && tLObject == null) {
                        v47Var.T(false, user, str2, str3);
                    } else if (a57Var != null) {
                        a57Var.b(false);
                    }
                    if (tLObject instanceof TLRPC.TL_messages_botResults) {
                        TLRPC.TL_messages_botResults tL_messages_botResults = (TLRPC.TL_messages_botResults) tLObject;
                        if (!z10 && tL_messages_botResults.cache_time != 0) {
                            vi7Var.w1(str4, tL_messages_botResults);
                        }
                        v47Var.t0 = tL_messages_botResults.next_offset;
                        if (v47Var.U == null) {
                            v47Var.U = tL_messages_botResults.switch_pm;
                        }
                        v47Var.V = tL_messages_botResults.switch_webview;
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
                        if (v47Var.S != null && str3.length() != 0) {
                            v47Var.S.addAll(tL_messages_botResults.results);
                            if (tL_messages_botResults.results.isEmpty()) {
                                v47Var.t0 = "";
                            }
                            z4 = true;
                        } else {
                            v47Var.S = tL_messages_botResults.results;
                            v47Var.y0 = tL_messages_botResults.gallery;
                            z4 = false;
                        }
                        ok6 ok6Var = v47Var.q0;
                        if (ok6Var != null) {
                            gl.r(ok6Var);
                            v47Var.q0 = null;
                        }
                        v47Var.J = null;
                        v47Var.B0 = null;
                        v47Var.y = null;
                        v47Var.E = null;
                        v47Var.K = null;
                        v47Var.R = null;
                        v47Var.N = null;
                        v47Var.O = null;
                        v47Var.L = null;
                        v47Var.Q = null;
                        v47Var.p0 = false;
                        if (v47Var.S.isEmpty() && v47Var.U == null && v47Var.V == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        a57Var.a(z5);
                        if (z4) {
                            i3 = (v47Var.U == null && v47Var.V == null) ? 1 : 1;
                            v47Var.g(((v47Var.S.size() - tL_messages_botResults.results.size()) + i3) - 1);
                            v47Var.p((v47Var.S.size() - tL_messages_botResults.results.size()) + i3, tL_messages_botResults.results.size());
                            return;
                        }
                        v47Var.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                oca ocaVar = (oca) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                boolean z11 = this.b;
                z77 z77Var = (z77) this.h;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.n;
                ov1 ov1Var = (ov1) this.r;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    ocaVar.m0(z11, z77Var, keyboardButtonProto, twoStepVerificationActivity.e0(), twoStepVerificationActivity, ov1Var);
                    return;
                }
                return;
        }
    }

    public rt6(oca ocaVar, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var) {
        this.a = (byte) 5;
        this.c = ocaVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = twoStepVerificationActivity;
        this.b = z;
        this.h = z77Var;
        this.n = keyboardButtonProto;
        this.r = ov1Var;
    }

    public rt6(Object obj, Serializable serializable, boolean z, Object obj2, Object obj3, Serializable serializable2, Object obj4, Object obj5, byte b) {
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

    public rt6(CameraController cameraController, Camera camera, CameraSession cameraSession, boolean z, File file, CameraInfo cameraInfo, CameraController.VideoTakeCallback videoTakeCallback, Runnable runnable) {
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

    public rt6(boolean z, o51 o51Var, c cVar, TL_wallet.tonConnectSession tonconnectsession, s75 s75Var, TextView textView, ne0 ne0Var, TextView textView2) {
        this.a = (byte) 3;
        this.b = z;
        this.c = o51Var;
        this.d = cVar;
        this.e = tonconnectsession;
        this.f = s75Var;
        this.h = textView;
        this.n = ne0Var;
        this.r = textView2;
    }
}
