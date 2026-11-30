package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rs0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rs0(at0 at0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = at0Var;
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
                gl.d3(new ss0((at0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                gl.d3(new af2((jf2) obj3, tLObject, this.b, this.c, (String) obj2, (jc) obj));
                return;
            case 2:
                y17 y17Var = (y17) obj3;
                y17Var.getClass();
                gl.d3(new ss0(y17Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (a27) obj));
                return;
            case 3:
                ce7 ce7Var = (ce7) obj3;
                ej6 ej6Var = (ej6) obj2;
                yd7 yd7Var = (yd7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        gl.d3(new aa7(ce7Var, tL_channels_sendAsPeers2, (byte) 3));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                gl.d3(new us0(ce7Var, tL_channels_sendAsPeers, ej6Var, this.b, yd7Var, this.c, (byte) 4));
                return;
            case 4:
                gl.d3(new us0((s8b) obj3, tL_error, this.c, this.b, (gfc) obj2, (kqb) obj));
                return;
            case 5:
                gl.d3(new us0((h1c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (n30) obj));
                return;
            default:
                gl.d3(new ss0((r7c) obj3, (n7c) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public rs0(rf0 rf0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = rf0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public rs0(jf2 jf2Var, long j, boolean z, String str, jc jcVar) {
        this.a = (byte) 1;
        this.d = jf2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = jcVar;
    }

    public rs0(ce7 ce7Var, ej6 ej6Var, long j, yd7 yd7Var, boolean z) {
        this.a = (byte) 3;
        this.d = ce7Var;
        this.e = ej6Var;
        this.b = j;
        this.f = yd7Var;
        this.c = z;
    }

    public rs0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
