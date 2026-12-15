package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class p3d implements Runnable {
    public final byte a;
    public final r3d b;

    public p3d(r3d r3dVar, byte b) {
        this.a = b;
        this.b = r3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r3d r3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r3dVar.getResourceProvider(), r3dVar.getParentActivity());
                alertDialog$Builder.a.U = hi6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
            default:
                r3dVar.e0();
                return;
        }
    }
}
