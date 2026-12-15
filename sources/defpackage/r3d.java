package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class r3d implements Runnable {
    public final byte a;
    public final t3d b;

    public r3d(t3d t3dVar, byte b) {
        this.a = b;
        this.b = t3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t3d t3dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t3dVar.getResourceProvider(), t3dVar.getParentActivity());
                alertDialog$Builder.a.U = ii6.M0(2131742677, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
            default:
                t3dVar.e0();
                return;
        }
    }
}
