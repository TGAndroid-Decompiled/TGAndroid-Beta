package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qt0(zt0 zt0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = zt0Var;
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
                pl.e3(new rt0((zt0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                pl.e3(new hg2((qg2) obj3, tLObject, this.b, this.c, (String) obj2, (sc) obj));
                return;
            case 2:
                d57 d57Var = (d57) obj3;
                d57Var.getClass();
                pl.e3(new rt0(d57Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (f57) obj));
                return;
            case 3:
                kh7 kh7Var = (kh7) obj3;
                lm6 lm6Var = (lm6) obj2;
                gh7 gh7Var = (gh7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        pl.e3(new fd7(kh7Var, tL_channels_sendAsPeers2, (byte) 8));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                pl.e3(new tt0(kh7Var, tL_channels_sendAsPeers, lm6Var, this.b, gh7Var, this.c, (byte) 4));
                return;
            case 4:
                pl.e3(new tt0((mdb) obj3, tL_error, this.c, this.b, (fkc) obj2, (hvb) obj));
                return;
            case 5:
                pl.e3(new tt0((e6c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (l40) obj));
                return;
            default:
                pl.e3(new rt0((ncc) obj3, (jcc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public qt0(pg0 pg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = pg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public qt0(qg2 qg2Var, long j, boolean z, String str, sc scVar) {
        this.a = (byte) 1;
        this.d = qg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = scVar;
    }

    public qt0(kh7 kh7Var, lm6 lm6Var, long j, gh7 gh7Var, boolean z) {
        this.a = (byte) 3;
        this.d = kh7Var;
        this.e = lm6Var;
        this.b = j;
        this.f = gh7Var;
        this.c = z;
    }

    public qt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
