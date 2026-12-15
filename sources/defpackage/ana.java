package defpackage;

import android.graphics.Typeface;
import android.view.View;
public final class ana extends kb {
    public final bna x;

    public ana(bna bnaVar, bna bnaVar2) {
        super(bnaVar2);
        this.x = bnaVar;
    }

    @Override
    public final boolean b() {
        qna qnaVar = this.x.h0;
        if (!qnaVar.I && qnaVar.P1) {
            return !qnaVar.j1.o();
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        bna bnaVar = this.x;
        qna qnaVar = bnaVar.h0;
        int i = qna.P2;
        for (int i2 = 0; i2 < qnaVar.b.getChildCount(); i2++) {
            View childAt = qnaVar.b.getChildAt(i2);
            if (childAt != qnaVar.m1 && childAt != qnaVar.r1 && childAt != qnaVar.J1[1] && childAt != qnaVar.t1 && childAt != qnaVar.i1 && childAt != qnaVar.T1 && childAt != qnaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        qma qmaVar = qnaVar.w1;
        qnaVar.k2 = f;
        int i3 = bnaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            int i4 = bnaVar.d0;
            qnaVar.g2 = (int) ((i4 * f2) + (i3 * f3));
            float f4 = ((i3 - i4) * f3) + f;
            qmaVar.setTranslationY(f4);
            if (z) {
                qnaVar.x1.setTranslationY(f4);
            } else {
                qnaVar.x1.setTranslationY(f4 + qnaVar.w1.getPaddingTop());
            }
        } else {
            int i5 = bnaVar.e0;
            if (i5 != -1) {
                float f5 = 1.0f - f2;
                int i6 = bnaVar.f0;
                qnaVar.g2 = (int) ((i6 * f2) + (i5 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    qmaVar.setTranslationY(f - ((i5 - i6) * f2));
                } else {
                    qmaVar.setTranslationY(((i6 - i5) * f5) + f);
                }
            }
        }
        qnaVar.w1.setTopGlowOffset((int) (qnaVar.g2 + qnaVar.k2));
        qnaVar.h1.setTranslationY(qnaVar.g2 + qnaVar.k2);
        qnaVar.H1.setTranslationY(qnaVar.g2 + qnaVar.k2);
        qnaVar.i1.invalidate();
        qnaVar.D0 = qnaVar.k2;
        qnaVar.c.invalidate();
        qnaVar.O0();
        bnaVar.invalidate();
    }

    @Override
    public final void f() {
        qna qnaVar = this.x.h0;
        uma umaVar = qnaVar.j1;
        if (umaVar == null || !umaVar.o()) {
            Typeface typeface = bm.a;
        }
        qnaVar.i2 = false;
        int i = qnaVar.g2;
        qnaVar.h2 = i;
        qnaVar.w1.setTopGlowOffset(i);
        qnaVar.h1.setTranslationY(qnaVar.g2);
        qnaVar.H1.setTranslationY(qnaVar.g2);
        qnaVar.w1.setTranslationY(0.0f);
        qnaVar.x1.setTranslationY(0.0f);
        qnaVar.O0();
    }

    @Override
    public final void g(boolean z) {
        bna bnaVar = this.x;
        qna qnaVar = bnaVar.h0;
        int i = qnaVar.h2;
        int i2 = qnaVar.g2;
        if (i != i2) {
            bnaVar.c0 = i;
            bnaVar.d0 = i2;
            qnaVar.i2 = true;
            qnaVar.g2 = i;
            i2 = i;
        } else {
            bnaVar.c0 = -1;
            i = -1;
        }
        int i3 = bnaVar.a0;
        int i4 = bnaVar.b0;
        if (i3 != i4) {
            bnaVar.e0 = 0;
            bnaVar.f0 = 0;
            qnaVar.i2 = true;
            int i5 = i3 - i4;
            if (!z) {
                bnaVar.f0 = 0 - i5;
                i = bnaVar.d0;
            } else {
                bnaVar.f0 = i5;
            }
            qnaVar.g2 = i;
            i2 = i;
        } else {
            bnaVar.e0 = -1;
        }
        qnaVar.w1.setTopGlowOffset((int) (qnaVar.k2 + i2));
        qnaVar.h1.setTranslationY(qnaVar.k2 + qnaVar.g2);
        qnaVar.H1.setTranslationY(qnaVar.k2 + qnaVar.g2);
        bnaVar.invalidate();
    }
}
