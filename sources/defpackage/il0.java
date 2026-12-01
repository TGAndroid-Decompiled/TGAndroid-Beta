package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class il0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public il0(ko4 ko4Var) {
        this.a = (byte) 1;
        this.d = ko4Var;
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
                ((p3a) obj3).setProgress(jl0.i1);
                ((p3a) obj2).setProgress(jl0.j1);
                ((p3a) obj).setProgress(jl0.k1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                ko4 ko4Var = (ko4) obj;
                io4 io4Var = ko4Var.b;
                if (io4Var.e() && !rect.equals(rect2)) {
                    ko4Var.h = true;
                    if (io4Var.e()) {
                        ko4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public il0(p3a p3aVar, p3a p3aVar2, p3a p3aVar3) {
        this.a = (byte) 0;
        this.b = p3aVar;
        this.c = p3aVar2;
        this.d = p3aVar3;
    }
}
