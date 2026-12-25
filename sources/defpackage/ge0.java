package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ge0 extends yg0 {
    public final byte K;
    public final Object L;

    public ge0(ly0 ly0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = ly0Var;
        this.a = new in(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new in(this, this, (byte) 3);
            default:
                return super.d();
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.invalidate();
                ((he0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                cb1 cb1Var = ((jl1) obj).f;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                cb1 cb1Var2 = ((id2) obj).f;
                if (cb1Var2 != null) {
                    cb1Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!yu5.b(this)) {
                    super.invalidate();
                    ((v54) obj).f();
                    return;
                }
                return;
            case 5:
                cb1 cb1Var3 = ((fp5) obj).e;
                if (cb1Var3 != null) {
                    cb1Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                cb1 cb1Var4 = ((nt6) obj).h;
                if (cb1Var4 != null) {
                    cb1Var4.invalidate();
                }
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        float f = 1.0f;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (((ly0) obj).w) {
                    super.onDraw(canvas);
                    return;
                }
                Drawable s = this.a.s();
                if (s != null) {
                    this.a.h0(0.0f, 0.0f, getWidth(), (getWidth() / s.getIntrinsicWidth()) * s.getIntrinsicHeight());
                    this.a.g(canvas);
                    return;
                }
                return;
            case 8:
                if (this.a.U0) {
                    RectF rectF = cn.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((gm8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                zwa zwaVar = (zwa) obj;
                ge0 ge0Var = zwaVar.b;
                if (ge0Var.getImageReceiver().A()) {
                    f = 1.0f - ge0Var.getImageReceiver().l1;
                }
                zwaVar.d.setAlpha(f);
                zwaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                vuc vucVar = (vuc) obj;
                xb2 xb2Var = vucVar.a0;
                if (vucVar.J) {
                    xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    lpb.h(vucVar.b0, canvas, this.a, xb2Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                rhd rhdVar = (rhd) obj;
                shd shdVar = rhdVar.s;
                Object obj2 = rhdVar.h;
                if ((obj2 instanceof qid) || (obj2 instanceof rid)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, shdVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), shdVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), shdVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, shdVar.n);
                }
                if (rhdVar.e) {
                    shdVar.r.setColor(d7c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, cn.M(20.0f), shdVar.r);
                    Drawable drawable = shdVar.w;
                    drawable.setBounds(bs1.z(2, measuredWidth, drawable), bs1.y(2, measuredHeight, shdVar.w), bs1.w(2, measuredWidth, shdVar.w), bs1.j(2, measuredHeight, shdVar.w));
                    shdVar.w.draw(canvas);
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.K) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(240.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 10:
                if (((vuc) this.L).a0.a(this, motionEvent)) {
                    return true;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                if (drawable != ((aq6) this.L).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ge0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((he0) this.L).invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((he0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                cb1 cb1Var = ((jl1) obj).f;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                cb1 cb1Var2 = ((id2) obj).f;
                if (cb1Var2 != null) {
                    cb1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (yu5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                cb1 cb1Var3 = ((fp5) obj).e;
                if (cb1Var3 != null) {
                    cb1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                cb1 cb1Var4 = ((nt6) obj).h;
                if (cb1Var4 != null) {
                    cb1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
