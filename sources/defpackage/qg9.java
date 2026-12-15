package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class qg9 extends ViewGroup.MarginLayoutParams {
    public eh9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public qg9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        eh9 eh9Var = this.a;
        if (eh9Var == null) {
            return -1;
        }
        return eh9Var.b();
    }

    public final int b() {
        eh9 eh9Var = this.a;
        if (eh9Var == null) {
            return -1;
        }
        return eh9Var.c();
    }

    public qg9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qg9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qg9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qg9(qg9 qg9Var) {
        super((ViewGroup.LayoutParams) qg9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
