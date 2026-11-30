package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class gb9 extends ViewGroup.MarginLayoutParams {
    public ub9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public gb9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ub9 ub9Var = this.a;
        if (ub9Var == null) {
            return -1;
        }
        return ub9Var.b();
    }

    public final int b() {
        ub9 ub9Var = this.a;
        if (ub9Var == null) {
            return -1;
        }
        return ub9Var.c();
    }

    public gb9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public gb9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public gb9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public gb9(gb9 gb9Var) {
        super((ViewGroup.LayoutParams) gb9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
