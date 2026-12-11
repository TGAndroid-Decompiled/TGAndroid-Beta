package defpackage;

import android.content.Context;
import android.view.View;
public abstract class sq7 extends bva implements qq7, View.OnLayoutChangeListener {
    public final k89 T;
    public View U;
    public rq7 V;
    public ty0 W;
    public int a0;
    public boolean b0;

    public sq7(Context context) {
        super(context, null);
        this.T = new k89((byte) 3);
    }

    public final void R() {
        View view = this.U;
        if (view != null && this.V != null) {
            this.a0 = (view.getMeasuredHeight() - this.U.getPaddingBottom()) - this.V.getMeasuredHeight();
        }
    }

    @Override
    public final void k(int i, View view) {
        this.T.b = 0;
        ty0 ty0Var = this.W;
        if (ty0Var != null) {
            ty0Var.onStopNestedScroll(view);
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        rq7 rq7Var;
        if (view == this.U && (rq7Var = this.V) != null && ((g91) rq7Var).getListView() != null) {
            ye9 listView = ((g91) this.V).getListView();
            if (this.V.getTop() == this.a0) {
                iArr[1] = i4;
                listView.scrollBy(0, i4);
            }
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (view.isAttachedToWindow() && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0 = true;
        rq7 rq7Var = this.V;
        if (rq7Var != null) {
            rq7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0 = false;
        rq7 rq7Var = this.V;
        if (rq7Var != null) {
            rq7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        R();
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        R();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        rq7 rq7Var;
        int max;
        if (view == this.U && (rq7Var = this.V) != null && ((g91) rq7Var).getListView() != null) {
            int top = this.V.getTop();
            if (i2 < 0) {
                if (top <= this.a0) {
                    ye9 listView = ((g91) this.V).getListView();
                    int K0 = ((pa6) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        zf9 L = listView.L(K0);
                        if (L != null) {
                            i4 = L.a.getTop();
                        }
                        int paddingTop = listView.getPaddingTop();
                        if (i4 != paddingTop || K0 != 0) {
                            if (K0 != 0) {
                                max = i2;
                            } else {
                                max = Math.max(i2, i4 - paddingTop);
                            }
                            iArr[1] = max;
                            listView.scrollBy(0, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (this.W != null && !this.U.canScrollVertically(i2)) {
                    this.W.onNestedScroll(view, 0, 0, i, i2);
                    return;
                } else {
                    return;
                }
            }
            ty0 ty0Var = this.W;
            if (ty0Var != null) {
                ty0Var.onNestedPreScroll(view, i, i2, iArr);
            }
        }
    }

    public void setBottomSheetContainerView(ty0 ty0Var) {
        this.W = ty0Var;
    }

    public void setChildLayout(rq7 rq7Var) {
        if (this.V != rq7Var) {
            this.V = rq7Var;
            if (this.b0 && rq7Var != null) {
                g91 g91Var = (g91) rq7Var;
                if (g91Var.getListView() != null) {
                    g91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.U = view;
        R();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
