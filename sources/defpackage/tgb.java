package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class tgb extends e {
    public final byte a;
    public final nhb b;

    public tgb(nhb nhbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nhbVar;
                super(null);
                this.currentAccount = nhbVar.c;
                return;
            default:
                this.b = nhbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                return nhbVar.b;
            default:
                return nhbVar.b;
        }
    }

    @Override
    public final rtb getResourceProvider() {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                return new nv0(nhbVar.a, (byte) 8);
            default:
                return new nv0(nhbVar.a, (byte) 9);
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
