package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class jx7 extends fs2 {
    public final byte d;

    public jx7(e76 e76Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = e76Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = fb9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = fb9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).bottomMargin;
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
                gb9 gb9Var = (gb9) view.getLayoutParams();
                Rect rect = ((gb9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) gb9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var).rightMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                Rect rect2 = ((gb9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) gb9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).bottomMargin;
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
                gb9 gb9Var = (gb9) view.getLayoutParams();
                Rect rect = ((gb9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) gb9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin;
                break;
            default:
                gb9 gb9Var2 = (gb9) view.getLayoutParams();
                Rect rect2 = ((gb9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) gb9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) gb9Var2).rightMargin;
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
                w = fb9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = fb9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((gb9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).m;
            default:
                return ((e76) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                i = e76Var.m;
                D = e76Var.D();
                break;
            default:
                e76 e76Var2 = (e76) this.b;
                i = e76Var2.n;
                D = e76Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).D();
            default:
                return ((e76) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).k;
            default:
                return ((e76) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).l;
            default:
                return ((e76) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((e76) this.b).C();
            default:
                return ((e76) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                e76 e76Var = (e76) this.b;
                return (e76Var.m - e76Var.C()) - e76Var.D();
            default:
                return ((e76) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((e76) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((e76) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((e76) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((e76) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((e76) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.I(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((e76) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.I(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
