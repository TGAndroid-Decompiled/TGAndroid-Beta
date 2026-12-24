package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ch9 implements View.OnLayoutChangeListener {
    public final gi9 a;
    public final ArrayList b;
    public final boolean c;
    public final dh9 d;
    public final q37 e;

    public ch9(q37 q37Var, gi9 gi9Var, ArrayList arrayList, boolean z, dh9 dh9Var) {
        this.e = q37Var;
        this.a = gi9Var;
        this.b = arrayList;
        this.c = z;
        this.d = dh9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        q37 q37Var = this.e;
        HashMap hashMap = (HashMap) q37Var.k;
        bi9 bi9Var = (bi9) q37Var.e;
        bi9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        bi9Var.I0();
        int childCount = bi9Var.getChildCount();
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
            View childAt = bi9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof mr5) {
                ((mr5) childAt).b(true, false);
            }
            gi9 gi9Var = this.a;
            if (gi9Var != null && (gi9Var.b || q37Var.c)) {
                bi9Var.getClass();
                long c = gi9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof mr5) {
                        ((mr5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    ybf ybfVar = (ybf) q37Var.i;
                    if (ybfVar != null) {
                        ybfVar.d(view2);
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
                bi9Var.addView(view3);
                ((cc6) q37Var.f).L(view3);
            }
            if (view3 instanceof mr5) {
                ((mr5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        ybf ybfVar2 = (ybf) q37Var.i;
        if (ybfVar2 != null) {
            ybfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = bi9Var.getHeight() - i9;
                height = i13 - bi9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = bi9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) q37Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) q37Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        q37Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new i12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) q37Var.g).addListener(new sa8(this, arrayList2, (byte) 8));
        long j = 300;
        if (q37Var.d) {
            if (z) {
                ((ValueAnimator) q37Var.g).setDuration(150L);
                ((ValueAnimator) q37Var.g).setInterpolator(a73.g);
            } else {
                long measuredHeight = ((i18 / bi9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) q37Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) q37Var.g).setInterpolator(a73.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / bi9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) q37Var.g).setDuration(min);
            ((ValueAnimator) q37Var.g).setInterpolator(a73.h);
        }
        ((ValueAnimator) q37Var.g).start();
    }
}
