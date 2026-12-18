package defpackage;

import android.view.View;
public final class kr1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final pm b;

    public kr1(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.a();
                return;
            case 1:
                pmVar.a();
                return;
            default:
                pmVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.b();
                return;
            case 1:
                pmVar.b();
                return;
            default:
                pmVar.b();
                return;
        }
    }
}
