package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class vc9 implements View.OnLayoutChangeListener {
    public final yd9 a;
    public final ArrayList b;
    public final boolean c;
    public final wc9 d;
    public final p07 e;

    public vc9(p07 p07Var, yd9 yd9Var, ArrayList arrayList, boolean z, wc9 wc9Var) {
        this.e = p07Var;
        this.a = yd9Var;
        this.b = arrayList;
        this.c = z;
        this.d = wc9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        p07 p07Var = this.e;
        HashMap hashMap = (HashMap) p07Var.w;
        td9 td9Var = (td9) p07Var.e;
        td9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        td9Var.G0();
        int childCount = td9Var.getChildCount();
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
            View childAt = td9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof so5) {
                ((so5) childAt).b(true, false);
            }
            yd9 yd9Var = this.a;
            if (yd9Var != null && (yd9Var.b || p07Var.c)) {
                td9Var.getClass();
                long c = yd9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof so5) {
                        ((so5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    u5f u5fVar = (u5f) p07Var.r;
                    if (u5fVar != null) {
                        u5fVar.d(view2);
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
                td9Var.addView(view3);
                ((g96) p07Var.f).L(view3);
            }
            if (view3 instanceof so5) {
                ((so5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        u5f u5fVar2 = (u5f) p07Var.r;
        if (u5fVar2 != null) {
            u5fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = td9Var.getHeight() - i9;
                height = i13 - td9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = td9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) p07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) p07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        p07Var.h = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new k12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) p07Var.h).addListener(new ik8(this, arrayList2, (byte) 6));
        long j = 300;
        if (p07Var.d) {
            if (z) {
                ((ValueAnimator) p07Var.h).setDuration(150L);
                ((ValueAnimator) p07Var.h).setInterpolator(j63.g);
            } else {
                long measuredHeight = ((i18 / td9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) p07Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) p07Var.h).setInterpolator(j63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / td9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) p07Var.h).setDuration(min);
            ((ValueAnimator) p07Var.h).setInterpolator(j63.h);
        }
        ((ValueAnimator) p07Var.h).start();
    }
}
