package defpackage;

import android.content.Context;
import android.view.View;
public abstract class rp7 extends bua implements pp7, View.OnLayoutChangeListener {
    public final e79 q0;
    public View r0;
    public qp7 s0;
    public jy0 t0;
    public int u0;
    public boolean v0;

    public rp7(Context context) {
        super(context, null);
        this.q0 = new e79((byte) 3);
    }

    public final void Z() {
        View view = this.r0;
        if (view != null && this.s0 != null) {
            this.u0 = (view.getMeasuredHeight() - this.r0.getPaddingBottom()) - this.s0.getMeasuredHeight();
        }
    }

    @Override
    public final void k(int i, View view) {
        this.q0.b = 0;
        jy0 jy0Var = this.t0;
        if (jy0Var != null) {
            jy0Var.onStopNestedScroll(view);
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        qp7 qp7Var;
        if (view == this.r0 && (qp7Var = this.s0) != null && ((v81) qp7Var).getListView() != null) {
            td9 listView = ((v81) this.s0).getListView();
            if (this.s0.getTop() == this.u0) {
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
        this.v0 = true;
        qp7 qp7Var = this.s0;
        if (qp7Var != null) {
            qp7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0 = false;
        qp7 qp7Var = this.s0;
        if (qp7Var != null) {
            qp7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Z();
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Z();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.q0.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        qp7 qp7Var;
        int max;
        if (view == this.r0 && (qp7Var = this.s0) != null && ((v81) qp7Var).getListView() != null) {
            int top = this.s0.getTop();
            if (i2 < 0) {
                if (top <= this.u0) {
                    td9 listView = ((v81) this.s0).getListView();
                    int K0 = ((g96) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        ue9 L = listView.L(K0);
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
                } else if (this.t0 != null && !this.r0.canScrollVertically(i2)) {
                    this.t0.onNestedScroll(view, 0, 0, i, i2);
                    return;
                } else {
                    return;
                }
            }
            jy0 jy0Var = this.t0;
            if (jy0Var != null) {
                jy0Var.onNestedPreScroll(view, i, i2, iArr);
            }
        }
    }

    public void setBottomSheetContainerView(jy0 jy0Var) {
        this.t0 = jy0Var;
    }

    public void setChildLayout(qp7 qp7Var) {
        if (this.s0 != qp7Var) {
            this.s0 = qp7Var;
            if (this.v0 && qp7Var != null) {
                v81 v81Var = (v81) qp7Var;
                if (v81Var.getListView() != null) {
                    v81Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        Z();
    }

    public void setTargetListView(View view) {
        this.r0 = view;
        Z();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
