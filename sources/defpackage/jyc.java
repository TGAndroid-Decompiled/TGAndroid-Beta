package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jyc implements Runnable {
    public final byte a;
    public final lyc b;

    public jyc(lyc lycVar, byte b) {
        this.a = b;
        this.b = lycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lyc lycVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lycVar.getResourceProvider(), lycVar.getParentActivity());
                alertDialog$Builder.a.U = ve6.M0(2131742767, null);
                m00.u(null, 2131747550, alertDialog$Builder, null);
                return;
            default:
                lycVar.c0();
                return;
        }
    }
}
