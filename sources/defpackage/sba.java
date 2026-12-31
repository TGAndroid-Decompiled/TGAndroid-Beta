package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class sba extends View implements tue {
    public static final hpa x;
    public ImageReceiver a;
    public nd0 b;
    public rq9 c;
    public Paint d;
    public Paint e;
    public ata f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        hpa hpaVar = new hpa(new qba((byte) 0), new qba((byte) 1));
        hpaVar.c = 100.0f;
        x = hpaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            ata ataVar = this.f;
            if (ataVar != null) {
                ataVar.d();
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
                ata ataVar2 = new ata(this, x);
                ataVar2.b = f3;
                ataVar2.c = true;
                this.f = ataVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                bta btaVar = new bta(f4);
                btaVar.i = f4;
                btaVar.b(450.0f);
                btaVar.a(1.0f);
                ataVar2.m = btaVar;
                this.f.b(new qu3() {
                    @Override
                    public final void a(ata ataVar3, float f5, float f6) {
                        sba sbaVar = sba.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !sbaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !sbaVar.r) {
                            return;
                        }
                        sbaVar.s = !z4;
                        sbaVar.r = z4;
                    }
                });
                this.f.a(new nx0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(t43.f);
            this.h.addUpdateListener(new f2a(this, (byte) 7));
            this.h.addListener(new bt8(this, (byte) 23));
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
        float strokeWidth = paint2.getStrokeWidth() + pm.M(10.0f);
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
        nd0 nd0Var = this.b;
        if (tLObject instanceof s8d) {
            str = iif.k((s8d) tLObject, true);
        } else if (tLObject instanceof iqb) {
            str = ((iqb) tLObject).title;
        } else if (tLObject instanceof bsb) {
            str = ((bsb) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(rf6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        nd0Var.n(tLObject);
        this.a.S(tLObject, nd0Var, null);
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
        this.d.setColor(ave.v0(null, ave.Of, false));
        this.e.setColor(ave.v0(null, ave.Nf, false));
        if (this.c != null) {
            int q1 = ave.q1(0.2f, ave.v0(null, ave.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                ave.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = ave.q1(0.2f, ave.v0(null, ave.X5, false));
        int M = pm.M(18.0f);
        int i = this.w;
        rq9 h0 = ave.h0(M, M, M, M, 0, i, i);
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
