package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class t99 implements View.OnLayoutChangeListener {
    public final xa9 a;
    public final ArrayList b;
    public final boolean c;
    public final u99 d;
    public final my6 e;

    public t99(my6 my6Var, xa9 xa9Var, ArrayList arrayList, boolean z, u99 u99Var) {
        this.e = my6Var;
        this.a = xa9Var;
        this.b = arrayList;
        this.c = z;
        this.d = u99Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        my6 my6Var = this.e;
        HashMap hashMap = (HashMap) my6Var.w;
        ra9 ra9Var = (ra9) my6Var.e;
        ra9Var.removeOnLayoutChangeListener(this);
        final ArrayList arrayList2 = new ArrayList();
        ra9Var.F0();
        int childCount = ra9Var.getChildCount();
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
            View childAt = ra9Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof sm5) {
                ((sm5) childAt).b(true, false);
            }
            xa9 xa9Var = this.a;
            if (xa9Var != null && (xa9Var.b || my6Var.c)) {
                ra9Var.getClass();
                long c = xa9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof sm5) {
                        ((sm5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    v1f v1fVar = (v1f) my6Var.r;
                    if (v1fVar != null) {
                        v1fVar.d(view2);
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
                ra9Var.addView(view3);
                ((e76) my6Var.f).L(view3);
            }
            if (view3 instanceof sm5) {
                ((sm5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        v1f v1fVar2 = (v1f) my6Var.r;
        if (v1fVar2 != null) {
            v1fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = ra9Var.getHeight() - i9;
                height = i13 - ra9Var.getHeight();
            }
            i10 = height + i15;
        }
        final int paddingBottom = ra9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) my6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) my6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        my6Var.h = ofFloat;
        final boolean z2 = this.c;
        final int i18 = i10;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                boolean z3;
                int i19;
                my6 my6Var2 = t99.this.e;
                ra9 ra9Var2 = (ra9) my6Var2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ArrayList arrayList3 = arrayList;
                int size2 = arrayList3.size();
                int i20 = 0;
                while (true) {
                    z3 = z2;
                    i19 = i18;
                    if (i20 >= size2) {
                        break;
                    }
                    View view4 = (View) arrayList3.get(i20);
                    float y = view4.getY();
                    if (view4.getY() + view4.getMeasuredHeight() >= 0.0f && y <= ra9Var2.getMeasuredHeight()) {
                        if (z3) {
                            view4.setTranslationY((-i19) * floatValue);
                        } else {
                            view4.setTranslationY(i19 * floatValue);
                        }
                    }
                    i20++;
                }
                int paddingBottom2 = paddingBottom - ra9Var2.getPaddingBottom();
                ArrayList arrayList4 = arrayList2;
                int size3 = arrayList4.size();
                for (int i21 = 0; i21 < size3; i21++) {
                    View view5 = (View) arrayList4.get(i21);
                    if (z3) {
                        view5.setTranslationY(((1.0f - floatValue) * i19) + paddingBottom2);
                    } else {
                        view5.setTranslationY((1.0f - floatValue) * (-i19));
                    }
                }
                ra9Var2.invalidate();
                v99 v99Var = (v99) my6Var2.n;
                if (v99Var != null) {
                    v99Var.e();
                }
            }
        });
        ((ValueAnimator) my6Var.h).addListener(new fh8(this, arrayList2, (byte) 6));
        long j = 300;
        if (my6Var.d) {
            if (z) {
                ((ValueAnimator) my6Var.h).setDuration(150L);
                ((ValueAnimator) my6Var.h).setInterpolator(v43.g);
            } else {
                long measuredHeight = ((i18 / ra9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) my6Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) my6Var.h).setInterpolator(v43.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / ra9Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) my6Var.h).setDuration(min);
            ((ValueAnimator) my6Var.h).setInterpolator(v43.h);
        }
        ((ValueAnimator) my6Var.h).start();
    }
}
