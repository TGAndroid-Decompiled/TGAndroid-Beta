package defpackage;

import android.content.Context;
import android.view.View;
public final class mj5 extends teb {
    public final byte L;

    public mj5(Context context, View view, int i, k0c k0cVar, byte b) {
        super(context, view, i, k0cVar);
        this.L = b;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.L) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                return;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().u0(false);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.L) {
            case 2:
                super.setVisibility(i);
                if (i != 0) {
                    e(false, false);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
