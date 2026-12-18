package defpackage;

import android.content.Context;
import android.view.View;
public final class un5 extends rkb {
    public final byte O;

    public un5(Context context, View view, int i, f6c f6cVar, byte b) {
        super(context, view, i, f6cVar);
        this.O = b;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.O) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                return;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.O) {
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
