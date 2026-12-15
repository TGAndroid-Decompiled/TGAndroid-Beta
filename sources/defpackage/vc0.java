package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class vc0 extends mf0 {
    public final byte H;
    public final Object I;

    public vc0(zw0 zw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = zw0Var;
        this.a = new hm(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 6:
                return new hm(this, this, (byte) 4);
            default:
                return super.d();
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((wc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                n91 n91Var = ((sj1) obj).f;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                n91 n91Var2 = ((fb2) obj).f;
                if (n91Var2 != null) {
                    n91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!ap5.b(this)) {
                    super.invalidate();
                    ((u14) obj).f();
                    return;
                }
                return;
            case 5:
                n91 n91Var3 = ((gj5) obj).e;
                if (n91Var3 != null) {
                    n91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                n91 n91Var4 = ((xm6) obj).h;
                if (n91Var4 != null) {
                    n91Var4.invalidate();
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
                if (((zw0) obj).w) {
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
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((bf8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                ioa ioaVar = (ioa) obj;
                vc0 vc0Var = ioaVar.b;
                if (vc0Var.getImageReceiver().B()) {
                    f = 1.0f - vc0Var.getImageReceiver().i1;
                }
                ioaVar.d.setAlpha(f);
                ioaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                alc alcVar = (alc) obj;
                v92 v92Var = alcVar.U;
                if (alcVar.G) {
                    v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rgb.h(alcVar.V, canvas, this.a, v92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                a6d a6dVar = (a6d) obj;
                b6d b6dVar = a6dVar.s;
                Object obj2 = a6dVar.h;
                if ((obj2 instanceof z6d) || (obj2 instanceof a7d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, b6dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), b6dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), b6dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, b6dVar.n);
                }
                if (a6dVar.e) {
                    b6dVar.r.setColor(cyb.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, bm.M(20.0f), b6dVar.r);
                    Drawable drawable = b6dVar.w;
                    drawable.setBounds(ds1.A(2, measuredWidth, drawable), ds1.z(2, measuredHeight, b6dVar.w), ds1.x(2, measuredWidth, b6dVar.w), ds1.m(2, measuredHeight, b6dVar.w));
                    b6dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(240.0f), 1073741824));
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
                if (((alc) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((mj6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public vc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((wc0) this.I).invalidate();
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
                ((wc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                n91 n91Var = ((sj1) obj).f;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                n91 n91Var2 = ((fb2) obj).f;
                if (n91Var2 != null) {
                    n91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (ap5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                n91 n91Var3 = ((gj5) obj).e;
                if (n91Var3 != null) {
                    n91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                n91 n91Var4 = ((xm6) obj).h;
                if (n91Var4 != null) {
                    n91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
