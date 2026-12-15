package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class dlb extends e {
    public final byte a;
    public final xlb b;

    public dlb(xlb xlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = xlbVar;
                super(null);
                this.currentAccount = xlbVar.c;
                return;
            default:
                this.b = xlbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                return xlbVar.b;
            default:
                return xlbVar.b;
        }
    }

    @Override
    public final ayb getResourceProvider() {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(xlbVar.a, (byte) 8);
            default:
                return new yv0(xlbVar.a, (byte) 9);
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
