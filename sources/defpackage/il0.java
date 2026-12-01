package defpackage;

import android.graphics.Rect;
import android.view.View;
public final class il0 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public il0(lo4 lo4Var) {
        this.a = (byte) 1;
        this.d = lo4Var;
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
                ((o3a) obj3).setProgress(jl0.i1);
                ((o3a) obj2).setProgress(jl0.j1);
                ((o3a) obj).setProgress(jl0.k1);
                return;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                lo4 lo4Var = (lo4) obj;
                jo4 jo4Var = lo4Var.b;
                if (jo4Var.e() && !rect.equals(rect2)) {
                    lo4Var.h = true;
                    if (jo4Var.e()) {
                        lo4Var.c();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public il0(o3a o3aVar, o3a o3aVar2, o3a o3aVar3) {
        this.a = (byte) 0;
        this.b = o3aVar;
        this.c = o3aVar2;
        this.d = o3aVar3;
    }
}
