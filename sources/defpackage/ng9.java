package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class ng9 extends ViewGroup.MarginLayoutParams {
    public bh9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public ng9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        bh9 bh9Var = this.a;
        if (bh9Var == null) {
            return -1;
        }
        return bh9Var.b();
    }

    public final int b() {
        bh9 bh9Var = this.a;
        if (bh9Var == null) {
            return -1;
        }
        return bh9Var.c();
    }

    public ng9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ng9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ng9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ng9(ng9 ng9Var) {
        super((ViewGroup.LayoutParams) ng9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
