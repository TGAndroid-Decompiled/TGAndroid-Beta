package defpackage;

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;
public final class bgb extends e {
    public final byte a;
    public final vgb b;

    public bgb(vgb vgbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = vgbVar;
                super(null);
                this.currentAccount = vgbVar.c;
                return;
            default:
                this.b = vgbVar;
                return;
        }
    }

    @Override
    public final Activity getParentActivity() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                return vgbVar.b;
            default:
                return vgbVar.b;
        }
    }

    @Override
    public final atb getResourceProvider() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                return new bv0(vgbVar.a, (byte) 8);
            default:
                return new bv0(vgbVar.a, (byte) 9);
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
