package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fzc implements Runnable {
    public final byte a;
    public final gzc b;

    public fzc(gzc gzcVar, byte b) {
        this.a = b;
        this.b = gzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gzc gzcVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gzcVar.getResourceProvider(), gzcVar.getParentActivity());
                alertDialog$Builder.a.U = of6.M0(2131742761, null);
                z00.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                gzcVar.d0();
                return;
        }
    }
}
