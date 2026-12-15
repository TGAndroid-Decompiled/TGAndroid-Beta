package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class p28 extends lu2 {
    public final byte d;

    public p28(lb6 lb6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = lb6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = mg9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = mg9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).bottomMargin;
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
                ng9 ng9Var = (ng9) view.getLayoutParams();
                Rect rect = ((ng9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) ng9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ng9Var).rightMargin;
                break;
            default:
                ng9 ng9Var2 = (ng9) view.getLayoutParams();
                Rect rect2 = ((ng9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) ng9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ng9Var2).bottomMargin;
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
                ng9 ng9Var = (ng9) view.getLayoutParams();
                Rect rect = ((ng9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) ng9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ng9Var).bottomMargin;
                break;
            default:
                ng9 ng9Var2 = (ng9) view.getLayoutParams();
                Rect rect2 = ((ng9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) ng9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ng9Var2).rightMargin;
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
                w = mg9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = mg9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((lb6) this.b).m;
            default:
                return ((lb6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                lb6 lb6Var = (lb6) this.b;
                i = lb6Var.m;
                D = lb6Var.D();
                break;
            default:
                lb6 lb6Var2 = (lb6) this.b;
                i = lb6Var2.n;
                D = lb6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((lb6) this.b).D();
            default:
                return ((lb6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((lb6) this.b).k;
            default:
                return ((lb6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((lb6) this.b).l;
            default:
                return ((lb6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((lb6) this.b).C();
            default:
                return ((lb6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                lb6 lb6Var = (lb6) this.b;
                return (lb6Var.m - lb6Var.C()) - lb6Var.D();
            default:
                return ((lb6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((lb6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((lb6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((lb6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((lb6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((lb6) this.b).b;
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
                RecyclerView recyclerView2 = ((lb6) this.b).b;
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
