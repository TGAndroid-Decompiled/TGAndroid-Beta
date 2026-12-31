package defpackage;

import android.content.Context;
import android.view.View;
public final class jg5 extends r5b {
    public final byte O;

    public jg5(Context context, View view, int i, wue wueVar, byte b) {
        super(context, view, i, wueVar);
        this.O = b;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.O) {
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
