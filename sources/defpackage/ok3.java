package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class ok3 extends FrameLayout {
    public boolean a;
    public final pk3 b;

    public ok3(pk3 pk3Var, Context context) {
        super(context);
        this.b = pk3Var;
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
        pk3 pk3Var = this.b;
        int size = pk3Var.N.size();
        int i7 = pk3Var.r;
        int i8 = 0;
        if (i7 == 0 && pk3Var.h == 0 && ce7.s1(pk3Var.G).R.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof sl0) {
            i3 = ((sl0) view).f3;
        } else {
            i3 = 0;
        }
        boolean z2 = pk3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((nk3) pk3Var.N.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
            }
            if (pk3Var.S.L) {
                i4 += gl.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
                }
                int i10 = size2 - i3;
                if (kha.l1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = gl.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((nk3) pk3Var.N.get(i12)).a;
                    ArrayList arrayList = pk3Var.N;
                    if (i13 == 0) {
                        if (((nk3) arrayList.get(i12)).f && !z2) {
                            if (kha.l1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += gl.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((nk3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = pk3Var.d;
                if (arrayList2 != null) {
                    i14 = ck9.w(52.0f, (pk3Var.d.size() - 1) + (gl.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= gl.m;
                        if (!z2) {
                            if (!pk3Var.T) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof zj3) {
                                    i6 = ((zj3) getParent()).A3;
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
                            i4 -= gl.m;
                            if (!z2) {
                                if (!pk3Var.T) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof zj3) {
                                        i6 = ((zj3) getParent()).A3;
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
        if (pk3Var.T) {
            i8 += gl.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
