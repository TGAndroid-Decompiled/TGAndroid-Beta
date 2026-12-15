package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class flb extends e {
    public final byte a;
    public final zlb b;

    public flb(zlb zlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = zlbVar;
                super(null);
                this.currentAccount = zlbVar.c;
                return;
            default:
                this.b = zlbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                return zlbVar.b;
            default:
                return zlbVar.b;
        }
    }

    @Override
    public final cyb getResourceProvider() {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(zlbVar.a, (byte) 8);
            default:
                return new yv0(zlbVar.a, (byte) 9);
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
