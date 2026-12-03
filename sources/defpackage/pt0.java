package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pt0(yt0 yt0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = yt0Var;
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
                ol.d3(new qt0((yt0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                ol.d3(new hg2((qg2) obj3, tLObject, this.b, this.c, (String) obj2, (rc) obj));
                return;
            case 2:
                r47 r47Var = (r47) obj3;
                r47Var.getClass();
                ol.d3(new qt0(r47Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (t47) obj));
                return;
            case 3:
                yg7 yg7Var = (yg7) obj3;
                zl6 zl6Var = (zl6) obj2;
                ug7 ug7Var = (ug7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        ol.d3(new vc7(yg7Var, tL_channels_sendAsPeers2, (byte) 3));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                ol.d3(new st0(yg7Var, tL_channels_sendAsPeers, zl6Var, this.b, ug7Var, this.c, (byte) 4));
                return;
            case 4:
                ol.d3(new st0((wbb) obj3, tL_error, this.c, this.b, (pic) obj2, (rtb) obj));
                return;
            case 5:
                ol.d3(new st0((p4c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (k40) obj));
                return;
            default:
                ol.d3(new qt0((yac) obj3, (uac) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public pt0(og0 og0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = og0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public pt0(qg2 qg2Var, long j, boolean z, String str, rc rcVar) {
        this.a = (byte) 1;
        this.d = qg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = rcVar;
    }

    public pt0(yg7 yg7Var, zl6 zl6Var, long j, ug7 ug7Var, boolean z) {
        this.a = (byte) 3;
        this.d = yg7Var;
        this.e = zl6Var;
        this.b = j;
        this.f = ug7Var;
        this.c = z;
    }

    public pt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
