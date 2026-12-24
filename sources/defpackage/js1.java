package defpackage;

import android.view.View;
public final class js1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final pn b;

    public js1(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.a();
                return;
            case 1:
                pnVar.a();
                return;
            default:
                pnVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.b();
                return;
            case 1:
                pnVar.b();
                return;
            default:
                pnVar.b();
                return;
        }
    }
}
