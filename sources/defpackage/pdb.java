package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class pdb extends e {
    public final byte a;
    public final jeb b;

    public pdb(jeb jebVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = jebVar;
                super(null);
                this.currentAccount = jebVar.c;
                return;
            default:
                this.b = jebVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                return jebVar.b;
            default:
                return jebVar.b;
        }
    }

    @Override
    public final kqb getResourceProvider() {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                return new pu0(jebVar.a, (byte) 8);
            default:
                return new pu0(jebVar.a, (byte) 9);
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 0:
                this.b.T();
                return false;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 1:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }
}
