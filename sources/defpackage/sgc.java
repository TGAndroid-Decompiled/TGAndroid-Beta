package defpackage;

import android.graphics.Point;
import android.view.View;
public final class sgc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final uq9 c;

    public sgc(uq9 uq9Var, View view) {
        this.c = uq9Var;
        hsa hsaVar = new hsa((Object) view, (rl4) hsa.p, 0.0f);
        uq9Var.c = hsaVar;
        hsaVar.m.a(1.0f);
        ((hsa) uq9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = gl.q;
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
            uq9 uq9Var = this.c;
            ((hsa) uq9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((hsa) uq9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((hsa) uq9Var.c).h();
            return;
        }
        this.b = false;
    }
}
