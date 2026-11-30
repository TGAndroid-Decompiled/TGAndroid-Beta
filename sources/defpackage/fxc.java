package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fxc implements Runnable {
    public final byte a;
    public final hxc b;

    public fxc(hxc hxcVar, byte b) {
        this.a = b;
        this.b = hxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hxc hxcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hxcVar.getResourceProvider(), hxcVar.getParentActivity());
                alertDialog$Builder.a.U = xd6.M0(2131742767, null);
                b00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                hxcVar.c0();
                return;
        }
    }
}
