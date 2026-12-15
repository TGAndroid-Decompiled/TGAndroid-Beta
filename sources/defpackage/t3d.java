package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class t3d implements Runnable {
    public final byte a;
    public final v3d b;

    public t3d(v3d v3dVar, byte b) {
        this.a = b;
        this.b = v3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v3dVar.getResourceProvider(), v3dVar.getParentActivity());
                alertDialog$Builder.a.U = ki6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
            default:
                v3dVar.e0();
                return;
        }
    }
}
