package defpackage;

import android.graphics.Point;
import android.view.View;
public final class nxc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final e29 c;

    public nxc(e29 e29Var, View view) {
        this.c = e29Var;
        j7b j7bVar = new j7b((Object) view, (ls4) j7b.p, 0.0f);
        e29Var.c = j7bVar;
        j7bVar.m.a(1.0f);
        ((j7b) e29Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = cm.q;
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
            e29 e29Var = this.c;
            ((j7b) e29Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((j7b) e29Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((j7b) e29Var.c).h();
            return;
        }
        this.b = false;
    }
}
