package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class u28 extends lu2 {
    public final byte d;

    public u28(ob6 ob6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = ob6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = qg9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = qg9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).bottomMargin;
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
                rg9 rg9Var = (rg9) view.getLayoutParams();
                Rect rect = ((rg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin;
                break;
            default:
                rg9 rg9Var2 = (rg9) view.getLayoutParams();
                Rect rect2 = ((rg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) rg9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) rg9Var2).bottomMargin;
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
                rg9 rg9Var = (rg9) view.getLayoutParams();
                Rect rect = ((rg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) rg9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin;
                break;
            default:
                rg9 rg9Var2 = (rg9) view.getLayoutParams();
                Rect rect2 = ((rg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) rg9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) rg9Var2).rightMargin;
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
                w = qg9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = qg9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((ob6) this.b).m;
            default:
                return ((ob6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                ob6 ob6Var = (ob6) this.b;
                i = ob6Var.m;
                D = ob6Var.D();
                break;
            default:
                ob6 ob6Var2 = (ob6) this.b;
                i = ob6Var2.n;
                D = ob6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((ob6) this.b).D();
            default:
                return ((ob6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((ob6) this.b).k;
            default:
                return ((ob6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((ob6) this.b).l;
            default:
                return ((ob6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((ob6) this.b).C();
            default:
                return ((ob6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                ob6 ob6Var = (ob6) this.b;
                return (ob6Var.m - ob6Var.C()) - ob6Var.D();
            default:
                return ((ob6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((ob6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((ob6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((ob6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((ob6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((ob6) this.b).b;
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
                RecyclerView recyclerView2 = ((ob6) this.b).b;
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
