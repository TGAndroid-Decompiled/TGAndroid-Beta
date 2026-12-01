package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class agb extends e {
    public final byte a;
    public final ugb b;

    public agb(ugb ugbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ugbVar;
                super(null);
                this.currentAccount = ugbVar.c;
                return;
            default:
                this.b = ugbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                return ugbVar.b;
            default:
                return ugbVar.b;
        }
    }

    @Override
    public final ysb getResourceProvider() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                return new bv0(ugbVar.a, (byte) 8);
            default:
                return new bv0(ugbVar.a, (byte) 9);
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
