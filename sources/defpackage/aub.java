package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class aub extends e {
    public final byte a;
    public final uub b;

    public aub(uub uubVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = uubVar;
                super(null);
                this.currentAccount = uubVar.c;
                return;
            default:
                this.b = uubVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                return uubVar.b;
            default:
                return uubVar.b;
        }
    }

    @Override
    public final z6c getResourceProvider() {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                return new kx0(uubVar.a, (byte) 8);
            default:
                return new kx0(uubVar.a, (byte) 9);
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
