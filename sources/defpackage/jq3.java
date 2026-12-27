package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class jq3 extends FrameLayout {
    public boolean a;
    public final kq3 b;

    public jq3(kq3 kq3Var, Context context) {
        super(context);
        this.b = kq3Var;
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
        kq3 kq3Var = this.b;
        int size = kq3Var.Q.size();
        int i7 = kq3Var.r;
        int i8 = 0;
        if (i7 == 0 && kq3Var.h == 0 && kq7.w1(kq3Var.J).W.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof oo0) {
            i3 = ((oo0) view).i3;
        } else {
            i3 = 0;
        }
        boolean z2 = kq3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((iq3) kq3Var.Q.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
            }
            if (kq3Var.V.O) {
                i4 += an.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
                }
                int i10 = size2 - i3;
                if (pxa.l1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = an.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((iq3) kq3Var.Q.get(i12)).a;
                    ArrayList arrayList = kq3Var.Q;
                    if (i13 == 0) {
                        if (((iq3) arrayList.get(i12)).f && !z2) {
                            if (pxa.l1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += an.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((iq3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = kq3Var.d;
                if (arrayList2 != null) {
                    i14 = de9.v(52.0f, (kq3Var.d.size() - 1) + (an.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= an.m;
                        if (!z2) {
                            if (!kq3Var.W) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof vp3) {
                                    i6 = ((vp3) getParent()).D3;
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
                            i4 -= an.m;
                            if (!z2) {
                                if (!kq3Var.W) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof vp3) {
                                        i6 = ((vp3) getParent()).D3;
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
        if (kq3Var.W) {
            i8 += an.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
