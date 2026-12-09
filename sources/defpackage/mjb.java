package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class mjb extends e {
    public final byte a;
    public final gkb b;

    public mjb(gkb gkbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = gkbVar;
                super(null);
                this.currentAccount = gkbVar.c;
                return;
            default:
                this.b = gkbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                return gkbVar.b;
            default:
                return gkbVar.b;
        }
    }

    @Override
    public final iwb getResourceProvider() {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(gkbVar.a, (byte) 8);
            default:
                return new yv0(gkbVar.a, (byte) 9);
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
