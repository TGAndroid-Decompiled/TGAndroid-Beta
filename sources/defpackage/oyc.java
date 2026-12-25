package defpackage;

import android.graphics.Point;
import android.view.View;
public final class oyc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final xg8 c;

    public oyc(xg8 xg8Var, View view) {
        this.c = xg8Var;
        h8b h8bVar = new h8b((Object) view, (pt4) h8b.p, 0.0f);
        xg8Var.c = h8bVar;
        h8bVar.m.a(1.0f);
        ((h8b) xg8Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = cn.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.a;
        if (bool == null || bool.booleanValue() != z) {
            this.a = Boolean.valueOf(z);
            this.b = true;
        }
        if (i6 != 0 && i6 != i2 && !this.b) {
            xg8 xg8Var = this.c;
            ((h8b) xg8Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((h8b) xg8Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((h8b) xg8Var.c).h();
            return;
        }
        this.b = false;
    }
}
