package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class bd9 extends ViewGroup.MarginLayoutParams {
    public pd9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public bd9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        pd9 pd9Var = this.a;
        if (pd9Var == null) {
            return -1;
        }
        return pd9Var.b();
    }

    public final int b() {
        pd9 pd9Var = this.a;
        if (pd9Var == null) {
            return -1;
        }
        return pd9Var.c();
    }

    public bd9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bd9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bd9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bd9(bd9 bd9Var) {
        super((ViewGroup.LayoutParams) bd9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
