package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class ja9 extends ViewGroup.MarginLayoutParams {
    public xa9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public ja9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        xa9 xa9Var = this.a;
        if (xa9Var == null) {
            return -1;
        }
        return xa9Var.b();
    }

    public final int b() {
        xa9 xa9Var = this.a;
        if (xa9Var == null) {
            return -1;
        }
        return xa9Var.c();
    }

    public ja9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ja9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ja9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ja9(ja9 ja9Var) {
        super((ViewGroup.LayoutParams) ja9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
