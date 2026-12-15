package defpackage;

import android.content.Context;
import android.view.View;
public abstract class sr7 extends nwa implements qr7, View.OnLayoutChangeListener {
    public final p99 U;
    public View V;
    public rr7 W;
    public ty0 a0;
    public int b0;
    public boolean c0;

    public sr7(Context context) {
        super(context, null);
        this.U = new p99((byte) 3);
    }

    public final void R() {
        View view = this.V;
        if (view != null && this.W != null) {
            this.b0 = (view.getMeasuredHeight() - this.V.getPaddingBottom()) - this.W.getMeasuredHeight();
        }
    }

    @Override
    public final void k(int i, View view) {
        this.U.b = 0;
        ty0 ty0Var = this.a0;
        if (ty0Var != null) {
            ty0Var.onStopNestedScroll(view);
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        rr7 rr7Var;
        if (view == this.V && (rr7Var = this.W) != null && ((j91) rr7Var).getListView() != null) {
            eg9 listView = ((j91) this.W).getListView();
            if (this.W.getTop() == this.b0) {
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
        this.c0 = true;
        rr7 rr7Var = this.W;
        if (rr7Var != null) {
            rr7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c0 = false;
        rr7 rr7Var = this.W;
        if (rr7Var != null) {
            rr7Var.removeOnLayoutChangeListener(this);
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
        this.U.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        rr7 rr7Var;
        int max;
        if (view == this.V && (rr7Var = this.W) != null && ((j91) rr7Var).getListView() != null) {
            int top = this.W.getTop();
            if (i2 < 0) {
                if (top <= this.b0) {
                    eg9 listView = ((j91) this.W).getListView();
                    int K0 = ((ob6) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        fh9 M = listView.M(K0);
                        if (M != null) {
                            i4 = M.a.getTop();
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
                } else if (this.a0 != null && !this.V.canScrollVertically(i2)) {
                    this.a0.onNestedScroll(view, 0, 0, i, i2);
                    return;
                } else {
                    return;
                }
            }
            ty0 ty0Var = this.a0;
            if (ty0Var != null) {
                ty0Var.onNestedPreScroll(view, i, i2, iArr);
            }
        }
    }

    public void setBottomSheetContainerView(ty0 ty0Var) {
        this.a0 = ty0Var;
    }

    public void setChildLayout(rr7 rr7Var) {
        if (this.W != rr7Var) {
            this.W = rr7Var;
            if (this.c0 && rr7Var != null) {
                j91 j91Var = (j91) rr7Var;
                if (j91Var.getListView() != null) {
                    j91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.V = view;
        R();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
