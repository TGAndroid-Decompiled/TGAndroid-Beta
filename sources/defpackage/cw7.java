package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class cw7 extends es2 {
    public final byte d;

    public cw7(a66 a66Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = a66Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = y99.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = y99.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).bottomMargin;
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
                z99 z99Var = (z99) view.getLayoutParams();
                Rect rect = ((z99) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) z99Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var).rightMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                Rect rect2 = ((z99) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) z99Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var2).bottomMargin;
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
                z99 z99Var = (z99) view.getLayoutParams();
                Rect rect = ((z99) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) z99Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin;
                break;
            default:
                z99 z99Var2 = (z99) view.getLayoutParams();
                Rect rect2 = ((z99) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) z99Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) z99Var2).rightMargin;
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
                w = y99.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = y99.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).m;
            default:
                return ((a66) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                i = a66Var.m;
                D = a66Var.D();
                break;
            default:
                a66 a66Var2 = (a66) this.b;
                i = a66Var2.n;
                D = a66Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).D();
            default:
                return ((a66) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).k;
            default:
                return ((a66) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).l;
            default:
                return ((a66) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((a66) this.b).C();
            default:
                return ((a66) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                a66 a66Var = (a66) this.b;
                return (a66Var.m - a66Var.C()) - a66Var.D();
            default:
                return ((a66) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((a66) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((a66) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((a66) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((a66) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((a66) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.J(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((a66) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.J(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
