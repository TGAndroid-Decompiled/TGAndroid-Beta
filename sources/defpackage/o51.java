package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class o51 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public o51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                t51.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                ia4.i = null;
                view.requestFocus();
                return;
            case 2:
                y59.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                n0a.L = null;
                view.requestFocus();
                return;
        }
    }
}
