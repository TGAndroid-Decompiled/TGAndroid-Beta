package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class bv8 extends FrameLayout {
    public View a;
    public ArrayList b;
    public av8 c;
    public String d;
    public boolean e;
    public qmc f;
    public boolean h;
    public float n;
    public boolean r;
    public ValueAnimator s;

    public final void a(int i, int i2, String str) {
        zu8 zu8Var = new zu8(this, getContext(), i, i2);
        zu8Var.setContentDescription(str);
        this.b.add(zu8Var);
        addView(zu8Var);
    }

    public final void b(boolean z, boolean z2) {
        if (this.r == z) {
            return;
        }
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.r = z;
        float f = 0.0f;
        if (z2) {
            float f2 = this.n;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new qf6(this, (byte) 23));
            boolean z3 = this.r;
            ValueAnimator valueAnimator2 = this.s;
            if (z3) {
                valueAnimator2.setDuration(450L);
                this.s.setInterpolator(new LinearInterpolator());
            } else {
                valueAnimator2.setDuration(350L);
                this.s.setInterpolator(f73.h);
            }
            this.s.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.n = f;
        e();
    }

    public final boolean c() {
        ArrayList arrayList = this.b;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            zu8 zu8Var = (zu8) arrayList.get(i);
            if (zu8Var.a == 4) {
                if (zu8Var.getVisibility() == 0) {
                    return true;
                }
            } else {
                i++;
            }
        }
        return false;
    }

    public final void d(int i, boolean z) {
        int i2;
        ArrayList arrayList = this.b;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            zu8 zu8Var = (zu8) arrayList.get(i3);
            if (zu8Var.a == i) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                zu8Var.setVisibility(i2);
            }
        }
    }

    public final void e() {
        View view = this.a;
        view.setAlpha(this.n);
        view.setTranslationY((1.0f - this.n) * bm.M(16.0f));
        for (int i = 1; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            float f = this.n;
            if (this.r) {
                f = f73.h.getInterpolation(bm.s(f, i - 1, getChildCount() - 1, 3.0f));
            }
            childAt.setAlpha(f);
            childAt.setTranslationY((1.0f - f) * bm.M(24.0f));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        float f;
        int i5;
        ArrayList arrayList = this.b;
        int i6 = i3 - i;
        int i7 = i4 - i2;
        this.a.layout(0, 0, i6, i7);
        av8 av8Var = this.c;
        av8Var.layout(i6 - av8Var.getMeasuredWidth(), (i7 - this.c.getMeasuredHeight()) / 2, i6, (this.c.getMeasuredHeight() + i7) / 2);
        int M2 = (i6 - bm.M(32.33f)) - this.c.getMeasuredWidth();
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (((zu8) arrayList.get(i9)).getVisibility() == 0) {
                i8++;
            }
        }
        if (i8 < 2) {
            M = 0;
        } else {
            M = (M2 - (bm.M(40.0f) * i8)) / (i8 - 1);
        }
        if (c()) {
            f = 20.0f;
        } else {
            f = 30.0f;
        }
        int min = Math.min(bm.M(f), M);
        int E = zs8.E(40.0f, i7, 2);
        int M3 = (bm.M(40.0f) + i7) / 2;
        int M4 = bm.M(12.33f);
        if (!c()) {
            i5 = ((M2 - (bm.M(40.0f) * i8)) - ((i8 - 1) * min)) / 2;
        } else {
            i5 = 0;
        }
        int i10 = M4 + i5;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((zu8) arrayList.get(i11)).getVisibility() == 0) {
                ((zu8) arrayList.get(i11)).layout(i10, E, bm.M(40.0f) + i10, M3);
                i10 = ms9.v(40.0f, min, i10);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
    }

    public void setOnClickListener(qmc qmcVar) {
        this.f = qmcVar;
    }

    public void setShareEnabled(boolean z) {
        if (this.h != z) {
            this.h = z;
            av8 av8Var = this.c;
            av8Var.s = z;
            av8Var.invalidate();
        }
    }
}
