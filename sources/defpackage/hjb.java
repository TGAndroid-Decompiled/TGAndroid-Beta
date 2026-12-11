package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class hjb extends e {
    public final byte a;
    public final bkb b;

    public hjb(bkb bkbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bkbVar;
                super(null);
                this.currentAccount = bkbVar.c;
                return;
            default:
                this.b = bkbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                return bkbVar.b;
            default:
                return bkbVar.b;
        }
    }

    @Override
    public final ewb getResourceProvider() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(bkbVar.a, (byte) 8);
            default:
                return new yv0(bkbVar.a, (byte) 9);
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
