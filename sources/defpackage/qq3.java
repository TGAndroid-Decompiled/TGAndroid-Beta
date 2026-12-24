package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class qq3 extends FrameLayout {
    public boolean a;
    public final rq3 b;

    public qq3(rq3 rq3Var, Context context) {
        super(context);
        this.b = rq3Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        float f;
        int i5;
        int i6;
        float f2;
        rq3 rq3Var = this.b;
        int size = rq3Var.Q.size();
        int i7 = rq3Var.r;
        int i8 = 0;
        if (i7 == 0 && rq3Var.h == 0 && pq7.v1(rq3Var.J).W.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof so0) {
            i3 = ((so0) view).i3;
        } else {
            i3 = 0;
        }
        boolean z2 = rq3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((pq3) rq3Var.Q.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
            }
            if (rq3Var.V.O) {
                i4 += cn.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
                }
                int i10 = size2 - i3;
                if (yxa.l1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = cn.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((pq3) rq3Var.Q.get(i12)).a;
                    ArrayList arrayList = rq3Var.Q;
                    if (i13 == 0) {
                        if (((pq3) arrayList.get(i12)).f && !z2) {
                            if (yxa.l1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += cn.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((pq3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = rq3Var.d;
                if (arrayList2 != null) {
                    i14 = dg9.w(52.0f, (rq3Var.d.size() - 1) + (cn.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= cn.m;
                        if (!z2) {
                            if (!rq3Var.W) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof cq3) {
                                    i6 = ((cq3) getParent()).D3;
                                    i4 -= i6;
                                }
                            }
                        }
                        i4 -= i9;
                    }
                } else {
                    int i15 = i14 - i10;
                    if (i15 < i5) {
                        i4 = (i5 - i15) - paddingBottom;
                        if (i9 != 0) {
                            i4 -= cn.m;
                            if (!z2) {
                                if (!rq3Var.W) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof cq3) {
                                        i6 = ((cq3) getParent()).D3;
                                        i4 -= i6;
                                    }
                                }
                            }
                            i4 -= i9;
                        }
                    }
                }
            }
            i4 = 0;
        }
        if (i4 >= 0) {
            i8 = i4;
        }
        if (rq3Var.W) {
            i8 += cn.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
