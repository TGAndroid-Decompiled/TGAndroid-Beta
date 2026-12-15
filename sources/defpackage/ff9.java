package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ff9 implements View.OnLayoutChangeListener {
    public final jg9 a;
    public final ArrayList b;
    public final boolean c;
    public final gf9 d;
    public final l27 e;

    public ff9(l27 l27Var, jg9 jg9Var, ArrayList arrayList, boolean z, gf9 gf9Var) {
        this.e = l27Var;
        this.a = jg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = gf9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        l27 l27Var = this.e;
        HashMap hashMap = (HashMap) l27Var.k;
        eg9 eg9Var = (eg9) l27Var.e;
        eg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        eg9Var.H0();
        int childCount = eg9Var.getChildCount();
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
            View childAt = eg9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof zq5) {
                ((zq5) childAt).b(true, false);
            }
            jg9 jg9Var = this.a;
            if (jg9Var != null && (jg9Var.b || l27Var.c)) {
                eg9Var.getClass();
                long c = jg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof zq5) {
                        ((zq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    u8f u8fVar = (u8f) l27Var.i;
                    if (u8fVar != null) {
                        u8fVar.d(view2);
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
                eg9Var.addView(view3);
                ((ob6) l27Var.f).L(view3);
            }
            if (view3 instanceof zq5) {
                ((zq5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        u8f u8fVar2 = (u8f) l27Var.i;
        if (u8fVar2 != null) {
            u8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = eg9Var.getHeight() - i9;
                height = i13 - eg9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = eg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) l27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) l27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        l27Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) l27Var.g).addListener(new a98(this, arrayList2, (byte) 8));
        long j = 300;
        if (l27Var.d) {
            if (z) {
                ((ValueAnimator) l27Var.g).setDuration(150L);
                ((ValueAnimator) l27Var.g).setInterpolator(f73.g);
            } else {
                long measuredHeight = ((i18 / eg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) l27Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) l27Var.g).setInterpolator(f73.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / eg9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) l27Var.g).setDuration(min);
            ((ValueAnimator) l27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) l27Var.g).start();
    }
}
