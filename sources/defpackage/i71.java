package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class i71 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public i71(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                n71.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                fg4.i = null;
                view.requestFocus();
                return;
            case 2:
                ri9.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                uea.L = null;
                view.requestFocus();
                return;
        }
    }
}
