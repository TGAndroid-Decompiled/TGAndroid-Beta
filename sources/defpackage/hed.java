package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class hed extends View {
    public int E;
    public float F;
    public boolean G;
    public boolean H;
    public float I;
    public float J;
    public float K;
    public AnimatorSet L;
    public ged M;
    public boolean N;
    public final c30 O;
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

    public hed(Context context) {
        super(context);
        this.N = true;
        this.O = new c30(this);
        this.a = context.getResources().getDrawable(2131232900);
        this.b = context.getResources().getDrawable(2131232901);
        this.c = context.getResources().getDrawable(2131232904);
        this.d = context.getResources().getDrawable(2131232905);
        this.e = context.getResources().getDrawable(2131232902);
        this.f = context.getResources().getDrawable(2131232903);
    }

    public final boolean a(float f) {
        if (f < 0.0f || f > 1.0f) {
            return false;
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.K = f;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.L = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.O, f));
        this.L.setDuration(180L);
        this.L.addListener(new rwc(this, (byte) 12));
        this.L.start();
        return true;
    }

    public final void b(boolean r3, float r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hed.b(boolean, float):void");
    }

    public float getZoom() {
        if (this.L != null) {
            return this.K;
        }
        return this.F;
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
            this.h = bm.M(41.0f);
            this.n = measuredHeight;
            this.r = getMeasuredWidth() - bm.M(41.0f);
            this.s = measuredHeight;
            this.w = bm.M(18.0f) + this.h;
            this.x = measuredHeight;
            this.y = this.r - bm.M(18.0f);
            this.E = measuredHeight;
        } else {
            this.h = measuredWidth;
            this.n = bm.M(41.0f);
            this.r = measuredWidth;
            this.s = getMeasuredHeight() - bm.M(41.0f);
            this.w = measuredWidth;
            this.x = bm.M(18.0f) + this.n;
            this.y = measuredWidth;
            this.E = this.s - bm.M(18.0f);
        }
        int M = this.h - bm.M(7.0f);
        int M2 = this.n - bm.M(7.0f);
        int M3 = bm.M(7.0f) + this.h;
        int M4 = bm.M(7.0f) + this.n;
        Drawable drawable2 = this.a;
        drawable2.setBounds(M, M2, M3, M4);
        drawable2.draw(canvas);
        int M5 = this.r - bm.M(7.0f);
        int M6 = this.s - bm.M(7.0f);
        int M7 = bm.M(7.0f) + this.r;
        int M8 = bm.M(7.0f) + this.s;
        Drawable drawable3 = this.b;
        drawable3.setBounds(M5, M6, M7, M8);
        drawable3.draw(canvas);
        int i = this.y;
        int i2 = this.w;
        int i3 = this.E;
        int i4 = this.x;
        float f = this.F;
        int i5 = (int) (((i - i2) * f) + i2);
        int i6 = (int) (((i3 - i4) * f) + i4);
        Drawable drawable4 = this.c;
        Drawable drawable5 = this.d;
        if (z) {
            drawable4.setBounds(i2, i4 - bm.M(3.0f), this.y, bm.M(3.0f) + this.x);
            drawable5.setBounds(this.w, this.x - bm.M(3.0f), i5, bm.M(3.0f) + this.x);
        } else {
            drawable4.setBounds(i4, 0, i3, bm.M(6.0f));
            drawable5.setBounds(this.x, 0, i6, bm.M(6.0f));
            canvas.save();
            canvas.rotate(90.0f);
            canvas.translate(0.0f, (-this.w) - bm.M(3.0f));
        }
        drawable4.draw(canvas);
        drawable5.draw(canvas);
        if (!z) {
            canvas.restore();
        }
        if (this.H) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hed.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDelegate(ged gedVar) {
        this.M = gedVar;
    }
}
