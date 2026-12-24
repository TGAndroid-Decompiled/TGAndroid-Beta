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

    public ge0(my0 my0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = my0Var;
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
                eb1 eb1Var = ((ll1) obj).f;
                if (eb1Var != null) {
                    eb1Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                eb1 eb1Var2 = ((jd2) obj).f;
                if (eb1Var2 != null) {
                    eb1Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!cv5.b(this)) {
                    super.invalidate();
                    ((x54) obj).f();
                    return;
                }
                return;
            case 5:
                eb1 eb1Var3 = ((jp5) obj).e;
                if (eb1Var3 != null) {
                    eb1Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                eb1 eb1Var4 = ((qt6) obj).h;
                if (eb1Var4 != null) {
                    eb1Var4.invalidate();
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
                if (((my0) obj).w) {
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
                    ((gn8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                aya ayaVar = (aya) obj;
                ge0 ge0Var = ayaVar.b;
                if (ge0Var.getImageReceiver().A()) {
                    f = 1.0f - ge0Var.getImageReceiver().l1;
                }
                ayaVar.d.setAlpha(f);
                ayaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                ewc ewcVar = (ewc) obj;
                zb2 zb2Var = ewcVar.a0;
                if (ewcVar.J) {
                    zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    kqb.h(ewcVar.b0, canvas, this.a, zb2Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                bjd bjdVar = (bjd) obj;
                cjd cjdVar = bjdVar.s;
                Object obj2 = bjdVar.h;
                if ((obj2 instanceof zjd) || (obj2 instanceof akd)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, cjdVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), cjdVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), cjdVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, cjdVar.n);
                }
                if (bjdVar.e) {
                    cjdVar.r.setColor(l8c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, cn.M(20.0f), cjdVar.r);
                    Drawable drawable = cjdVar.w;
                    drawable.setBounds(ds1.z(2, measuredWidth, drawable), ds1.y(2, measuredHeight, cjdVar.w), ds1.w(2, measuredWidth, cjdVar.w), ds1.j(2, measuredHeight, cjdVar.w));
                    cjdVar.w.draw(canvas);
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
                if (((ewc) this.L).a0.a(this, motionEvent)) {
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
                if (drawable != ((dq6) this.L).n && !super.verifyDrawable(drawable)) {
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
                eb1 eb1Var = ((ll1) obj).f;
                if (eb1Var != null) {
                    eb1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                eb1 eb1Var2 = ((jd2) obj).f;
                if (eb1Var2 != null) {
                    eb1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (cv5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                eb1 eb1Var3 = ((jp5) obj).e;
                if (eb1Var3 != null) {
                    eb1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                eb1 eb1Var4 = ((qt6) obj).h;
                if (eb1Var4 != null) {
                    eb1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
