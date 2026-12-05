package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class hib extends e {
    public final byte a;
    public final bjb b;

    public hib(bjb bjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = bjbVar;
                super(null);
                this.currentAccount = bjbVar.c;
                return;
            default:
                this.b = bjbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                return bjbVar.b;
            default:
                return bjbVar.b;
        }
    }

    @Override
    public final hvb getResourceProvider() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                return new ov0(bjbVar.a, (byte) 8);
            default:
                return new ov0(bjbVar.a, (byte) 9);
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
