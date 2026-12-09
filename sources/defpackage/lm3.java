package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class lm3 extends FrameLayout {
    public boolean a;
    public final mm3 b;

    public lm3(mm3 mm3Var, Context context) {
        super(context);
        this.b = mm3Var;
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
        mm3 mm3Var = this.b;
        int size = mm3Var.N.size();
        int i7 = mm3Var.r;
        int i8 = 0;
        if (i7 == 0 && mm3Var.h == 0 && xi7.s1(mm3Var.G).T.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof an0) {
            i3 = ((an0) view).g3;
        } else {
            i3 = 0;
        }
        boolean z2 = mm3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((km3) mm3Var.N.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
            }
            if (mm3Var.S.L) {
                i4 += bm.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (bm.q.y - a.getCurrentActionBarHeight()) - bm.m;
                }
                int i10 = size2 - i3;
                if (bna.k1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = bm.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((km3) mm3Var.N.get(i12)).a;
                    ArrayList arrayList = mm3Var.N;
                    if (i13 == 0) {
                        if (((km3) arrayList.get(i12)).f && !z2) {
                            if (bna.k1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += bm.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((km3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = mm3Var.d;
                if (arrayList2 != null) {
                    i14 = op9.w(52.0f, (mm3Var.d.size() - 1) + (bm.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= bm.m;
                        if (!z2) {
                            if (!mm3Var.T) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof xl3) {
                                    i6 = ((xl3) getParent()).B3;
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
                            i4 -= bm.m;
                            if (!z2) {
                                if (!mm3Var.T) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof xl3) {
                                        i6 = ((xl3) getParent()).B3;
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
        if (mm3Var.T) {
            i8 += bm.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
