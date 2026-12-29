package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class eg9 implements View.OnLayoutChangeListener {
    public final gh9 a;
    public final ArrayList b;
    public final boolean c;
    public final fg9 d;
    public final t37 e;

    public eg9(t37 t37Var, gh9 gh9Var, ArrayList arrayList, boolean z, fg9 fg9Var) {
        this.e = t37Var;
        this.a = gh9Var;
        this.b = arrayList;
        this.c = z;
        this.d = fg9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        t37 t37Var = this.e;
        HashMap hashMap = (HashMap) t37Var.k;
        ch9 ch9Var = (ch9) t37Var.e;
        ch9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ch9Var.I0();
        int childCount = ch9Var.getChildCount();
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
            View childAt = ch9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof er5) {
                ((er5) childAt).b(true, false);
            }
            gh9 gh9Var = this.a;
            if (gh9Var != null && (gh9Var.b || t37Var.c)) {
                ch9Var.getClass();
                long c = gh9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof er5) {
                        ((er5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    rzh rzhVar = (rzh) t37Var.i;
                    if (rzhVar != null) {
                        rzhVar.d(view2);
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
                ch9Var.addView(view3);
                ((xb6) t37Var.f).L(view3);
            }
            if (view3 instanceof er5) {
                ((er5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        rzh rzhVar2 = (rzh) t37Var.i;
        if (rzhVar2 != null) {
            rzhVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = ch9Var.getHeight() - i9;
                height = i13 - ch9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = ch9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) t37Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) t37Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        t37Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new n12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) t37Var.g).addListener(new wa8(this, arrayList2, (byte) 9));
        long j = 300;
        if (t37Var.d) {
            if (z) {
                ((ValueAnimator) t37Var.g).setDuration(150L);
                ((ValueAnimator) t37Var.g).setInterpolator(i63.g);
            } else {
                long measuredHeight = ((i18 / ch9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) t37Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) t37Var.g).setInterpolator(i63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / ch9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) t37Var.g).setDuration(min);
            ((ValueAnimator) t37Var.g).setInterpolator(i63.h);
        }
        ((ValueAnimator) t37Var.g).start();
    }
}
