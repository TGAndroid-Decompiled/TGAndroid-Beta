package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class bf9 implements View.OnLayoutChangeListener {
    public final fg9 a;
    public final ArrayList b;
    public final boolean c;
    public final cf9 d;
    public final h27 e;

    public bf9(h27 h27Var, fg9 fg9Var, ArrayList arrayList, boolean z, cf9 cf9Var) {
        this.e = h27Var;
        this.a = fg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = cf9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        h27 h27Var = this.e;
        HashMap hashMap = (HashMap) h27Var.k;
        ag9 ag9Var = (ag9) h27Var.e;
        ag9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ag9Var.H0();
        int childCount = ag9Var.getChildCount();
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
            View childAt = ag9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof wq5) {
                ((wq5) childAt).b(true, false);
            }
            fg9 fg9Var = this.a;
            if (fg9Var != null && (fg9Var.b || h27Var.c)) {
                ag9Var.getClass();
                long c = fg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof wq5) {
                        ((wq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    i8f i8fVar = (i8f) h27Var.i;
                    if (i8fVar != null) {
                        i8fVar.d(view2);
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
                ag9Var.addView(view3);
                ((lb6) h27Var.f).L(view3);
            }
            if (view3 instanceof wq5) {
                ((wq5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        i8f i8fVar2 = (i8f) h27Var.i;
        if (i8fVar2 != null) {
            i8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = ag9Var.getHeight() - i9;
                height = i13 - ag9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = ag9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) h27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) h27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        h27Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) h27Var.g).addListener(new w88(this, arrayList2, (byte) 8));
        long j = 300;
        if (h27Var.d) {
            if (z) {
                ((ValueAnimator) h27Var.g).setDuration(150L);
                ((ValueAnimator) h27Var.g).setInterpolator(f73.g);
            } else {
                long measuredHeight = ((i18 / ag9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) h27Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) h27Var.g).setInterpolator(f73.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / ag9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) h27Var.g).setDuration(min);
            ((ValueAnimator) h27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) h27Var.g).start();
    }
}
