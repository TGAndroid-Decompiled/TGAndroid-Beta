package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class dd9 implements View.OnLayoutChangeListener {
    public final ie9 a;
    public final ArrayList b;
    public final boolean c;
    public final ed9 d;
    public final v07 e;

    public dd9(v07 v07Var, ie9 ie9Var, ArrayList arrayList, boolean z, ed9 ed9Var) {
        this.e = v07Var;
        this.a = ie9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ed9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        v07 v07Var = this.e;
        HashMap hashMap = (HashMap) v07Var.w;
        ce9 ce9Var = (ce9) v07Var.e;
        ce9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ce9Var.G0();
        int childCount = ce9Var.getChildCount();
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
            View childAt = ce9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof yo5) {
                ((yo5) childAt).b(true, false);
            }
            ie9 ie9Var = this.a;
            if (ie9Var != null && (ie9Var.b || v07Var.c)) {
                ce9Var.getClass();
                long c = ie9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof yo5) {
                        ((yo5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    y5f y5fVar = (y5f) v07Var.r;
                    if (y5fVar != null) {
                        y5fVar.d(view2);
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
                ce9Var.addView(view3);
                ((l96) v07Var.f).L(view3);
            }
            if (view3 instanceof yo5) {
                ((yo5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        y5f y5fVar2 = (y5f) v07Var.r;
        if (y5fVar2 != null) {
            y5fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = ce9Var.getHeight() - i9;
                height = i13 - ce9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = ce9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) v07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) v07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        v07Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) v07Var.h).addListener(new li8(this, arrayList2, (byte) 7));
        long j = 300;
        if (v07Var.d) {
            if (z) {
                ((ValueAnimator) v07Var.h).setDuration(150L);
                ((ValueAnimator) v07Var.h).setInterpolator(n63.g);
            } else {
                long measuredHeight = ((i18 / ce9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) v07Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) v07Var.h).setInterpolator(n63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / ce9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) v07Var.h).setDuration(min);
            ((ValueAnimator) v07Var.h).setInterpolator(n63.h);
        }
        ((ValueAnimator) v07Var.h).start();
    }
}
