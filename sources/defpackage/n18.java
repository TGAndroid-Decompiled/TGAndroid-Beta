package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class n18 extends zt2 {
    public final byte d;

    public n18(pa6 pa6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = pa6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = kf9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = kf9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).bottomMargin;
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
                lf9 lf9Var = (lf9) view.getLayoutParams();
                Rect rect = ((lf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin;
                break;
            default:
                lf9 lf9Var2 = (lf9) view.getLayoutParams();
                Rect rect2 = ((lf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) lf9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) lf9Var2).bottomMargin;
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
                lf9 lf9Var = (lf9) view.getLayoutParams();
                Rect rect = ((lf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) lf9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin;
                break;
            default:
                lf9 lf9Var2 = (lf9) view.getLayoutParams();
                Rect rect2 = ((lf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) lf9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) lf9Var2).rightMargin;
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
                w = kf9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = kf9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((pa6) this.b).m;
            default:
                return ((pa6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                pa6 pa6Var = (pa6) this.b;
                i = pa6Var.m;
                D = pa6Var.D();
                break;
            default:
                pa6 pa6Var2 = (pa6) this.b;
                i = pa6Var2.n;
                D = pa6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((pa6) this.b).D();
            default:
                return ((pa6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((pa6) this.b).k;
            default:
                return ((pa6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((pa6) this.b).l;
            default:
                return ((pa6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((pa6) this.b).C();
            default:
                return ((pa6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                pa6 pa6Var = (pa6) this.b;
                return (pa6Var.m - pa6Var.C()) - pa6Var.D();
            default:
                return ((pa6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((pa6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((pa6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((pa6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((pa6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((pa6) this.b).b;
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
                RecyclerView recyclerView2 = ((pa6) this.b).b;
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
