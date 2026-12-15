package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ef9 implements View.OnLayoutChangeListener {
    public final ig9 a;
    public final ArrayList b;
    public final boolean c;
    public final ff9 d;
    public final k27 e;

    public ef9(k27 k27Var, ig9 ig9Var, ArrayList arrayList, boolean z, ff9 ff9Var) {
        this.e = k27Var;
        this.a = ig9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ff9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        k27 k27Var = this.e;
        HashMap hashMap = (HashMap) k27Var.k;
        dg9 dg9Var = (dg9) k27Var.e;
        dg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        dg9Var.H0();
        int childCount = dg9Var.getChildCount();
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
            View childAt = dg9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof yq5) {
                ((yq5) childAt).b(true, false);
            }
            ig9 ig9Var = this.a;
            if (ig9Var != null && (ig9Var.b || k27Var.c)) {
                dg9Var.getClass();
                long c = ig9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof yq5) {
                        ((yq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    s8f s8fVar = (s8f) k27Var.i;
                    if (s8fVar != null) {
                        s8fVar.d(view2);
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
                dg9Var.addView(view3);
                ((nb6) k27Var.f).L(view3);
            }
            if (view3 instanceof yq5) {
                ((yq5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        s8f s8fVar2 = (s8f) k27Var.i;
        if (s8fVar2 != null) {
            s8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = dg9Var.getHeight() - i9;
                height = i13 - dg9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = dg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) k27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) k27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        k27Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) k27Var.g).addListener(new z88(this, arrayList2, (byte) 8));
        long j = 300;
        if (k27Var.d) {
            if (z) {
                ((ValueAnimator) k27Var.g).setDuration(150L);
                ((ValueAnimator) k27Var.g).setInterpolator(f73.g);
            } else {
                long measuredHeight = ((i18 / dg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) k27Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) k27Var.g).setInterpolator(f73.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / dg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) k27Var.g).setDuration(min);
            ((ValueAnimator) k27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) k27Var.g).start();
    }
}
