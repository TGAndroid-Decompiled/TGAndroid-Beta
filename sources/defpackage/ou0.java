package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ou0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ou0(xu0 xu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = xu0Var;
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
                cm.f3(new pu0((xu0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                cm.f3(new bi2((ki2) obj3, tLObject, this.b, this.c, (String) obj2, (vc) obj));
                return;
            case 2:
                sc7 sc7Var = (sc7) obj3;
                sc7Var.getClass();
                cm.f3(new pu0(sc7Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (uc7) obj));
                return;
            case 3:
                ep7 ep7Var = (ep7) obj3;
                cu6 cu6Var = (cu6) obj2;
                ap7 ap7Var = (ap7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        cm.f3(new kg7(ep7Var, tL_channels_sendAsPeers2, (byte) 15));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                cm.f3(new ru0(ep7Var, tL_channels_sendAsPeers, cu6Var, this.b, ap7Var, this.c, (byte) 4));
                return;
            case 4:
                cm.f3(new ru0((vnb) obj3, tL_error, this.c, this.b, (yvc) obj2, (f6c) obj));
                return;
            case 5:
                cm.f3(new ru0((khc) obj3, tLObject, this.c, this.b, (HashSet) obj2, (g50) obj));
                return;
            default:
                cm.f3(new pu0((boc) obj3, (xnc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public ou0(kh0 kh0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = kh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public ou0(ki2 ki2Var, long j, boolean z, String str, vc vcVar) {
        this.a = (byte) 1;
        this.d = ki2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = vcVar;
    }

    public ou0(ep7 ep7Var, cu6 cu6Var, long j, ap7 ap7Var, boolean z) {
        this.a = (byte) 3;
        this.d = ep7Var;
        this.e = cu6Var;
        this.b = j;
        this.f = ap7Var;
        this.c = z;
    }

    public ou0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
