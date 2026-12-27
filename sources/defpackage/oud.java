package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public class oud extends LinearLayout {
    public int H;
    public final oub I;
    public nud J;
    public Drawable K;
    public boolean L;
    public final go M;
    public og0 a;
    public og0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final wf2[] r;
    public final Drawable s;
    public final yw5 w;
    public final int x;
    public e y;

    public oud(android.content.Context r24, defpackage.yw5 r25, int r26, long r27, defpackage.krd r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oud.<init>(android.content.Context, yw5, int, long, krd):void");
    }

    private Drawable getCompactBackground() {
        int v0 = ord.v0(null, ord.oa, false);
        ColorDrawable colorDrawable = this.e;
        if (colorDrawable == null || colorDrawable.getColor() != v0) {
            this.e = new ColorDrawable(v0);
        }
        return this.e;
    }

    public final boolean a() {
        int i = this.x;
        if (i != 3 && i != 0) {
            return false;
        }
        return true;
    }

    public final void b(Canvas canvas, Drawable drawable, int i) {
        drawable.setAlpha(i);
        if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof zu7)) {
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                bitmapDrawable.setFilterBitmap(true);
                if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / an.p;
                    canvas.scale(f, f);
                    drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
                    int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i2 = (measuredHeight - ceil2) / 2;
                    canvas.save();
                    canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                    drawable.setBounds(measuredWidth, i2, ceil + measuredWidth, ceil2 + i2);
                }
                drawable.draw(canvas);
                canvas.restore();
                return;
            }
            urb.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (drawable instanceof pg0) {
            this.a = ((pg0) drawable).b(canvas, this);
        } else {
            drawable.draw(canvas);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oud.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public wf2[] getCells() {
        return this.r;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            wf2[] wf2VarArr = this.r;
            if (i < wf2VarArr.length) {
                wf2VarArr[i].invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.K;
        if (drawable instanceof xb2) {
            ((xb2) drawable).f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        og0 og0Var = this.a;
        if (og0Var != null) {
            og0Var.dispose();
            this.a = null;
        }
        og0 og0Var2 = this.b;
        if (og0Var2 != null) {
            og0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.K;
        if (drawable instanceof xb2) {
            ((xb2) drawable).g(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        Drawable drawable;
        int i;
        boolean z3;
        Drawable drawable2 = this.K;
        if (drawable2 == null) {
            drawable2 = ord.r0();
        }
        if (ord.d != null) {
            invalidate();
        }
        if (this.K == null && pxa.B0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            drawable2 = getCompactBackground();
        }
        if (this.f != z) {
            this.f = z;
            if (this.c != null && !this.n) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.h = z3;
            this.n = false;
        }
        Drawable drawable3 = this.c;
        go goVar = this.M;
        if (drawable2 != drawable3 && drawable2 != null) {
            if (!ord.g1() && !this.L && !this.h) {
                og0 og0Var = this.a;
                if (og0Var != null) {
                    og0Var.dispose();
                    this.a = null;
                }
            } else {
                this.d = this.c;
                this.b = this.a;
            }
            this.c = drawable2;
            goVar.f(true, 0.0f);
        }
        if (this.J != null && this.c != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            b(canvas, this.c, 255);
            Drawable drawable4 = this.d;
            if (drawable4 != null) {
                this.J.e(canvas, drawable4);
            }
        }
        boolean z4 = this.L;
        yw5 yw5Var = this.w;
        if (!z4 && !this.h) {
            f = yw5Var.getThemeAnimationValue();
        } else {
            f = goVar.f(false, 1.0f);
        }
        for (int i2 = 0; i2 < 2 && !z2; i2++) {
            if (i2 == 0) {
                drawable = this.d;
            } else {
                drawable = this.c;
            }
            if (drawable != null) {
                if (i2 == 1 && this.d != null && (yw5Var != null || this.L)) {
                    i = (int) (255.0f * f);
                } else {
                    i = 255;
                }
                if (i > 0) {
                    b(canvas, drawable, i);
                    if (i2 == 0 && this.d != null && f >= 1.0f) {
                        og0 og0Var2 = this.b;
                        if (og0Var2 != null) {
                            og0Var2.dispose();
                            this.b = null;
                        }
                        this.d = null;
                        this.h = false;
                        invalidate();
                    }
                }
            }
        }
        if ((getParent() instanceof oo9) && ((oo9) getParent()).h1()) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Drawable drawable5 = this.s;
        drawable5.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable5.draw(canvas);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOverrideBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.K instanceof xb2) && isAttachedToWindow()) {
            ((xb2) this.K).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        nud nudVar = this.J;
        if (nudVar != null) {
            nudVar.b = f;
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.K && drawable != this.d && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }

    public oud(Context context, yw5 yw5Var, int i) {
        this(context, yw5Var, i, 0L, null);
    }
}
