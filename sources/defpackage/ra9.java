package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ra9 implements View.OnLayoutChangeListener {
    public final yb9 a;
    public final ArrayList b;
    public final boolean c;
    public final sa9 d;
    public final kz6 e;

    public ra9(kz6 kz6Var, yb9 yb9Var, ArrayList arrayList, boolean z, sa9 sa9Var) {
        this.e = kz6Var;
        this.a = yb9Var;
        this.b = arrayList;
        this.c = z;
        this.d = sa9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        kz6 kz6Var = this.e;
        HashMap hashMap = (HashMap) kz6Var.w;
        qb9 qb9Var = (qb9) kz6Var.e;
        qb9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        qb9Var.G0();
        int childCount = qb9Var.getChildCount();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.b;
            if (i11 >= childCount) {
                break;
            }
            View childAt = qb9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof pn5) {
                ((pn5) childAt).b(true, false);
            }
            yb9 yb9Var = this.a;
            if (yb9Var != null && (yb9Var.b || kz6Var.c)) {
                qb9Var.getClass();
                long c = yb9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof pn5) {
                        ((pn5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    w2f w2fVar = (w2f) kz6Var.r;
                    if (w2fVar != null) {
                        w2fVar.d(view2);
                    }
                    int top = childAt.getTop() - view2.getTop();
                    if (top != 0) {
                        i14 = top;
                    }
                    z = true;
                }
            }
            i11++;
        }
        hashMap.clear();
        int size = arrayList.size();
        int i15 = 0;
        int i16 = 0;
        int i17 = Integer.MAX_VALUE;
        while (i16 < size) {
            Object obj = arrayList.get(i16);
            i16++;
            View view3 = (View) obj;
            int bottom = view3.getBottom();
            int top2 = view3.getTop();
            if (bottom > i15) {
                i15 = bottom;
            }
            if (top2 < i17) {
                i17 = top2;
            }
            if (view3.getParent() == null) {
                qb9Var.addView(view3);
                ((a86) kz6Var.f).L(view3);
            }
            if (view3 instanceof pn5) {
                ((pn5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        w2f w2fVar2 = (w2f) kz6Var.r;
        if (w2fVar2 != null) {
            w2fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = qb9Var.getHeight() - i9;
                height = i13 - qb9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = qb9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) kz6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) kz6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kz6Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new x02(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) kz6Var.h).addListener(new gi8(this, arrayList2, (byte) 6));
        long j = 300;
        if (kz6Var.d) {
            if (z) {
                ((ValueAnimator) kz6Var.h).setDuration(150L);
                ((ValueAnimator) kz6Var.h).setInterpolator(q53.g);
            } else {
                long measuredHeight = ((i18 / qb9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) kz6Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) kz6Var.h).setInterpolator(q53.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / qb9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) kz6Var.h).setDuration(min);
            ((ValueAnimator) kz6Var.h).setInterpolator(q53.h);
        }
        ((ValueAnimator) kz6Var.h).start();
    }
}
