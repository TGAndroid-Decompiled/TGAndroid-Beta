package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class dc9 extends ViewGroup.MarginLayoutParams {
    public rc9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public dc9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        rc9 rc9Var = this.a;
        if (rc9Var == null) {
            return -1;
        }
        return rc9Var.c();
    }

    public dc9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public dc9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public dc9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public dc9(dc9 dc9Var) {
        super((ViewGroup.LayoutParams) dc9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
