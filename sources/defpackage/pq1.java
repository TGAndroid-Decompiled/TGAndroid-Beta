package defpackage;

import android.view.View;
public final class pq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final nm b;

    public pq1(nm nmVar, byte b) {
        this.a = b;
        this.b = nmVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                nmVar.a();
                return;
            case 1:
                nmVar.a();
                return;
            default:
                nmVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        nm nmVar = this.b;
        switch (b) {
            case 0:
                nmVar.b();
                return;
            case 1:
                nmVar.b();
                return;
            default:
                nmVar.b();
                return;
        }
    }
}
