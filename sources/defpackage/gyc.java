package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gyc implements Runnable {
    public final byte a;
    public final iyc b;

    public gyc(iyc iycVar, byte b) {
        this.a = b;
        this.b = iycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iyc iycVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iycVar.getResourceProvider(), iycVar.getParentActivity());
                alertDialog$Builder.a.U = ue6.M0(2131742767, null);
                m00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                iycVar.c0();
                return;
        }
    }
}
