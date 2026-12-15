package defpackage;

import android.view.View;
public final class nq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final om b;

    public nq1(om omVar, byte b) {
        this.a = b;
        this.b = omVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                omVar.a();
                return;
            case 1:
                omVar.a();
                return;
            default:
                omVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                omVar.b();
                return;
            case 1:
                omVar.b();
                return;
            default:
                omVar.b();
                return;
        }
    }
}
