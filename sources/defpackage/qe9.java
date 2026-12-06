package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class qe9 extends ViewGroup.MarginLayoutParams {
    public ef9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public qe9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ef9 ef9Var = this.a;
        if (ef9Var == null) {
            return -1;
        }
        return ef9Var.b();
    }

    public final int b() {
        ef9 ef9Var = this.a;
        if (ef9Var == null) {
            return -1;
        }
        return ef9Var.c();
    }

    public qe9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qe9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qe9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public qe9(qe9 qe9Var) {
        super((ViewGroup.LayoutParams) qe9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
