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
public final class paa extends View implements hqb {
    public static final noa x;
    public ImageReceiver a;
    public rb0 b;
    public hf0 c;
    public Paint d;
    public Paint e;
    public hsa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        noa noaVar = new noa(new eu9((byte) 10), new eu9((byte) 11));
        noaVar.c = 100.0f;
        x = noaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (z) {
            hsa hsaVar = this.f;
            if (hsaVar != null) {
                hsaVar.d();
            }
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean z3 = false;
            this.s = false;
            this.r = false;
            float f2 = this.n;
            if (z2) {
                float f3 = f2 * 100.0f;
                hsa hsaVar2 = new hsa(this, x);
                hsaVar2.b = f3;
                hsaVar2.c = true;
                this.f = hsaVar2;
                if (f < this.n) {
                    z3 = true;
                }
                float f4 = f * 100.0f;
                this.s = z3;
                this.r = !z3;
                isa isaVar = new isa(f4);
                isaVar.i = f4;
                isaVar.b(450.0f);
                isaVar.a(1.0f);
                hsaVar2.m = isaVar;
                this.f.b(new i02(this, z3, f3, f4));
                this.f.a(new iw0(this, (byte) 9));
                this.f.h();
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(t43.f);
            this.h.addUpdateListener(new k69(this, (byte) 23));
            this.h.addListener(new zq9(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + gl.M(10.0f);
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
        rb0 rb0Var = this.b;
        if (tLObject instanceof TLRPC.User) {
            str = cec.k((TLRPC.User) tLObject, true);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.ChatInvite) {
            str = ((TLRPC.ChatInvite) tLObject).title;
        } else {
            str = "";
        }
        setContentDescription(sc6.a0("AccDescrSendAsPeer", null, 2131754770, str));
        rb0Var.k(tLObject);
        this.a.U(tLObject, rb0Var, null);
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
        this.d.setColor(pqb.w0(null, pqb.Uf, false));
        this.e.setColor(pqb.w0(null, pqb.Tf, false));
        if (this.c != null) {
            int p1 = pqb.p1(0.2f, pqb.w0(null, pqb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                pqb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = pqb.p1(0.2f, pqb.w0(null, pqb.d6, false));
        int M = gl.M(18.0f);
        int i = this.w;
        hf0 i0 = pqb.i0(M, M, M, M, 0, i, i);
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
