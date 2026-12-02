package defpackage;

import android.view.View;
public final class gq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final bm b;

    public gq1(bm bmVar, byte b) {
        this.a = b;
        this.b = bmVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.a();
                return;
            case 1:
                bmVar.a();
                return;
            default:
                bmVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        bm bmVar = this.b;
        switch (b) {
            case 0:
                bmVar.b();
                return;
            case 1:
                bmVar.b();
                return;
            default:
                bmVar.b();
                return;
        }
    }
}
