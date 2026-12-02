package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kyc implements Runnable {
    public final byte a;
    public final myc b;

    public kyc(myc mycVar, byte b) {
        this.a = b;
        this.b = mycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        myc mycVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mycVar.getResourceProvider(), mycVar.getParentActivity());
                alertDialog$Builder.a.U = ue6.M0(2131742762, null);
                m00.u(null, 2131747545, alertDialog$Builder, null);
                return;
            default:
                mycVar.d0();
                return;
        }
    }
}
