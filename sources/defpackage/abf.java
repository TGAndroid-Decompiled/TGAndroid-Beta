package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class abf extends View {
    public int H;
    public float I;
    public boolean J;
    public boolean K;
    public float L;
    public float M;
    public float N;
    public AnimatorSet O;
    public zaf P;
    public boolean Q;
    public final l40 R;
    public final Drawable a;
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final Drawable f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public abf(Context context) {
        super(context);
        this.Q = true;
        this.R = new l40(this);
        this.a = context.getResources().getDrawable(2131232906);
        this.b = context.getResources().getDrawable(2131232907);
        this.c = context.getResources().getDrawable(2131232910);
        this.d = context.getResources().getDrawable(2131232911);
        this.e = context.getResources().getDrawable(2131232908);
        this.f = context.getResources().getDrawable(2131232909);
    }

    public final boolean a(float f) {
        if (f < 0.0f || f > 1.0f) {
            return false;
        }
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.N = f;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.O = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.R, f));
        this.O.setDuration(180L);
        this.O.addListener(new dqe(this, (byte) 15));
        this.O.start();
        return true;
    }

    public final void b(boolean r3, float r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abf.b(boolean, float):void");
    }

    public float getZoom() {
        if (this.O != null) {
            return this.N;
        }
        return this.I;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        Drawable drawable;
        int measuredWidth = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        if (getMeasuredWidth() > getMeasuredHeight()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.h = an.M(41.0f);
            this.n = measuredHeight;
            this.r = getMeasuredWidth() - an.M(41.0f);
            this.s = measuredHeight;
            this.w = an.M(18.0f) + this.h;
            this.x = measuredHeight;
            this.y = this.r - an.M(18.0f);
            this.H = measuredHeight;
        } else {
            this.h = measuredWidth;
            this.n = an.M(41.0f);
            this.r = measuredWidth;
            this.s = getMeasuredHeight() - an.M(41.0f);
            this.w = measuredWidth;
            this.x = an.M(18.0f) + this.n;
            this.y = measuredWidth;
            this.H = this.s - an.M(18.0f);
        }
        int M = this.h - an.M(7.0f);
        int M2 = this.n - an.M(7.0f);
        int M3 = an.M(7.0f) + this.h;
        int M4 = an.M(7.0f) + this.n;
        Drawable drawable2 = this.a;
        drawable2.setBounds(M, M2, M3, M4);
        drawable2.draw(canvas);
        int M5 = this.r - an.M(7.0f);
        int M6 = this.s - an.M(7.0f);
        int M7 = an.M(7.0f) + this.r;
        int M8 = an.M(7.0f) + this.s;
        Drawable drawable3 = this.b;
        drawable3.setBounds(M5, M6, M7, M8);
        drawable3.draw(canvas);
        int i = this.y;
        int i2 = this.w;
        int i3 = this.H;
        int i4 = this.x;
        float f = this.I;
        int i5 = (int) (((i - i2) * f) + i2);
        int i6 = (int) (((i3 - i4) * f) + i4);
        Drawable drawable4 = this.c;
        Drawable drawable5 = this.d;
        if (z) {
            drawable4.setBounds(i2, i4 - an.M(3.0f), this.y, an.M(3.0f) + this.x);
            drawable5.setBounds(this.w, this.x - an.M(3.0f), i5, an.M(3.0f) + this.x);
        } else {
            drawable4.setBounds(i4, 0, i3, an.M(6.0f));
            drawable5.setBounds(this.x, 0, i6, an.M(6.0f));
            canvas.save();
            canvas.rotate(90.0f);
            canvas.translate(0.0f, (-this.w) - an.M(3.0f));
        }
        drawable4.draw(canvas);
        drawable5.draw(canvas);
        if (!z) {
            canvas.restore();
        }
        if (this.K) {
            drawable = this.f;
        } else {
            drawable = this.e;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        drawable.setBounds(i5 - intrinsicWidth, i6 - intrinsicWidth, i5 + intrinsicWidth, i6 + intrinsicWidth);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.abf.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(zaf zafVar) {
        this.P = zafVar;
    }
}
