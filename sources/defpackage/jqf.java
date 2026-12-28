package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jqf implements Runnable {
    public final byte a;
    public final lqf b;

    public jqf(lqf lqfVar, byte b) {
        this.a = b;
        this.b = lqfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lqf lqfVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lqfVar.getResourceProvider(), lqfVar.getParentActivity());
                alertDialog$Builder.a.X = ki6.M0(2131742567, null);
                h50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            default:
                lqfVar.l0();
                return;
        }
    }
}
