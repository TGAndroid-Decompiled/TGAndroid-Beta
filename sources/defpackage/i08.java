package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class i08 extends is2 {
    public final byte d;

    public i08(l86 l86Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = l86Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = cc9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = cc9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                dc9 dc9Var = (dc9) view.getLayoutParams();
                Rect rect = ((dc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin;
                break;
            default:
                dc9 dc9Var2 = (dc9) view.getLayoutParams();
                Rect rect2 = ((dc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) dc9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dc9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                dc9 dc9Var = (dc9) view.getLayoutParams();
                Rect rect = ((dc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) dc9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dc9Var).bottomMargin;
                break;
            default:
                dc9 dc9Var2 = (dc9) view.getLayoutParams();
                Rect rect2 = ((dc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) dc9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dc9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                w = cc9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = cc9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((dc9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((l86) this.b).m;
            default:
                return ((l86) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                l86 l86Var = (l86) this.b;
                i = l86Var.m;
                D = l86Var.D();
                break;
            default:
                l86 l86Var2 = (l86) this.b;
                i = l86Var2.n;
                D = l86Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((l86) this.b).D();
            default:
                return ((l86) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((l86) this.b).k;
            default:
                return ((l86) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((l86) this.b).l;
            default:
                return ((l86) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((l86) this.b).C();
            default:
                return ((l86) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                l86 l86Var = (l86) this.b;
                return (l86Var.m - l86Var.C()) - l86Var.D();
            default:
                return ((l86) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((l86) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((l86) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((l86) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((l86) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((l86) this.b).b;
                if (recyclerView != null) {
                    int I = recyclerView.e.I();
                    while (i2 < I) {
                        recyclerView.e.H(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((l86) this.b).b;
                if (recyclerView2 != null) {
                    int I2 = recyclerView2.e.I();
                    while (i2 < I2) {
                        recyclerView2.e.H(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
