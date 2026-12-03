package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class ul0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ul0(dp4 dp4Var) {
        this.a = (byte) 1;
        this.d = dp4Var;
        this.b = new Rect();
        this.c = new Rect();
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((e4a) obj3).setProgress(vl0.i1);
                ((e4a) obj2).setProgress(vl0.j1);
                ((e4a) obj).setProgress(vl0.k1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                dp4 dp4Var = (dp4) obj;
                bp4 bp4Var = dp4Var.b;
                if (bp4Var.e() && !rect.equals(rect2)) {
                    dp4Var.h = true;
                    if (bp4Var.e()) {
                        dp4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ul0(e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.a = (byte) 0;
        this.b = e4aVar;
        this.c = e4aVar2;
        this.d = e4aVar3;
    }
}
