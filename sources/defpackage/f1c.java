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
public class f1c extends LinearLayout {
    public int E;
    public final wrb F;
    public e1c G;
    public Drawable H;
    public boolean I;
    public final gn J;
    public gf0 a;
    public gf0 b;
    public Drawable c;
    public Drawable d;
    public ColorDrawable e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final yd2[] r;
    public final Drawable s;
    public final ir5 w;
    public final int x;
    public e y;

    public f1c(android.content.Context r25, defpackage.ir5 r26, int r27, long r28, defpackage.cyb r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f1c.<init>(android.content.Context, ir5, int, long, cyb):void");
    }

    private Drawable getCompactBackground() {
        int v0 = gyb.v0(null, gyb.oa, false);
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
        if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof ao7)) {
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                bitmapDrawable.setFilterBitmap(true);
                if (bitmapDrawable.getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / bm.p;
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
            iib.j(canvas, drawable, getWidth(), getHeight());
            return;
        }
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        if (drawable instanceof hf0) {
            this.a = ((hf0) drawable).b(canvas, this);
        } else {
            drawable.draw(canvas);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.G != null && canvas.isHardwareAccelerated()) {
            this.G.b(canvas);
            invalidate();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.x != 2 && !a()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public yd2[] getCells() {
        return this.r;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        int i = 0;
        while (true) {
            yd2[] yd2VarArr = this.r;
            if (i < yd2VarArr.length) {
                yd2VarArr[i].invalidate();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.H;
        if (drawable instanceof ba2) {
            ((ba2) drawable).f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gf0 gf0Var = this.a;
        if (gf0Var != null) {
            gf0Var.dispose();
            this.a = null;
        }
        gf0 gf0Var2 = this.b;
        if (gf0Var2 != null) {
            gf0Var2.dispose();
            this.b = null;
        }
        Drawable drawable = this.H;
        if (drawable instanceof ba2) {
            ((ba2) drawable).g(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float e;
        Drawable drawable;
        int i;
        boolean z3;
        Drawable drawable2 = this.H;
        if (drawable2 == null) {
            drawable2 = gyb.q0();
        }
        if (gyb.d != null) {
            invalidate();
        }
        if (this.H == null && joa.C0) {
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
        gn gnVar = this.J;
        if (drawable2 != drawable3 && drawable2 != null) {
            if (!gyb.f1() && !this.I && !this.h) {
                gf0 gf0Var = this.a;
                if (gf0Var != null) {
                    gf0Var.dispose();
                    this.a = null;
                }
            } else {
                this.d = this.c;
                this.b = this.a;
            }
            this.c = drawable2;
            gnVar.e(true, 0.0f);
        }
        if (this.G != null && this.c != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            b(canvas, this.c, 255);
            Drawable drawable4 = this.d;
            if (drawable4 != null) {
                this.G.d(canvas, drawable4);
            }
        }
        boolean z4 = this.I;
        ir5 ir5Var = this.w;
        if (!z4 && !this.h) {
            e = ir5Var.getThemeAnimationValue();
        } else {
            e = gnVar.e(false, 1.0f);
        }
        for (int i2 = 0; i2 < 2 && !z2; i2++) {
            if (i2 == 0) {
                drawable = this.d;
            } else {
                drawable = this.c;
            }
            if (drawable != null) {
                if (i2 == 1 && this.d != null && (ir5Var != null || this.I)) {
                    i = (int) (255.0f * e);
                } else {
                    i = 255;
                }
                if (i > 0) {
                    b(canvas, drawable, i);
                    if (i2 == 0 && this.d != null && e >= 1.0f) {
                        gf0 gf0Var2 = this.b;
                        if (gf0Var2 != null) {
                            gf0Var2.dispose();
                            this.b = null;
                        }
                        this.d = null;
                        this.h = false;
                        invalidate();
                    }
                }
            }
        }
        if ((getParent() instanceof gg9) && ((gg9) getParent()).g1()) {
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
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        if ((this.H instanceof ba2) && isAttachedToWindow()) {
            ((ba2) this.H).f(this);
        }
        invalidate();
    }

    public void setStyleMorphProgress(float f) {
        e1c e1cVar = this.G;
        if (e1cVar != null) {
            e1cVar.b = f;
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.H && drawable != this.d && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }

    public f1c(Context context, ir5 ir5Var, int i) {
        this(context, ir5Var, i, 0L, null);
    }
}
