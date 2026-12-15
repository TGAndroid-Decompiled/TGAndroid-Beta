package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class alb extends e {
    public final byte a;
    public final ulb b;

    public alb(ulb ulbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = ulbVar;
                super(null);
                this.currentAccount = ulbVar.c;
                return;
            default:
                this.b = ulbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                return ulbVar.b;
            default:
                return ulbVar.b;
        }
    }

    @Override
    public final yxb getResourceProvider() {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                return new yv0(ulbVar.a, (byte) 8);
            default:
                return new yv0(ulbVar.a, (byte) 9);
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
