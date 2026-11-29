package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
public final class u89 implements View.OnLayoutChangeListener {
    public final aa9 a;
    public final ArrayList b;
    public final boolean c;
    public final v89 d;
    public final ey6 e;

    public u89(ey6 ey6Var, aa9 aa9Var, ArrayList arrayList, boolean z, v89 v89Var) {
        this.e = ey6Var;
        this.a = aa9Var;
        this.b = arrayList;
        this.c = z;
        this.d = v89Var;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final ArrayList arrayList;
        int i9;
        int height;
        int i10;
        long min;
        View view2;
        ey6 ey6Var = this.e;
        HashMap hashMap = (HashMap) ey6Var.w;
        u99 u99Var = (u99) ey6Var.e;
        u99Var.removeOnLayoutChangeListener(this);
        final ArrayList arrayList2 = new ArrayList();
        u99Var.E0();
        int childCount = u99Var.getChildCount();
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
            View childAt = u99Var.getChildAt(i11);
            arrayList2.add(childAt);
            if (childAt.getTop() < i12) {
                i12 = childAt.getTop();
            }
            if (childAt.getBottom() > i13) {
                i13 = childAt.getBottom();
            }
            if (childAt instanceof jm5) {
                ((jm5) childAt).b(true, false);
            }
            aa9 aa9Var = this.a;
            if (aa9Var != null && (aa9Var.b || ey6Var.c)) {
                u99Var.getClass();
                long c = aa9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != null) {
                    if (view2 instanceof jm5) {
                        ((jm5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    m0f m0fVar = (m0f) ey6Var.r;
                    if (m0fVar != null) {
                        m0fVar.d(view2);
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
                u99Var.addView(view3);
                ((v66) ey6Var.f).L(view3);
            }
            if (view3 instanceof jm5) {
                ((jm5) view3).b(true, true);
            }
        }
        if (i17 == Integer.MAX_VALUE) {
            i9 = 0;
        } else {
            i9 = i17;
        }
        m0f m0fVar2 = (m0f) ey6Var.r;
        if (m0fVar2 != null) {
            m0fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i10 = Math.abs(i14);
        } else {
            if (this.c) {
                height = -i12;
            } else {
                i15 = u99Var.getHeight() - i9;
                height = i13 - u99Var.getHeight();
            }
            i10 = height + i15;
        }
        final int paddingBottom = u99Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) ey6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) ey6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ey6Var.h = ofFloat;
        final boolean z2 = this.c;
        final int i18 = i10;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                boolean z3;
                int i19;
                ey6 ey6Var2 = u89.this.e;
                u99 u99Var2 = (u99) ey6Var2.e;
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
                    if (view4.getY() + view4.getMeasuredHeight() >= 0.0f && y <= u99Var2.getMeasuredHeight()) {
                        if (z3) {
                            view4.setTranslationY((-i19) * floatValue);
                        } else {
                            view4.setTranslationY(i19 * floatValue);
                        }
                    }
                    i20++;
                }
                int paddingBottom2 = paddingBottom - u99Var2.getPaddingBottom();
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
                u99Var2.invalidate();
                w89 w89Var = (w89) ey6Var2.n;
                if (w89Var != null) {
                    w89Var.f();
                }
            }
        });
        ((ValueAnimator) ey6Var.h).addListener(new gg8(this, arrayList2, (byte) 6));
        long j = 300;
        if (ey6Var.d) {
            if (z) {
                ((ValueAnimator) ey6Var.h).setDuration(150L);
                ((ValueAnimator) ey6Var.h).setInterpolator(r53.g);
            } else {
                long measuredHeight = ((i18 / u99Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight >= 300) {
                    j = measuredHeight;
                }
                ((ValueAnimator) ey6Var.h).setDuration(Math.min(j, 1300L));
                ((ValueAnimator) ey6Var.h).setInterpolator(r53.h);
            }
        } else {
            if (z) {
                min = 600;
            } else {
                long measuredHeight2 = ((i18 / u99Var.getMeasuredHeight()) + 1.0f) * 200.0f;
                if (measuredHeight2 >= 300) {
                    j = measuredHeight2;
                }
                min = Math.min(j, 1300L);
            }
            ((ValueAnimator) ey6Var.h).setDuration(min);
            ((ValueAnimator) ey6Var.h).setInterpolator(r53.h);
        }
        ((ValueAnimator) ey6Var.h).start();
    }
}
