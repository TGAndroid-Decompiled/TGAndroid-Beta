package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ssb extends xga {
    public final usb U2;

    public ssb(usb usbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = usbVar;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = ej6Var.m();
        ftb ftbVar = this.U2.a;
        if (m == 1) {
            ftbVar.n0.m(((TLRPC.Dialog) ej6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            ftbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(ej6Var.m()), null, null);
        }
    }
}
