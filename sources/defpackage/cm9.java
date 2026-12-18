package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class cm9 implements View.OnLayoutChangeListener {
    public final gn9 a;
    public final ArrayList b;
    public final boolean c;
    public final dm9 d;
    public final f87 e;

    public cm9(f87 f87Var, gn9 gn9Var, ArrayList arrayList, boolean z, dm9 dm9Var) {
        this.e = f87Var;
        this.a = gn9Var;
        this.b = arrayList;
        this.c = z;
        this.d = dm9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        f87 f87Var = this.e;
        HashMap hashMap = (HashMap) f87Var.k;
        bn9 bn9Var = (bn9) f87Var.e;
        bn9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        bn9Var.I0();
        int childCount = bn9Var.getChildCount();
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
            View childAt = bn9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof tv5) {
                ((tv5) childAt).b(true, false);
            }
            gn9 gn9Var = this.a;
            if (gn9Var != null && (gn9Var.b || f87Var.c)) {
                bn9Var.getClass();
                long c = gn9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof tv5) {
                        ((tv5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    ojf ojfVar = (ojf) f87Var.i;
                    if (ojfVar != null) {
                        ojfVar.d(view2);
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
                bn9Var.addView(view3);
                ((ug6) f87Var.f).L(view3);
            }
            if (view3 instanceof tv5) {
                ((tv5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        ojf ojfVar2 = (ojf) f87Var.i;
        if (ojfVar2 != null) {
            ojfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = bn9Var.getHeight() - i9;
                height = i13 - bn9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = bn9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) f87Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) f87Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        f87Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new r22(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) f87Var.g).addListener(new sf8(this, arrayList2, (byte) 8));
        long j = 300;
        if (f87Var.d) {
            if (z) {
                ((ValueAnimator) f87Var.g).setDuration(150L);
                ((ValueAnimator) f87Var.g).setInterpolator(i83.g);
            } else {
                long measuredHeight = ((i18 / bn9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) f87Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) f87Var.g).setInterpolator(i83.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / bn9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) f87Var.g).setDuration(min);
            ((ValueAnimator) f87Var.g).setInterpolator(i83.h);
        }
        ((ValueAnimator) f87Var.g).start();
    }
}
