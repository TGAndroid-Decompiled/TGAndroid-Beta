package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class oi9 extends ViewGroup.MarginLayoutParams {
    public cj9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public oi9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        cj9 cj9Var = this.a;
        if (cj9Var == null) {
            return -1;
        }
        return cj9Var.c();
    }

    public oi9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oi9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oi9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oi9(oi9 oi9Var) {
        super((ViewGroup.LayoutParams) oi9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
