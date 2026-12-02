package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class nb9 implements View.OnLayoutChangeListener {
    public final sc9 a;
    public final ArrayList b;
    public final boolean c;
    public final ob9 d;
    public final e07 e;

    public nb9(e07 e07Var, sc9 sc9Var, ArrayList arrayList, boolean z, ob9 ob9Var) {
        this.e = e07Var;
        this.a = sc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ob9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        e07 e07Var = this.e;
        HashMap hashMap = (HashMap) e07Var.w;
        mc9 mc9Var = (mc9) e07Var.e;
        mc9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        mc9Var.G0();
        int childCount = mc9Var.getChildCount();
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
            View childAt = mc9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof ko5) {
                ((ko5) childAt).b(true, false);
            }
            sc9 sc9Var = this.a;
            if (sc9Var != null && (sc9Var.b || e07Var.c)) {
                mc9Var.getClass();
                long c = sc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof ko5) {
                        ((ko5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    y3f y3fVar = (y3f) e07Var.r;
                    if (y3fVar != null) {
                        y3fVar.d(view2);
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
                mc9Var.addView(view3);
                ((v86) e07Var.f).L(view3);
            }
            if (view3 instanceof ko5) {
                ((ko5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        y3f y3fVar2 = (y3f) e07Var.r;
        if (y3fVar2 != null) {
            y3fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = mc9Var.getHeight() - i9;
                height = i13 - mc9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = mc9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) e07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) e07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        e07Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new k12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) e07Var.h).addListener(new aj8(this, arrayList2, (byte) 6));
        long j = 300;
        if (e07Var.d) {
            if (z) {
                ((ValueAnimator) e07Var.h).setDuration(150L);
                ((ValueAnimator) e07Var.h).setInterpolator(j63.g);
            } else {
                long measuredHeight = ((i18 / mc9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) e07Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) e07Var.h).setInterpolator(j63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / mc9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) e07Var.h).setDuration(min);
            ((ValueAnimator) e07Var.h).setInterpolator(j63.h);
        }
        ((ValueAnimator) e07Var.h).start();
    }
}
