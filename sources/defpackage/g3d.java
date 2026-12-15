package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class g3d implements Runnable {
    public final byte a;
    public final h3d b;

    public g3d(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h3d h3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h3dVar.getResourceProvider(), h3dVar.getParentActivity());
                alertDialog$Builder.a.U = fi6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
            default:
                h3dVar.e0();
                return;
        }
    }
}
