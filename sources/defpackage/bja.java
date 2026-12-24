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
public final class bja extends View implements h0c {
    public static final uxa x;
    public ImageReceiver a;
    public ad0 b;
    public tx9 c;
    public Paint d;
    public Paint e;
    public l1b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        uxa uxaVar = new uxa(new d0a((byte) 26), new d0a((byte) 27));
        uxaVar.c = 100.0f;
        x = uxaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            l1b l1bVar = this.f;
            if (l1bVar != null) {
                l1bVar.d();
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
                l1b l1bVar2 = new l1b(this, x);
                l1bVar2.b = f3;
                l1bVar2.c = true;
                this.f = l1bVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                m1b m1bVar = new m1b(f4);
                m1bVar.i = f4;
                m1bVar.b(450.0f);
                m1bVar.a(1.0f);
                l1bVar2.m = m1bVar;
                this.f.b(new sv3() {
                    @Override
                    public final void a(l1b l1bVar3, float f5, float f6) {
                        bja bjaVar = bja.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !bjaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !bjaVar.r) {
                            return;
                        }
                        bjaVar.s = !z4;
                        bjaVar.r = z4;
                    }
                });
                this.f.a(new mx0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(a73.f);
            this.h.addUpdateListener(new bca(this, (byte) 4));
            this.h.addListener(new o29(this, (byte) 19));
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
        float strokeWidth = paint2.getStrokeWidth() + bm.M(10.0f);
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
        ad0 ad0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = moc.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(wi6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        ad0Var.k(tLObject);
        this.a.S(tLObject, ad0Var, null);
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
        this.d.setColor(p0c.v0(null, p0c.Of, false));
        this.e.setColor(p0c.v0(null, p0c.Nf, false));
        if (this.c != null) {
            int p1 = p0c.p1(0.2f, p0c.v0(null, p0c.X5, false));
            if (p1 != this.w) {
                this.w = p1;
                p0c.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = p0c.p1(0.2f, p0c.v0(null, p0c.X5, false));
        int M = bm.M(18.0f);
        int i = this.w;
        tx9 h0 = p0c.h0(M, M, M, M, 0, i, i);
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
