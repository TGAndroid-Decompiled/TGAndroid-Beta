package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class ad9 extends ViewGroup.MarginLayoutParams {
    public od9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public ad9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        od9 od9Var = this.a;
        if (od9Var == null) {
            return -1;
        }
        return od9Var.b();
    }

    public final int b() {
        od9 od9Var = this.a;
        if (od9Var == null) {
            return -1;
        }
        return od9Var.c();
    }

    public ad9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ad9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ad9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ad9(ad9 ad9Var) {
        super((ViewGroup.LayoutParams) ad9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
