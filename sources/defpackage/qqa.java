package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qqa extends View implements e8c {
    public static final m5b x;
    public ImageReceiver a;
    public le0 b;
    public l4a c;
    public Paint d;
    public Paint e;
    public g9b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        m5b m5bVar = new m5b(new vga((byte) 1), new vga((byte) 2));
        m5bVar.c = 100.0f;
        x = m5bVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            g9b g9bVar = this.f;
            if (g9bVar != null) {
                g9bVar.d();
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
                g9b g9bVar2 = new g9b(this, x);
                g9bVar2.b = f3;
                g9bVar2.c = true;
                this.f = g9bVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                h9b h9bVar = new h9b(f4);
                h9bVar.i = f4;
                h9bVar.b(450.0f);
                h9bVar.a(1.0f);
                g9bVar2.m = h9bVar;
                this.f.b(new mz3() {
                    @Override
                    public final void a(g9b g9bVar3, float f5, float f6) {
                        qqa qqaVar = qqa.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !qqaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !qqaVar.r) {
                            return;
                        }
                        qqaVar.s = !z4;
                        qqaVar.r = z4;
                    }
                });
                this.f.a(new dz0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(m93.f);
            this.h.addUpdateListener(new mia(this, (byte) 6));
            this.h.addListener(new j59(this, (byte) 21));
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
        float strokeWidth = paint2.getStrokeWidth() + cn.M(10.0f);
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
        this.a.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        String str;
        le0 le0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = uwc.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(xo6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        le0Var.k(tLObject);
        this.a.T(tLObject, le0Var, null);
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
        this.d.setColor(l8c.v0(null, l8c.Of, false));
        this.e.setColor(l8c.v0(null, l8c.Nf, false));
        if (this.c != null) {
            int q1 = l8c.q1(0.2f, l8c.v0(null, l8c.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                l8c.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = l8c.q1(0.2f, l8c.v0(null, l8c.X5, false));
        int M = cn.M(18.0f);
        int i = this.w;
        l4a h0 = l8c.h0(M, M, M, M, 0, i, i);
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
