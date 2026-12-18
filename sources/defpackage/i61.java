package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class i61 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public i61(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                n61.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                bf4.i = null;
                view.requestFocus();
                return;
            case 2:
                xg9.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                fda.L = null;
                view.requestFocus();
                return;
        }
    }
}
