package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class r51 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public r51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                w51.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                nb4.i = null;
                view.requestFocus();
                return;
            case 2:
                z99.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                l5a.I = null;
                view.requestFocus();
                return;
        }
    }
}
