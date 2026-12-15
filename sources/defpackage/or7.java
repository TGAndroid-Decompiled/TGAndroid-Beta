package defpackage;

import android.content.Context;
import android.view.View;
public abstract class or7 extends jwa implements mr7, View.OnLayoutChangeListener {
    public final l99 U;
    public View V;
    public nr7 W;
    public ty0 a0;
    public int b0;
    public boolean c0;

    public or7(Context context) {
        super(context, null);
        this.U = new l99((byte) 3);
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
        nr7 nr7Var;
        if (view == this.V && (nr7Var = this.W) != null && ((j91) nr7Var).getListView() != null) {
            ag9 listView = ((j91) this.W).getListView();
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
        nr7 nr7Var = this.W;
        if (nr7Var != null) {
            nr7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c0 = false;
        nr7 nr7Var = this.W;
        if (nr7Var != null) {
            nr7Var.removeOnLayoutChangeListener(this);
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
        nr7 nr7Var;
        int max;
        if (view == this.V && (nr7Var = this.W) != null && ((j91) nr7Var).getListView() != null) {
            int top = this.W.getTop();
            if (i2 < 0) {
                if (top <= this.b0) {
                    ag9 listView = ((j91) this.W).getListView();
                    int K0 = ((lb6) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        bh9 M = listView.M(K0);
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

    public void setChildLayout(nr7 nr7Var) {
        if (this.W != nr7Var) {
            this.W = nr7Var;
            if (this.c0 && nr7Var != null) {
                j91 j91Var = (j91) nr7Var;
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
