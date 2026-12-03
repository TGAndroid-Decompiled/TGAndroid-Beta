package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gzc implements Runnable {
    public final byte a;
    public final hzc b;

    public gzc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hzcVar.getResourceProvider(), hzcVar.getParentActivity());
                alertDialog$Builder.a.U = qf6.M0(2131742758, null);
                a10.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                hzcVar.d0();
                return;
        }
    }
}
