package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class djb extends e {
    public final byte a;
    public final xjb b;

    public djb(xjb xjbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = xjbVar;
                super(null);
                this.currentAccount = xjbVar.c;
                return;
            default:
                this.b = xjbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                return xjbVar.b;
            default:
                return xjbVar.b;
        }
    }

    @Override
    public final wie getResourceProvider() {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                return new gw0(xjbVar.a, (byte) 8);
            default:
                return new gw0(xjbVar.a, (byte) 9);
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
