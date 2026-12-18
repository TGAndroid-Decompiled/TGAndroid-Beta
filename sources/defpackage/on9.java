package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class on9 extends ViewGroup.MarginLayoutParams {
    public co9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public on9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        co9 co9Var = this.a;
        if (co9Var == null) {
            return -1;
        }
        return co9Var.c();
    }

    public on9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public on9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public on9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public on9(on9 on9Var) {
        super((ViewGroup.LayoutParams) on9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
