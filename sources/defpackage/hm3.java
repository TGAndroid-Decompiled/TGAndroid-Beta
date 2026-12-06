package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class hm3 extends FrameLayout {
    public boolean a;
    public final im3 b;

    public hm3(im3 im3Var, Context context) {
        super(context);
        this.b = im3Var;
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
        im3 im3Var = this.b;
        int size = im3Var.N.size();
        int i7 = im3Var.r;
        int i8 = 0;
        if (i7 == 0 && im3Var.h == 0 && qh7.s1(im3Var.G).T.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof vm0) {
            i3 = ((vm0) view).g3;
        } else {
            i3 = 0;
        }
        boolean z2 = im3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((gm3) im3Var.N.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
            }
            if (im3Var.S.L) {
                i4 += ul.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
                }
                int i10 = size2 - i3;
                if (fma.k1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = ul.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((gm3) im3Var.N.get(i12)).a;
                    ArrayList arrayList = im3Var.N;
                    if (i13 == 0) {
                        if (((gm3) arrayList.get(i12)).f && !z2) {
                            if (fma.k1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += ul.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((gm3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = im3Var.d;
                if (arrayList2 != null) {
                    i14 = to9.w(52.0f, (im3Var.d.size() - 1) + (ul.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= ul.m;
                        if (!z2) {
                            if (!im3Var.T) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof tl3) {
                                    i6 = ((tl3) getParent()).B3;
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
                            i4 -= ul.m;
                            if (!z2) {
                                if (!im3Var.T) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof tl3) {
                                        i6 = ((tl3) getParent()).B3;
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
        if (im3Var.T) {
            i8 += ul.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
