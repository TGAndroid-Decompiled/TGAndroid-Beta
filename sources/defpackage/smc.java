package defpackage;

import android.graphics.Point;
import android.view.View;
public final class smc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final kv9 c;

    public smc(kv9 kv9Var, View view) {
        this.c = kv9Var;
        fya fyaVar = new fya((Object) view, (do4) fya.p, 0.0f);
        kv9Var.c = fyaVar;
        fyaVar.m.a(1.0f);
        ((fya) kv9Var.c).m.b(350.0f);
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        Point point = bm.q;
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
            kv9 kv9Var = this.c;
            ((fya) kv9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((fya) kv9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((fya) kv9Var.c).h();
            return;
        }
        this.b = false;
    }
}
