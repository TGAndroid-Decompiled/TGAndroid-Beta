package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ie9 implements View.OnLayoutChangeListener {
    public final mf9 a;
    public final ArrayList b;
    public final boolean c;
    public final je9 d;
    public final z17 e;

    public ie9(z17 z17Var, mf9 mf9Var, ArrayList arrayList, boolean z, je9 je9Var) {
        this.e = z17Var;
        this.a = mf9Var;
        this.b = arrayList;
        this.c = z;
        this.d = je9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        z17 z17Var = this.e;
        HashMap hashMap = (HashMap) z17Var.w;
        hf9 hf9Var = (hf9) z17Var.e;
        hf9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        hf9Var.G0();
        int childCount = hf9Var.getChildCount();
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
            View childAt = hf9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof cq5) {
                ((cq5) childAt).b(true, false);
            }
            mf9 mf9Var = this.a;
            if (mf9Var != null && (mf9Var.b || z17Var.c)) {
                hf9Var.getClass();
                long c = mf9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof cq5) {
                        ((cq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    t6f t6fVar = (t6f) z17Var.r;
                    if (t6fVar != null) {
                        t6fVar.d(view2);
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
                hf9Var.addView(view3);
                ((ra6) z17Var.f).L(view3);
            }
            if (view3 instanceof cq5) {
                ((cq5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        t6f t6fVar2 = (t6f) z17Var.r;
        if (t6fVar2 != null) {
            t6fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = hf9Var.getHeight() - i9;
                height = i13 - hf9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = hf9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) z17Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) z17Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        z17Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new t12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) z17Var.h).addListener(new qj8(this, arrayList2, (byte) 7));
        long j = 300;
        if (z17Var.d) {
            if (z) {
                ((ValueAnimator) z17Var.h).setDuration(150L);
                ((ValueAnimator) z17Var.h).setInterpolator(t63.g);
            } else {
                long measuredHeight = ((i18 / hf9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) z17Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) z17Var.h).setInterpolator(t63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / hf9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) z17Var.h).setDuration(min);
            ((ValueAnimator) z17Var.h).setInterpolator(t63.h);
        }
        ((ValueAnimator) z17Var.h).start();
    }
}
