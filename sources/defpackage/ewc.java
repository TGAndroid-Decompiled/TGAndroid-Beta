package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ewc implements Runnable {
    public final byte a;
    public final gwc b;

    public ewc(gwc gwcVar, byte b) {
        this.a = b;
        this.b = gwcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gwc gwcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gwcVar.getResourceProvider(), gwcVar.getParentActivity());
                alertDialog$Builder.a.U = nd6.M0(2131742743, null);
                b10.u(null, 2131747526, alertDialog$Builder, null);
                return;
            default:
                gwcVar.d0();
                return;
        }
    }
}
