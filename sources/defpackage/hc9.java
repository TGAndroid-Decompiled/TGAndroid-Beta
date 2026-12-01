package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class hc9 extends ViewGroup.MarginLayoutParams {
    public vc9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public hc9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        vc9 vc9Var = this.a;
        if (vc9Var == null) {
            return -1;
        }
        return vc9Var.b();
    }

    public final int b() {
        vc9 vc9Var = this.a;
        if (vc9Var == null) {
            return -1;
        }
        return vc9Var.c();
    }

    public hc9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hc9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hc9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hc9(hc9 hc9Var) {
        super((ViewGroup.LayoutParams) hc9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
