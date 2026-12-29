package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class a61 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public a61(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                f61.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                jc4.i = null;
                view.requestFocus();
                return;
            case 2:
                fb9.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                m6a.L = null;
                view.requestFocus();
                return;
        }
    }
}
