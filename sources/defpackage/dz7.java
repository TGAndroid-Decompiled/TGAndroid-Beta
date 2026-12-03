package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class dz7 extends qt2 {
    public final byte d;

    public dz7(u86 u86Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = u86Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = zc9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = zc9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).bottomMargin;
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
                ad9 ad9Var = (ad9) view.getLayoutParams();
                Rect rect = ((ad9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ad9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var).rightMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                Rect rect2 = ((ad9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ad9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).bottomMargin;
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
                ad9 ad9Var = (ad9) view.getLayoutParams();
                Rect rect = ((ad9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ad9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var).bottomMargin;
                break;
            default:
                ad9 ad9Var2 = (ad9) view.getLayoutParams();
                Rect rect2 = ((ad9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ad9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ad9Var2).rightMargin;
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
                w = zc9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = zc9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).m;
            default:
                return ((u86) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                i = u86Var.m;
                D = u86Var.D();
                break;
            default:
                u86 u86Var2 = (u86) this.b;
                i = u86Var2.n;
                D = u86Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).D();
            default:
                return ((u86) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).k;
            default:
                return ((u86) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).l;
            default:
                return ((u86) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((u86) this.b).C();
            default:
                return ((u86) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                u86 u86Var = (u86) this.b;
                return (u86Var.m - u86Var.C()) - u86Var.D();
            default:
                return ((u86) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((u86) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((u86) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((u86) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((u86) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((u86) this.b).b;
                if (recyclerView != null) {
                    int L = recyclerView.e.L();
                    while (i2 < L) {
                        recyclerView.e.K(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((u86) this.b).b;
                if (recyclerView2 != null) {
                    int L2 = recyclerView2.e.L();
                    while (i2 < L2) {
                        recyclerView2.e.K(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
