package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class jc0 extends af0 {
    public final byte H;
    public final Object I;

    public jc0(ow0 ow0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = ow0Var;
        this.a = new ul(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new ul(this, this, (byte) 4);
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
                ((kc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                y81 y81Var = ((hj1) obj).h;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                y81 y81Var2 = ((ua2) obj).f;
                if (y81Var2 != null) {
                    y81Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!lm5.b(this)) {
                    super.invalidate();
                    ((x04) obj).f();
                    return;
                }
                return;
            case 5:
                y81 y81Var3 = ((rg5) obj).e;
                if (y81Var3 != null) {
                    y81Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                y81 y81Var4 = ((dk6) obj).h;
                if (y81Var4 != null) {
                    y81Var4.invalidate();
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
                if (((ow0) obj).w) {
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
                    RectF rectF = ol.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((kb8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                nka nkaVar = (nka) obj;
                jc0 jc0Var = nkaVar.b;
                if (jc0Var.getImageReceiver().B()) {
                    f = 1.0f - jc0Var.getImageReceiver().i1;
                }
                nkaVar.d.setAlpha(f);
                nkaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                ugc ugcVar = (ugc) obj;
                o92 o92Var = ugcVar.U;
                if (ugcVar.G) {
                    o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    mcb.h(ugcVar.V, canvas, this.a, o92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                o1d o1dVar = (o1d) obj;
                p1d p1dVar = o1dVar.s;
                Object obj2 = o1dVar.h;
                if ((obj2 instanceof n2d) || (obj2 instanceof o2d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, p1dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), p1dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), p1dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, p1dVar.n);
                }
                if (o1dVar.e) {
                    p1dVar.r.setColor(wtb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, ol.M(20.0f), p1dVar.r);
                    Drawable drawable = p1dVar.w;
                    drawable.setBounds(cq1.A(2, measuredWidth, drawable), cq1.y(2, measuredHeight, p1dVar.w), cq1.w(2, measuredWidth, p1dVar.w), cq1.i(2, measuredHeight, p1dVar.w));
                    p1dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(240.0f), 1073741824));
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
                if (((ugc) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((tg6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public jc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((kc0) this.I).invalidate();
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
                ((kc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                y81 y81Var = ((hj1) obj).h;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                y81 y81Var2 = ((ua2) obj).f;
                if (y81Var2 != null) {
                    y81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (lm5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                y81 y81Var3 = ((rg5) obj).e;
                if (y81Var3 != null) {
                    y81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                y81 y81Var4 = ((dk6) obj).h;
                if (y81Var4 != null) {
                    y81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
