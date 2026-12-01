package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class ny7 extends ys2 {
    public final byte d;

    public ny7(b86 b86Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = b86Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = jc9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = jc9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).bottomMargin;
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
                kc9 kc9Var = (kc9) view.getLayoutParams();
                Rect rect = ((kc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin;
                break;
            default:
                kc9 kc9Var2 = (kc9) view.getLayoutParams();
                Rect rect2 = ((kc9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) kc9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) kc9Var2).bottomMargin;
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
                kc9 kc9Var = (kc9) view.getLayoutParams();
                Rect rect = ((kc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) kc9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) kc9Var).bottomMargin;
                break;
            default:
                kc9 kc9Var2 = (kc9) view.getLayoutParams();
                Rect rect2 = ((kc9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) kc9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) kc9Var2).rightMargin;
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
                w = jc9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = jc9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((kc9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((b86) this.b).m;
            default:
                return ((b86) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                b86 b86Var = (b86) this.b;
                i = b86Var.m;
                D = b86Var.D();
                break;
            default:
                b86 b86Var2 = (b86) this.b;
                i = b86Var2.n;
                D = b86Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((b86) this.b).D();
            default:
                return ((b86) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((b86) this.b).k;
            default:
                return ((b86) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((b86) this.b).l;
            default:
                return ((b86) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((b86) this.b).C();
            default:
                return ((b86) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                b86 b86Var = (b86) this.b;
                return (b86Var.m - b86Var.C()) - b86Var.D();
            default:
                return ((b86) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((b86) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((b86) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((b86) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((b86) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((b86) this.b).b;
                if (recyclerView != null) {
                    int M = recyclerView.e.M();
                    while (i2 < M) {
                        recyclerView.e.K(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((b86) this.b).b;
                if (recyclerView2 != null) {
                    int M2 = recyclerView2.e.M();
                    while (i2 < M2) {
                        recyclerView2.e.K(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
