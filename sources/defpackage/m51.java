package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class m51 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public m51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                r51.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                ua4.i = null;
                view.requestFocus();
                return;
            case 2:
                z79.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                r3a.I = null;
                view.requestFocus();
                return;
        }
    }
}
