package defpackage;

import android.view.View;
public final class fq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final um b;

    public fq1(um umVar, byte b) {
        this.a = b;
        this.b = umVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                umVar.a();
                return;
            case 1:
                umVar.a();
                return;
            default:
                umVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                umVar.b();
                return;
            case 1:
                umVar.b();
                return;
            default:
                umVar.b();
                return;
        }
    }
}
