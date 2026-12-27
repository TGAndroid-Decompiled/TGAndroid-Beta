package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class qn9 implements View.OnLayoutChangeListener {
    public final to9 a;
    public final ArrayList b;
    public final boolean c;
    public final rn9 d;
    public final j97 e;

    public qn9(j97 j97Var, to9 to9Var, ArrayList arrayList, boolean z, rn9 rn9Var) {
        this.e = j97Var;
        this.a = to9Var;
        this.b = arrayList;
        this.c = z;
        this.d = rn9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        j97 j97Var = this.e;
        HashMap hashMap = (HashMap) j97Var.k;
        oo9 oo9Var = (oo9) j97Var.e;
        oo9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        oo9Var.I0();
        int childCount = oo9Var.getChildCount();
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
            View childAt = oo9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof rw5) {
                ((rw5) childAt).b(true, false);
            }
            to9 to9Var = this.a;
            if (to9Var != null && (to9Var.b || j97Var.c)) {
                oo9Var.getClass();
                long c = to9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof rw5) {
                        ((rw5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    i5h i5hVar = (i5h) j97Var.i;
                    if (i5hVar != null) {
                        i5hVar.d(view2);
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
                oo9Var.addView(view3);
                ((xh6) j97Var.f).L(view3);
            }
            if (view3 instanceof rw5) {
                ((rw5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        i5h i5hVar2 = (i5h) j97Var.i;
        if (i5hVar2 != null) {
            i5hVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = oo9Var.getHeight() - i9;
                height = i13 - oo9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = oo9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) j97Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) j97Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        j97Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new h32(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) j97Var.g).addListener(new ah8(this, arrayList2, (byte) 8));
        long j = 300;
        if (j97Var.d) {
            if (z) {
                ((ValueAnimator) j97Var.g).setDuration(150L);
                ((ValueAnimator) j97Var.g).setInterpolator(d93.g);
            } else {
                long measuredHeight = ((i18 / oo9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) j97Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) j97Var.g).setInterpolator(d93.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / oo9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) j97Var.g).setDuration(min);
            ((ValueAnimator) j97Var.g).setInterpolator(d93.h);
        }
        ((ValueAnimator) j97Var.g).start();
    }
}
