package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nv0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public nv0(vv0 vv0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = vv0Var;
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
                cn.g3(new ov0((vv0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                cn.g3(new dj2((mj2) obj3, tLObject, this.b, this.c, (String) obj2, (wd) obj));
                return;
            case 2:
                qd7 qd7Var = (qd7) obj3;
                qd7Var.getClass();
                cn.g3(new ov0(qd7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (sd7) obj));
                return;
            case 3:
                cq7 cq7Var = (cq7) obj3;
                jv6 jv6Var = (jv6) obj2;
                yp7 yp7Var = (yp7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        cn.g3(new td7(cq7Var, tL_channels_sendAsPeers2, (byte) 19));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                cn.g3(new qv0(cq7Var, tL_channels_sendAsPeers, jv6Var, this.b, yp7Var, this.c, (byte) 4));
                return;
            case 4:
                cn.g3(new qv0((uob) obj3, tL_error, this.c, this.b, (cxc) obj2, (z6c) obj));
                return;
            case 5:
                cn.g3(new qv0((gic) obj3, tLObject, this.c, this.b, (HashSet) obj2, (g60) obj));
                return;
            default:
                cn.g3(new ov0((yoc) obj3, (uoc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public nv0(li0 li0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = li0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public nv0(mj2 mj2Var, long j, boolean z, String str, wd wdVar) {
        this.a = (byte) 1;
        this.d = mj2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = wdVar;
    }

    public nv0(cq7 cq7Var, jv6 jv6Var, long j, yp7 yp7Var, boolean z) {
        this.a = (byte) 3;
        this.d = cq7Var;
        this.e = jv6Var;
        this.b = j;
        this.f = yp7Var;
        this.c = z;
    }

    public nv0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
