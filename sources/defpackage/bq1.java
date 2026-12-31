package defpackage;

import android.view.View;
public final class bq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final cn b;

    public bq1(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.a();
                return;
            case 1:
                cnVar.a();
                return;
            default:
                cnVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.b();
                return;
            case 1:
                cnVar.b();
                return;
            default:
                cnVar.b();
                return;
        }
    }
}
