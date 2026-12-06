package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class qib extends e {
    public final byte a;
    public final kjb b;

    public qib(kjb kjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = kjbVar;
                super(null);
                this.currentAccount = kjbVar.c;
                return;
            default:
                this.b = kjbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                return kjbVar.b;
            default:
                return kjbVar.b;
        }
    }

    @Override
    public final nvb getResourceProvider() {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                return new tv0(kjbVar.a, (byte) 8);
            default:
                return new tv0(kjbVar.a, (byte) 9);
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
