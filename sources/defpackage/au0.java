package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class au0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public au0(ju0 ju0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ju0Var;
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
                am.f3(new bu0((ju0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                am.f3(new pg2((yg2) obj3, tLObject, this.b, this.c, (String) obj2, (uc) obj));
                return;
            case 2:
                b67 b67Var = (b67) obj3;
                b67Var.getClass();
                am.f3(new bu0(b67Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (d67) obj));
                return;
            case 3:
                li7 li7Var = (li7) obj3;
                vn6 vn6Var = (vn6) obj2;
                hi7 hi7Var = (hi7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        am.f3(new zd7(li7Var, tL_channels_sendAsPeers2, (byte) 7));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                am.f3(new du0(li7Var, tL_channels_sendAsPeers, vn6Var, this.b, hi7Var, this.c, (byte) 4));
                return;
            case 4:
                am.f3(new du0((meb) obj3, tL_error, this.c, this.b, (xkc) obj2, (ewb) obj));
                return;
            case 5:
                am.f3(new du0((z6c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (v40) obj));
                return;
            default:
                am.f3(new bu0((hdc) obj3, (ddc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public au0(zg0 zg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public au0(yg2 yg2Var, long j, boolean z, String str, uc ucVar) {
        this.a = (byte) 1;
        this.d = yg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = ucVar;
    }

    public au0(li7 li7Var, vn6 vn6Var, long j, hi7 hi7Var, boolean z) {
        this.a = (byte) 3;
        this.d = li7Var;
        this.e = vn6Var;
        this.b = j;
        this.f = hi7Var;
        this.c = z;
    }

    public au0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
