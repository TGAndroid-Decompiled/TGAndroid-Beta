package defpackage;

import android.view.View;
public final class sq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final an b;

    public sq1(an anVar, byte b) {
        this.a = b;
        this.b = anVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                anVar.a();
                return;
            case 1:
                anVar.a();
                return;
            default:
                anVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                anVar.b();
                return;
            case 1:
                anVar.b();
                return;
            default:
                anVar.b();
                return;
        }
    }
}
