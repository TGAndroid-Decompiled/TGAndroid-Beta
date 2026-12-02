package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class ugb extends e {
    public final byte a;
    public final ohb b;

    public ugb(ohb ohbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ohbVar;
                super(null);
                this.currentAccount = ohbVar.c;
                return;
            default:
                this.b = ohbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                return ohbVar.b;
            default:
                return ohbVar.b;
        }
    }

    @Override
    public final stb getResourceProvider() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                return new nv0(ohbVar.a, (byte) 8);
            default:
                return new nv0(ohbVar.a, (byte) 9);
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
