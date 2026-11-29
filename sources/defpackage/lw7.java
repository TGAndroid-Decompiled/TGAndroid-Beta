package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class lw7 extends bt2 {
    public final byte d;

    public lw7(v66 v66Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = v66Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = ia9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = ia9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).bottomMargin;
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
                ja9 ja9Var = (ja9) view.getLayoutParams();
                Rect rect = ((ja9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ja9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var).rightMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                Rect rect2 = ((ja9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ja9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).bottomMargin;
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
                ja9 ja9Var = (ja9) view.getLayoutParams();
                Rect rect = ((ja9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ja9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var).bottomMargin;
                break;
            default:
                ja9 ja9Var2 = (ja9) view.getLayoutParams();
                Rect rect2 = ((ja9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ja9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ja9Var2).rightMargin;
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
                w = ia9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = ia9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((ja9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).m;
            default:
                return ((v66) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                i = v66Var.m;
                D = v66Var.D();
                break;
            default:
                v66 v66Var2 = (v66) this.b;
                i = v66Var2.n;
                D = v66Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).D();
            default:
                return ((v66) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).k;
            default:
                return ((v66) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).l;
            default:
                return ((v66) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((v66) this.b).C();
            default:
                return ((v66) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                v66 v66Var = (v66) this.b;
                return (v66Var.m - v66Var.C()) - v66Var.D();
            default:
                return ((v66) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((v66) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((v66) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((v66) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((v66) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((v66) this.b).b;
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
                RecyclerView recyclerView2 = ((v66) this.b).b;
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
