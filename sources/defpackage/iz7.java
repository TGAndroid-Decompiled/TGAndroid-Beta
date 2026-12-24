package defpackage;

import android.content.Context;
import android.view.View;
public abstract class iz7 extends i6b implements gz7, View.OnLayoutChangeListener {
    public final gi9 a0;
    public View b0;
    public hz7 c0;
    public g01 d0;
    public int e0;
    public boolean f0;

    public iz7(Context context) {
        super(context, null);
        this.a0 = new gi9((byte) 3);
    }

    public final void R() {
        View view = this.b0;
        if (view != null && this.c0 != null) {
            this.e0 = (view.getMeasuredHeight() - this.b0.getPaddingBottom()) - this.c0.getMeasuredHeight();
        }
    }

    @Override
    public final void k(int i, View view) {
        this.a0.b = 0;
        g01 g01Var = this.d0;
        if (g01Var != null) {
            g01Var.onStopNestedScroll(view);
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        hz7 hz7Var;
        if (view == this.b0 && (hz7Var = this.c0) != null && ((ab1) hz7Var).getListView() != null) {
            uo9 listView = ((ab1) this.c0).getListView();
            if (this.c0.getTop() == this.e0) {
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
        this.f0 = true;
        hz7 hz7Var = this.c0;
        if (hz7Var != null) {
            hz7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f0 = false;
        hz7 hz7Var = this.c0;
        if (hz7Var != null) {
            hz7Var.removeOnLayoutChangeListener(this);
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
        this.a0.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        hz7 hz7Var;
        int max;
        if (view == this.b0 && (hz7Var = this.c0) != null && ((ab1) hz7Var).getListView() != null) {
            int top = this.c0.getTop();
            if (i2 < 0) {
                if (top <= this.e0) {
                    uo9 listView = ((ab1) this.c0).getListView();
                    int K0 = ((di6) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        vp9 N = listView.N(K0);
                        if (N != null) {
                            i4 = N.a.getTop();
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
                } else if (this.d0 != null && !this.b0.canScrollVertically(i2)) {
                    this.d0.onNestedScroll(view, 0, 0, i, i2);
                    return;
                } else {
                    return;
                }
            }
            g01 g01Var = this.d0;
            if (g01Var != null) {
                g01Var.onNestedPreScroll(view, i, i2, iArr);
            }
        }
    }

    public void setBottomSheetContainerView(g01 g01Var) {
        this.d0 = g01Var;
    }

    public void setChildLayout(hz7 hz7Var) {
        if (this.c0 != hz7Var) {
            this.c0 = hz7Var;
            if (this.f0 && hz7Var != null) {
                ab1 ab1Var = (ab1) hz7Var;
                if (ab1Var.getListView() != null) {
                    ab1Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.b0 = view;
        R();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
