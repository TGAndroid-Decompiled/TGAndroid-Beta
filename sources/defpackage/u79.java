package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class u79 extends View implements a99 {
    public final float[] H;
    public boolean I;
    public float J;
    public float K;
    public float[] L;
    public long M;
    public float N;
    public int O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public final ProfileActivity T;
    public final int a;
    public final Rect b;
    public final Rect c;
    public final RectF d;
    public final GradientDrawable e;
    public final GradientDrawable f;
    public final ValueAnimator h;
    public final float[] n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final GradientDrawable[] x;
    public final boolean[] y;

    public u79(org.telegram.ui.ProfileActivity r7, android.content.Context r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u79.<init>(org.telegram.ui.ProfileActivity, android.content.Context):void");
    }

    @Override
    public final void a() {
        Arrays.fill(this.y, false);
        postInvalidateOnAnimation();
    }

    @Override
    public final void b(boolean z) {
        this.y[!z ? 1 : 0] = true;
        postInvalidateOnAnimation();
    }

    @Override
    public final void c() {
        RectF rectF = ProfileActivity.v7;
        this.T.w4(false);
    }

    @Override
    public final void d() {
        invalidate();
    }

    public final void e(boolean z, float f) {
        int i = (int) (255.0f * f);
        this.e.setAlpha(i);
        this.f.setAlpha(i);
        this.r.setAlpha((int) (66.0f * f));
        this.s.setAlpha((int) (85.0f * f));
        this.w.setAlpha(i);
        this.K = f;
        if (!z) {
            this.J = f;
        }
        invalidate();
    }

    public final void f(boolean z, float f) {
        if (z != this.I) {
            this.I = z;
            ValueAnimator valueAnimator = this.h;
            valueAnimator.cancel();
            float f2 = this.J;
            float[] fArr = this.n;
            float V1 = cm.V1(f2, fArr);
            float f3 = 1.0f;
            if (z) {
                valueAnimator.setDuration(((1.0f - V1) * 250.0f) / f);
            } else {
                valueAnimator.setDuration((250.0f * V1) / f);
            }
            fArr[0] = V1;
            if (!z) {
                f3 = 0.0f;
            }
            fArr[1] = f3;
            valueAnimator.start();
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u79.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.a;
        Rect rect = this.b;
        rect.set(0, 0, i, (int) (currentActionBarHeight * 0.5f));
        Rect rect2 = this.c;
        rect2.set(0, (int) (i2 - (cm.M(72.0f) * 0.5f)), i, i2);
        this.e.setBounds(0, rect.bottom, i, cm.M(16.0f) + currentActionBarHeight);
        RectF rectF = ProfileActivity.v7;
        this.f.setBounds(0, ((i2 - this.T.l2()) - cm.M(72.0f)) - cm.M(24.0f), i, rect2.top);
        GradientDrawable[] gradientDrawableArr = this.x;
        int i5 = i / 5;
        gradientDrawableArr[0].setBounds(0, 0, i5, i2);
        gradientDrawableArr[1].setBounds(i - i5, 0, i, i2);
    }
}
