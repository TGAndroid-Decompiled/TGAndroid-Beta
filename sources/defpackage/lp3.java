package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class lp3 extends FrameLayout {
    public boolean a;
    public final mp3 b;

    public lp3(mp3 mp3Var, Context context) {
        super(context);
        this.b = mp3Var;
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
        mp3 mp3Var = this.b;
        int size = mp3Var.Q.size();
        int i7 = mp3Var.r;
        int i8 = 0;
        if (i7 == 0 && mp3Var.h == 0 && ep7.s1(mp3Var.J).W.f(2305843009213693953L) != null) {
            z = true;
        } else {
            z = false;
        }
        View view = (View) getParent();
        if (view instanceof sn0) {
            i3 = ((sn0) view).j3;
        } else {
            i3 = 0;
        }
        boolean z2 = mp3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i9 = paddingTop - i3;
        if (i7 == 1 && size == 1 && ((kp3) mp3Var.Q.get(0)).a == 19) {
            i4 = View.MeasureSpec.getSize(i2);
            if (i4 == 0) {
                i4 = view.getMeasuredHeight();
            }
            if (i4 == 0) {
                i4 = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
            }
            if (mp3Var.V.O) {
                i4 += cm.M(81.0f);
            }
        } else {
            if (size != 0 && (i9 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
                }
                int i10 = size2 - i3;
                if (hwa.l1) {
                    f = 76.0f;
                } else {
                    f = 70.0f;
                }
                int M = cm.M(f);
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    int i13 = ((kp3) mp3Var.Q.get(i12)).a;
                    ArrayList arrayList = mp3Var.Q;
                    if (i13 == 0) {
                        if (((kp3) arrayList.get(i12)).f && !z2) {
                            if (hwa.l1) {
                                f2 = 86.0f;
                            } else {
                                f2 = 91.0f;
                            }
                            i11 += cm.M(f2);
                        }
                        i11 += M;
                    } else {
                        if (((kp3) arrayList.get(i12)).a != 1) {
                        }
                        i11 += M;
                    }
                }
                int i14 = (size - 1) + i11;
                ArrayList arrayList2 = mp3Var.d;
                if (arrayList2 != null) {
                    i14 = le9.w(52.0f, (mp3Var.d.size() - 1) + (cm.M(58.0f) * arrayList2.size()), i14);
                }
                if (z) {
                    i5 = M + 1;
                } else {
                    i5 = 0;
                }
                if (i14 < i10) {
                    i4 = ((i10 - i14) + i5) - paddingBottom;
                    if (i9 != 0) {
                        i4 -= cm.m;
                        if (!z2) {
                            if (!mp3Var.W) {
                                i4 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof xo3) {
                                    i6 = ((xo3) getParent()).E3;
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
                            i4 -= cm.m;
                            if (!z2) {
                                if (!mp3Var.W) {
                                    i4 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof xo3) {
                                        i6 = ((xo3) getParent()).E3;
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
        if (mp3Var.W) {
            i8 += cm.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
    }
}
