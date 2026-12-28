package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class fga extends View implements tie {
    public static final eua x;
    public ImageReceiver a;
    public sd0 b;
    public wu9 c;
    public Paint d;
    public Paint e;
    public xxa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        eua euaVar = new eua(new t6a((byte) 1), new t6a((byte) 2));
        euaVar.c = 100.0f;
        x = euaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            xxa xxaVar = this.f;
            if (xxaVar != null) {
                xxaVar.d();
            }
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            final boolean z3 = false;
            this.s = false;
            this.r = false;
            float f2 = this.n;
            if (z2) {
                final float f3 = f2 * 100.0f;
                xxa xxaVar2 = new xxa(this, x);
                xxaVar2.b = f3;
                xxaVar2.c = true;
                this.f = xxaVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                yxa yxaVar = new yxa(f4);
                yxaVar.i = f4;
                yxaVar.b(450.0f);
                yxaVar.a(1.0f);
                xxaVar2.m = yxaVar;
                this.f.b(new fw3() {
                    @Override
                    public final void a(xxa xxaVar3, float f5, float f6) {
                        fga fgaVar = fga.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !fgaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !fgaVar.r) {
                            return;
                        }
                        fgaVar.s = !z4;
                        fgaVar.r = z4;
                    }
                });
                this.f.a(new yx0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(h63.f);
            this.h.addUpdateListener(new k6a(this, (byte) 7));
            this.h.addListener(new kw8(this, (byte) 23));
            this.h.start();
            return;
        }
        this.n = f;
        invalidate();
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.c.setState(getDrawableState());
    }

    public float getProgress() {
        return this.n;
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.c.jumpToCurrentState();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.e;
        canvas.save();
        float f = 1.0f;
        if (this.r) {
            f = 1.0f - this.n;
        } else if (this.s) {
            f = this.n;
        }
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        this.a.g(canvas);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + nm.M(10.0f);
        canvas.drawLine(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, paint2);
        canvas.drawLine(strokeWidth, getHeight() - strokeWidth, getWidth() - strokeWidth, strokeWidth, paint2);
        canvas.restore();
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getLayoutParams().width, 1073741824), View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, 1073741824));
        this.a.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        String str;
        sd0 sd0Var = this.b;
        if (tLObject instanceof qzc) {
            str = n6f.k((qzc) tLObject, true);
        } else if (tLObject instanceof tub) {
            str = ((tub) tLObject).title;
        } else if (tLObject instanceof dwb) {
            str = ((dwb) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(ki6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        sd0Var.n(tLObject);
        this.a.S(tLObject, sd0Var, null);
    }

    public void setProgress(float f) {
        boolean z;
        if (f != 0.0f) {
            z = true;
        } else {
            z = false;
        }
        a(true, z, f);
    }

    @Override
    public final void updateColors() {
        this.d.setColor(aje.v0(null, aje.Of, false));
        this.e.setColor(aje.v0(null, aje.Nf, false));
        if (this.c != null) {
            int q1 = aje.q1(0.2f, aje.v0(null, aje.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                aje.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = aje.q1(0.2f, aje.v0(null, aje.X5, false));
        int M = nm.M(18.0f);
        int i = this.w;
        wu9 h0 = aje.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && this.c != drawable) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
