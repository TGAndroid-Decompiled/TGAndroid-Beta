package defpackage;

import android.view.View;
public final class ds1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final nn b;

    public ds1(nn nnVar, byte b) {
        this.a = b;
        this.b = nnVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nnVar.a();
                return;
            case 1:
                nnVar.a();
                return;
            default:
                nnVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nnVar.b();
                return;
            case 1:
                nnVar.b();
                return;
            default:
                nnVar.b();
                return;
        }
    }
}
