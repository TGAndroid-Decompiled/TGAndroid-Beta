package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ov0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ov0(wv0 wv0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = wv0Var;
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
                cn.g3(new pv0((wv0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                cn.g3(new fj2((oj2) obj3, tLObject, this.b, this.c, (String) obj2, (wd) obj));
                return;
            case 2:
                ge7 ge7Var = (ge7) obj3;
                ge7Var.getClass();
                cn.g3(new pv0(ge7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (ie7) obj));
                return;
            case 3:
                pq7 pq7Var = (pq7) obj3;
                mv6 mv6Var = (mv6) obj2;
                lq7 lq7Var = (lq7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        cn.g3(new fe7(pq7Var, tL_channels_sendAsPeers2, (byte) 19));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                cn.g3(new rv0(pq7Var, tL_channels_sendAsPeers, mv6Var, this.b, lq7Var, this.c, (byte) 4));
                return;
            case 4:
                cn.g3(new rv0((upb) obj3, tL_error, this.c, this.b, (kyc) obj2, (h8c) obj));
                return;
            case 5:
                cn.g3(new rv0((qjc) obj3, tLObject, this.c, this.b, (HashSet) obj2, (g60) obj));
                return;
            default:
                cn.g3(new pv0((hqc) obj3, (dqc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public ov0(li0 li0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = li0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public ov0(oj2 oj2Var, long j, boolean z, String str, wd wdVar) {
        this.a = (byte) 1;
        this.d = oj2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = wdVar;
    }

    public ov0(pq7 pq7Var, mv6 mv6Var, long j, lq7 lq7Var, boolean z) {
        this.a = (byte) 3;
        this.d = pq7Var;
        this.e = mv6Var;
        this.b = j;
        this.f = lq7Var;
        this.c = z;
    }

    public ov0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
