package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class mb9 implements View.OnLayoutChangeListener {
    public final rc9 a;
    public final ArrayList b;
    public final boolean c;
    public final nb9 d;
    public final d07 e;

    public mb9(d07 d07Var, rc9 rc9Var, ArrayList arrayList, boolean z, nb9 nb9Var) {
        this.e = d07Var;
        this.a = rc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = nb9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        d07 d07Var = this.e;
        HashMap hashMap = (HashMap) d07Var.w;
        lc9 lc9Var = (lc9) d07Var.e;
        lc9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        lc9Var.G0();
        int childCount = lc9Var.getChildCount();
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
            View childAt = lc9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof jo5) {
                ((jo5) childAt).b(true, false);
            }
            rc9 rc9Var = this.a;
            if (rc9Var != null && (rc9Var.b || d07Var.c)) {
                lc9Var.getClass();
                long c = rc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof jo5) {
                        ((jo5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    x3f x3fVar = (x3f) d07Var.r;
                    if (x3fVar != null) {
                        x3fVar.d(view2);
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
                lc9Var.addView(view3);
                ((u86) d07Var.f).L(view3);
            }
            if (view3 instanceof jo5) {
                ((jo5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        x3f x3fVar2 = (x3f) d07Var.r;
        if (x3fVar2 != null) {
            x3fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = lc9Var.getHeight() - i9;
                height = i13 - lc9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = lc9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) d07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) d07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        d07Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new k12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) d07Var.h).addListener(new zi8(this, arrayList2, (byte) 6));
        long j = 300;
        if (d07Var.d) {
            if (z) {
                ((ValueAnimator) d07Var.h).setDuration(150L);
                ((ValueAnimator) d07Var.h).setInterpolator(j63.g);
            } else {
                long measuredHeight = ((i18 / lc9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) d07Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) d07Var.h).setInterpolator(j63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / lc9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) d07Var.h).setDuration(min);
            ((ValueAnimator) d07Var.h).setInterpolator(j63.h);
        }
        ((ValueAnimator) d07Var.h).start();
    }
}
