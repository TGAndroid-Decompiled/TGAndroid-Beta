package defpackage;

import android.view.View;
public final class mq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final hm b;

    public mq1(hm hmVar, byte b) {
        this.a = b;
        this.b = hmVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        hm hmVar = this.b;
        switch (b) {
            case 0:
                hmVar.a();
                return;
            case 1:
                hmVar.a();
                return;
            default:
                hmVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        hm hmVar = this.b;
        switch (b) {
            case 0:
                hmVar.b();
                return;
            case 1:
                hmVar.b();
                return;
            default:
                hmVar.b();
                return;
        }
    }
}
