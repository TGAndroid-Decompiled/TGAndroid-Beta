package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class c71 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public c71(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                h71.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                yf4.i = null;
                view.requestFocus();
                return;
            case 2:
                li9.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                mea.L = null;
                view.requestFocus();
                return;
        }
    }
}
