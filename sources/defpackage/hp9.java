package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
public class hp9 extends ViewGroup.MarginLayoutParams {
    public vp9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public hp9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        vp9 vp9Var = this.a;
        if (vp9Var == null) {
            return -1;
        }
        return vp9Var.c();
    }

    public hp9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hp9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hp9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public hp9(hp9 hp9Var) {
        super((ViewGroup.LayoutParams) hp9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
