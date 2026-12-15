package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class hf9 implements View.OnLayoutChangeListener {
    public final lg9 a;
    public final ArrayList b;
    public final boolean c;
    public final if9 d;
    public final n27 e;

    public hf9(n27 n27Var, lg9 lg9Var, ArrayList arrayList, boolean z, if9 if9Var) {
        this.e = n27Var;
        this.a = lg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = if9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        n27 n27Var = this.e;
        HashMap hashMap = (HashMap) n27Var.k;
        gg9 gg9Var = (gg9) n27Var.e;
        gg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        gg9Var.H0();
        int childCount = gg9Var.getChildCount();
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
            View childAt = gg9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof br5) {
                ((br5) childAt).b(true, false);
            }
            lg9 lg9Var = this.a;
            if (lg9Var != null && (lg9Var.b || n27Var.c)) {
                gg9Var.getClass();
                long c = lg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof br5) {
                        ((br5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    w8f w8fVar = (w8f) n27Var.i;
                    if (w8fVar != null) {
                        w8fVar.d(view2);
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
                gg9Var.addView(view3);
                ((qb6) n27Var.f).L(view3);
            }
            if (view3 instanceof br5) {
                ((br5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        w8f w8fVar2 = (w8f) n27Var.i;
        if (w8fVar2 != null) {
            w8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = gg9Var.getHeight() - i9;
                height = i13 - gg9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = gg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) n27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) n27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        n27Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) n27Var.g).addListener(new c98(this, arrayList2, (byte) 8));
        long j = 300;
        if (n27Var.d) {
            if (z) {
                ((ValueAnimator) n27Var.g).setDuration(150L);
                ((ValueAnimator) n27Var.g).setInterpolator(f73.g);
            } else {
                long measuredHeight = ((i18 / gg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) n27Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) n27Var.g).setInterpolator(f73.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / gg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) n27Var.g).setDuration(min);
            ((ValueAnimator) n27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) n27Var.g).start();
    }
}
