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
public final class oda extends View implements otb {
    public static final qra x;
    public ImageReceiver a;
    public oc0 b;
    public eg0 c;
    public Paint d;
    public Paint e;
    public mva f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        qra qraVar = new qra(new cx9((byte) 20), new cx9((byte) 21));
        qraVar.c = 100.0f;
        x = qraVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            mva mvaVar = this.f;
            if (mvaVar != null) {
                mvaVar.d();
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
                mva mvaVar2 = new mva(this, x);
                mvaVar2.b = f3;
                mvaVar2.c = true;
                this.f = mvaVar2;
                if (f < this.n) {
                    z3 = true;
                }
                final float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                nva nvaVar = new nva(f4);
                nvaVar.i = f4;
                nvaVar.b(450.0f);
                nvaVar.a(1.0f);
                mvaVar2.m = nvaVar;
                this.f.b(new su3() {
                    @Override
                    public final void a(mva mvaVar3, float f5, float f6) {
                        oda odaVar = oda.this;
                        boolean z4 = z3;
                        if (z4) {
                            if (f5 > f3 / 2.0f || !odaVar.s) {
                                return;
                            }
                        } else if (f5 < f4 / 2.0f || !odaVar.r) {
                            return;
                        }
                        odaVar.s = !z4;
                        odaVar.r = z4;
                    }
                });
                this.f.a(new fx0(this, (byte) 10));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(j63.f);
            this.h.addUpdateListener(new o89(this, (byte) 27));
            this.h.addListener(new qb9(this, (byte) 12));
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
        this.a.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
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
        this.a.h(canvas, null);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + ol.M(10.0f);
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
        this.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        String str;
        oc0 oc0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = lhc.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(of6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        oc0Var.k(tLObject);
        this.a.U(tLObject, oc0Var, null);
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
        this.d.setColor(wtb.w0(null, wtb.Uf, false));
        this.e.setColor(wtb.w0(null, wtb.Tf, false));
        if (this.c != null) {
            int p1 = wtb.p1(0.2f, wtb.w0(null, wtb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                wtb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = wtb.p1(0.2f, wtb.w0(null, wtb.d6, false));
        int M = ol.M(18.0f);
        int i = this.w;
        eg0 i0 = wtb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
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
