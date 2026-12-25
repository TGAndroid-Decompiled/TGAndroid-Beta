package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class ho9 extends ViewGroup.MarginLayoutParams {
    public vo9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public ho9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        vo9 vo9Var = this.a;
        if (vo9Var == null) {
            return -1;
        }
        return vo9Var.c();
    }

    public ho9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ho9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ho9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ho9(ho9 ho9Var) {
        super((ViewGroup.LayoutParams) ho9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
