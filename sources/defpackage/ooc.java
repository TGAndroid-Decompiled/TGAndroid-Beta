package defpackage;

import android.graphics.Point;
import android.view.View;
public final class ooc implements View.OnLayoutChangeListener {
    public Boolean a;
    public boolean b;
    public final en9 c;

    public ooc(en9 en9Var, View view) {
        this.c = en9Var;
        pza pzaVar = new pza((Object) view, (to4) pza.p, 0.0f);
        en9Var.c = pzaVar;
        pzaVar.m.a(1.0f);
        ((pza) en9Var.c).m.b(350.0f);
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
            en9 en9Var = this.c;
            ((pza) en9Var.c).d();
            if (view.getVisibility() != 0) {
                view.setTranslationY(0.0f);
                return;
            }
            ((pza) en9Var.c).m.i = 0.0d;
            view.setTranslationY((i6 - i2) + 0.0f);
            ((pza) en9Var.c).h();
            return;
        }
        this.b = false;
    }
}
