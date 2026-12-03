package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class h51 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public h51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                m51.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                ra4.i = null;
                view.requestFocus();
                return;
            case 2:
                h69.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                a2a.I = null;
                view.requestFocus();
                return;
        }
    }
}
