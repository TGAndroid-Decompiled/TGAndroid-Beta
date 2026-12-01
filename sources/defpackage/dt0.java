package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dt0(mt0 mt0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = mt0Var;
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
                gl.d3(new et0((mt0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                gl.d3(new uf2((dg2) obj3, tLObject, this.b, this.c, (String) obj2, (jc) obj));
                return;
            case 2:
                y37 y37Var = (y37) obj3;
                y37Var.getClass();
                gl.d3(new et0(y37Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (a47) obj));
                return;
            case 3:
                fg7 fg7Var = (fg7) obj3;
                fl6 fl6Var = (fl6) obj2;
                bg7 bg7Var = (bg7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        gl.d3(new dc7(fg7Var, tL_channels_sendAsPeers2, (byte) 3));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                gl.d3(new gt0(fg7Var, tL_channels_sendAsPeers, fl6Var, this.b, bg7Var, this.c, (byte) 4));
                return;
            case 4:
                gl.d3(new gt0((abb) obj3, tL_error, this.c, this.b, (phc) obj2, (vsb) obj));
                return;
            case 5:
                gl.d3(new gt0((s3c) obj3, tLObject, this.c, this.b, (HashSet) obj2, (x30) obj));
                return;
            default:
                gl.d3(new et0((aac) obj3, (w9c) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public dt0(bg0 bg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = bg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public dt0(dg2 dg2Var, long j, boolean z, String str, jc jcVar) {
        this.a = (byte) 1;
        this.d = dg2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = jcVar;
    }

    public dt0(fg7 fg7Var, fl6 fl6Var, long j, bg7 bg7Var, boolean z) {
        this.a = (byte) 3;
        this.d = fg7Var;
        this.e = fl6Var;
        this.b = j;
        this.f = bg7Var;
        this.c = z;
    }

    public dt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
