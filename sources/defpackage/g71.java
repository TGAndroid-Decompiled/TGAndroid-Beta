package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class g71 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public g71(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                l71.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                dg4.i = null;
                view.requestFocus();
                return;
            case 2:
                rh9.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                uda.L = null;
                view.requestFocus();
                return;
        }
    }
}
