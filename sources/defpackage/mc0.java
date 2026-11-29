package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class mc0 extends df0 {
    public final byte H;
    public final Object I;

    public mc0(qw0 qw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = qw0Var;
        this.a = new nm(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new nm(this, this, (byte) 4);
            default:
                return super.c();
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((nc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                b91 b91Var = ((gj1) obj).h;
                if (b91Var != null) {
                    b91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                b91 b91Var2 = ((ja2) obj).f;
                if (b91Var2 != null) {
                    b91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!lk5.b(this)) {
                    super.invalidate();
                    ((zz3) obj).f();
                    return;
                }
                return;
            case 5:
                b91 b91Var3 = ((re5) obj).e;
                if (b91Var3 != null) {
                    b91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                b91 b91Var4 = ((di6) obj).h;
                if (b91Var4 != null) {
                    b91Var4.invalidate();
                }
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        float f = 1.0f;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (((qw0) obj).w) {
                    super.onDraw(canvas);
                    return;
                }
                Drawable t = this.a.t();
                if (t != null) {
                    this.a.i0(0.0f, 0.0f, getWidth(), (getWidth() / t.getIntrinsicWidth()) * t.getIntrinsicHeight());
                    this.a.h(canvas, null);
                    return;
                }
                return;
            case 8:
                if (this.a.R0) {
                    RectF rectF = hm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((u88) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                tha thaVar = (tha) obj;
                mc0 mc0Var = thaVar.b;
                if (mc0Var.getImageReceiver().B()) {
                    f = 1.0f - mc0Var.getImageReceiver().i1;
                }
                thaVar.d.setAlpha(f);
                thaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                xdc xdcVar = (xdc) obj;
                d92 d92Var = xdcVar.U;
                if (xdcVar.G) {
                    d92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    q9b.h(xdcVar.V, canvas, this.a, d92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                iyc iycVar = (iyc) obj;
                jyc jycVar = iycVar.s;
                Object obj2 = iycVar.h;
                if ((obj2 instanceof ezc) || (obj2 instanceof fzc)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, jycVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), jycVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), jycVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, jycVar.n);
                }
                if (iycVar.e) {
                    jycVar.r.setColor(brb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, hm.L(20.0f), jycVar.r);
                    Drawable drawable = jycVar.w;
                    drawable.setBounds(bq1.A(2, measuredWidth, drawable), bq1.y(2, measuredHeight, jycVar.w), bq1.w(2, measuredWidth, jycVar.w), bq1.i(2, measuredHeight, jycVar.w));
                    jycVar.w.draw(canvas);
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
        switch (this.H) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(240.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H) {
            case 10:
                if (((xdc) this.I).U.a(this, motionEvent)) {
                    return true;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                if (drawable != ((se6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public mc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((nc0) this.I).invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((nc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                b91 b91Var = ((gj1) obj).h;
                if (b91Var != null) {
                    b91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                b91 b91Var2 = ((ja2) obj).f;
                if (b91Var2 != null) {
                    b91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (lk5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                b91 b91Var3 = ((re5) obj).e;
                if (b91Var3 != null) {
                    b91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                b91 b91Var4 = ((di6) obj).h;
                if (b91Var4 != null) {
                    b91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
