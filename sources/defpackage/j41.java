package defpackage;

import android.content.DialogInterface;
import android.view.View;
public final class j41 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final View b;

    public j41(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                o41.e = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            case 1:
                z84.i = null;
                view.requestFocus();
                return;
            case 2:
                f39.f = null;
                if (view != null) {
                    view.requestFocus();
                    return;
                }
                return;
            default:
                zy9.I = null;
                view.requestFocus();
                return;
        }
    }
}
