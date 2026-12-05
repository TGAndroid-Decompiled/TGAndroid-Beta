package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class vl0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vl0(np4 np4Var) {
        this.a = (byte) 1;
        this.d = np4Var;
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
                ((n5a) obj3).setProgress(wl0.i1);
                ((n5a) obj2).setProgress(wl0.j1);
                ((n5a) obj).setProgress(wl0.k1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                np4 np4Var = (np4) obj;
                lp4 lp4Var = np4Var.b;
                if (lp4Var.e() && !rect.equals(rect2)) {
                    np4Var.h = true;
                    if (lp4Var.e()) {
                        np4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vl0(n5a n5aVar, n5a n5aVar2, n5a n5aVar3) {
        this.a = (byte) 0;
        this.b = n5aVar;
        this.c = n5aVar2;
        this.d = n5aVar3;
    }
}
