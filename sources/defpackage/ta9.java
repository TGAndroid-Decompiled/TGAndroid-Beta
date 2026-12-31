package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class ta9 implements View.OnLayoutChangeListener {
    public final vb9 a;
    public final ArrayList b;
    public final boolean c;
    public final ua9 d;
    public final vz6 e;

    public ta9(vz6 vz6Var, vb9 vb9Var, ArrayList arrayList, boolean z, ua9 ua9Var) {
        this.e = vz6Var;
        this.a = vb9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ua9Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        vz6 vz6Var = this.e;
        HashMap hashMap = (HashMap) vz6Var.k;
        rb9 rb9Var = (rb9) vz6Var.e;
        rb9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        rb9Var.I0();
        int childCount = rb9Var.getChildCount();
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
            View childAt = rb9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof yn5) {
                ((yn5) childAt).b(true, false);
            }
            vb9 vb9Var = this.a;
            if (vb9Var != null && (vb9Var.b || vz6Var.c)) {
                rb9Var.getClass();
                long c = vb9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof yn5) {
                        ((yn5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    s7i s7iVar = (s7i) vz6Var.i;
                    if (s7iVar != null) {
                        s7iVar.d(view2);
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
                rb9Var.addView(view3);
                ((l86) vz6Var.f).L(view3);
            }
            if (view3 instanceof yn5) {
                ((yn5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        s7i s7iVar2 = (s7i) vz6Var.i;
        if (s7iVar2 != null) {
            s7iVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = rb9Var.getHeight() - i9;
                height = i13 - rb9Var.getHeight();
            }
            i10 = height + i15;
        }
        int paddingBottom = rb9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) vz6Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) vz6Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        vz6Var.g = ofFloat;
        int i18 = i10;
        ofFloat.addUpdateListener(new j02(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) vz6Var.g).addListener(new j68(this, arrayList2, (byte) 9));
        long j = 300;
        if (vz6Var.d) {
            if (z) {
                ((ValueAnimator) vz6Var.g).setDuration(150L);
                ((ValueAnimator) vz6Var.g).setInterpolator(t43.g);
            } else {
                long measuredHeight = ((i18 / rb9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) vz6Var.g).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) vz6Var.g).setInterpolator(t43.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / rb9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) vz6Var.g).setDuration(min);
            ((ValueAnimator) vz6Var.g).setInterpolator(t43.h);
        }
        ((ValueAnimator) vz6Var.g).start();
    }
}
