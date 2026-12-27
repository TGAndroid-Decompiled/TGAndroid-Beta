package defpackage;

import android.graphics.Point;
import android.view.View;
public final class fje implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final sh8 c;

    public fje(sh8 sh8Var, View view) {
        this.c = sh8Var;
        z8b z8bVar = new z8b((Object) view, (kt4) z8b.p, 0.0f);
        sh8Var.c = z8bVar;
        z8bVar.m.a(1.0f);
        ((z8b) sh8Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = an.q;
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
            sh8 sh8Var = this.c;
            ((z8b) sh8Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((z8b) sh8Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((z8b) sh8Var.c).h();
            return;
        }
        this.b = false;
    }
}
