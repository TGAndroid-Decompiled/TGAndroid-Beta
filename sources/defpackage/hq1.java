package defpackage;

import android.view.View;
public final class hq1 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final cm b;

    public hq1(cm cmVar, byte b) {
        this.a = b;
        this.b = cmVar;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        cm cmVar = this.b;
        switch (b) {
            case 0:
                cmVar.a();
                return;
            case 1:
                cmVar.a();
                return;
            default:
                cmVar.a();
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        cm cmVar = this.b;
        switch (b) {
            case 0:
                cmVar.b();
                return;
            case 1:
                cmVar.b();
                return;
            default:
                cmVar.b();
                return;
        }
    }
}
