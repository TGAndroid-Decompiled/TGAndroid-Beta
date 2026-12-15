package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class tg9 extends ViewGroup.MarginLayoutParams {
    public hh9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public tg9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        hh9 hh9Var = this.a;
        if (hh9Var == null) {
            return -1;
        }
        return hh9Var.b();
    }

    public final int b() {
        hh9 hh9Var = this.a;
        if (hh9Var == null) {
            return -1;
        }
        return hh9Var.c();
    }

    public tg9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public tg9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public tg9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public tg9(tg9 tg9Var) {
        super((ViewGroup.LayoutParams) tg9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
