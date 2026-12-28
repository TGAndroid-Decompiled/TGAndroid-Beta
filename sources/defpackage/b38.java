package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class b38 extends xt2 {
    public final byte d;

    public b38(tb6 tb6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = tb6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = vf9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = vf9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).bottomMargin;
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
                wf9 wf9Var = (wf9) view.getLayoutParams();
                Rect rect = ((wf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin;
                break;
            default:
                wf9 wf9Var2 = (wf9) view.getLayoutParams();
                Rect rect2 = ((wf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) wf9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) wf9Var2).bottomMargin;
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
                wf9 wf9Var = (wf9) view.getLayoutParams();
                Rect rect = ((wf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) wf9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin;
                break;
            default:
                wf9 wf9Var2 = (wf9) view.getLayoutParams();
                Rect rect2 = ((wf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) wf9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) wf9Var2).rightMargin;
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
                w = vf9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = vf9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((tb6) this.b).m;
            default:
                return ((tb6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                tb6 tb6Var = (tb6) this.b;
                i = tb6Var.m;
                D = tb6Var.D();
                break;
            default:
                tb6 tb6Var2 = (tb6) this.b;
                i = tb6Var2.n;
                D = tb6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((tb6) this.b).D();
            default:
                return ((tb6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((tb6) this.b).k;
            default:
                return ((tb6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((tb6) this.b).l;
            default:
                return ((tb6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((tb6) this.b).C();
            default:
                return ((tb6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                tb6 tb6Var = (tb6) this.b;
                return (tb6Var.m - tb6Var.C()) - tb6Var.D();
            default:
                return ((tb6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((tb6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((tb6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((tb6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((tb6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((tb6) this.b).b;
                if (recyclerView != null) {
                    int H = recyclerView.e.H();
                    while (i2 < H) {
                        recyclerView.e.G(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((tb6) this.b).b;
                if (recyclerView2 != null) {
                    int H2 = recyclerView2.e.H();
                    while (i2 < H2) {
                        recyclerView2.e.G(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
