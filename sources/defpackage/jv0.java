package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jv0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jv0(rv0 rv0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = rv0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                an.h3(new kv0((rv0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                an.h3(new wi2((fj2) obj3, tLObject, this.b, this.c, (String) obj2, (wd) obj));
                return;
            case 2:
                yd7 yd7Var = (yd7) obj3;
                yd7Var.getClass();
                an.h3(new kv0(yd7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (ae7) obj));
                return;
            case 3:
                kq7 kq7Var = (kq7) obj3;
                fv6 fv6Var = (fv6) obj2;
                gq7 gq7Var = (gq7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        an.h3(new xd7(kq7Var, tL_channels_sendAsPeers2, (byte) 19));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                an.h3(new mv0(kq7Var, tL_channels_sendAsPeers, fv6Var, this.b, gq7Var, this.c, (byte) 4));
                return;
            case 4:
                an.h3(new mv0((npb) obj3, tL_error, this.c, this.b, (qhe) obj2, (krd) obj));
                return;
            case 5:
                an.h3(new mv0((u2e) obj3, tLObject, this.c, this.b, (HashSet) obj2, (e60) obj));
                return;
            default:
                an.h3(new kv0((l9e) obj3, (h9e) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public jv0(ii0 ii0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public jv0(fj2 fj2Var, long j, boolean z, String str, wd wdVar) {
        this.a = (byte) 1;
        this.d = fj2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = wdVar;
    }

    public jv0(kq7 kq7Var, fv6 fv6Var, long j, gq7 gq7Var, boolean z) {
        this.a = (byte) 3;
        this.d = kq7Var;
        this.e = fv6Var;
        this.b = j;
        this.f = gq7Var;
        this.c = z;
    }

    public jv0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
