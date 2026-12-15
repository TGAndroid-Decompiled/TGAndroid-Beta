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
                bm.f3(new bu0((ju0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                bm.f3(new yg2((hh2) obj3, tLObject, this.b, this.c, (String) obj2, (vc) obj));
                return;
            case 2:
                a77 a77Var = (a77) obj3;
                a77Var.getClass();
                bm.f3(new bu0(a77Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (c77) obj));
                return;
            case 3:
                mj7 mj7Var = (mj7) obj3;
                uo6 uo6Var = (uo6) obj2;
                ij7 ij7Var = (ij7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        bm.f3(new bf7(mj7Var, tL_channels_sendAsPeers2, (byte) 6));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                bm.f3(new du0(mj7Var, tL_channels_sendAsPeers, uo6Var, this.b, ij7Var, this.c, (byte) 4));
                return;
            case 4:
                bm.f3(new du0((cgb) obj3, tL_error, this.c, this.b, (zmc) obj2, (ayb) obj));
                return;
            case 5:
                bm.f3(new du0((b9c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (w40) obj));
                return;
            default:
                bm.f3(new bu0((jfc) obj3, (ffc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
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

    public au0(hh2 hh2Var, long j, boolean z, String str, vc vcVar) {
        this.a = (byte) 1;
        this.d = hh2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = vcVar;
    }

    public au0(mj7 mj7Var, uo6 uo6Var, long j, ij7 ij7Var, boolean z) {
        this.a = (byte) 3;
        this.d = mj7Var;
        this.e = uo6Var;
        this.b = j;
        this.f = ij7Var;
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
