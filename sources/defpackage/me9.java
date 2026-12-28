package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class me9 implements View.OnLayoutChangeListener {
    public final of9 a;
    public final ArrayList b;
    public final boolean c;
    public final ne9 d;
    public final m27 e;

    public me9(m27 m27Var, of9 of9Var, ArrayList arrayList, boolean z, ne9 ne9Var) {
        this.e = m27Var;
        this.a = of9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ne9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        m27 m27Var = this.e;
        HashMap hashMap = (HashMap) m27Var.k;
        kf9 kf9Var = (kf9) m27Var.e;
        kf9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        kf9Var.I0();
        int childCount = kf9Var.getChildCount();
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
            View childAt = kf9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof cr5) {
                ((cr5) childAt).b(true, false);
            }
            of9 of9Var = this.a;
            if (of9Var != null && (of9Var.b || m27Var.c)) {
                kf9Var.getClass();
                long c = of9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof cr5) {
                        ((cr5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    awh awhVar = (awh) m27Var.i;
                    if (awhVar != null) {
                        awhVar.d(view2);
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
                kf9Var.addView(view3);
                ((tb6) m27Var.f).L(view3);
            }
            if (view3 instanceof cr5) {
                ((cr5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        awh awhVar2 = (awh) m27Var.i;
        if (awhVar2 != null) {
            awhVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = kf9Var.getHeight() - i9;
                height = i13 - kf9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = kf9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) m27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) m27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        m27Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new m12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) m27Var.g).addListener(new e98(this, arrayList2, (byte) 9));
        long j = 300;
        if (m27Var.d) {
            if (z) {
                ((ValueAnimator) m27Var.g).setDuration(150L);
                ((ValueAnimator) m27Var.g).setInterpolator(h63.g);
            } else {
                long measuredHeight = ((i18 / kf9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) m27Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) m27Var.g).setInterpolator(h63.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / kf9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) m27Var.g).setDuration(min);
            ((ValueAnimator) m27Var.g).setInterpolator(h63.h);
        }
        ((ValueAnimator) m27Var.g).start();
    }
}
