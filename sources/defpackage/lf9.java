package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class lf9 extends ViewGroup.MarginLayoutParams {
    public zf9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public lf9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        zf9 zf9Var = this.a;
        if (zf9Var == null) {
            return -1;
        }
        return zf9Var.b();
    }

    public final int b() {
        zf9 zf9Var = this.a;
        if (zf9Var == null) {
            return -1;
        }
        return zf9Var.c();
    }

    public lf9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(lf9 lf9Var) {
        super((ViewGroup.LayoutParams) lf9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
