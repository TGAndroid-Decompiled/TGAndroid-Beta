package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class kc0 extends bf0 {
    public final byte H;
    public final Object I;

    public kc0(pw0 pw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = pw0Var;
        this.a = new vl(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new vl(this, this, (byte) 4);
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
                ((lc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                z81 z81Var = ((ij1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                z81 z81Var2 = ((va2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!nm5.b(this)) {
                    super.invalidate();
                    ((y04) obj).f();
                    return;
                }
                return;
            case 5:
                z81 z81Var3 = ((tg5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                z81 z81Var4 = ((fk6) obj).h;
                if (z81Var4 != null) {
                    z81Var4.invalidate();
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
                if (((pw0) obj).w) {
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
                    RectF rectF = pl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((lb8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                oka okaVar = (oka) obj;
                kc0 kc0Var = okaVar.b;
                if (kc0Var.getImageReceiver().B()) {
                    f = 1.0f - kc0Var.getImageReceiver().i1;
                }
                okaVar.d.setAlpha(f);
                okaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                vgc vgcVar = (vgc) obj;
                p92 p92Var = vgcVar.U;
                if (vgcVar.G) {
                    p92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ocb.h(vgcVar.V, canvas, this.a, p92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                p1d p1dVar = (p1d) obj;
                q1d q1dVar = p1dVar.s;
                Object obj2 = p1dVar.h;
                if ((obj2 instanceof o2d) || (obj2 instanceof p2d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, q1dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), q1dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), q1dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, q1dVar.n);
                }
                if (p1dVar.e) {
                    q1dVar.r.setColor(wtb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pl.M(20.0f), q1dVar.r);
                    Drawable drawable = q1dVar.w;
                    drawable.setBounds(dq1.A(2, measuredWidth, drawable), dq1.y(2, measuredHeight, q1dVar.w), dq1.w(2, measuredWidth, q1dVar.w), dq1.j(2, measuredHeight, q1dVar.w));
                    q1dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(240.0f), 1073741824));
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
                if (((vgc) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((vg6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public kc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((lc0) this.I).invalidate();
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
                ((lc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                z81 z81Var = ((ij1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                z81 z81Var2 = ((va2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (nm5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                z81 z81Var3 = ((tg5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                z81 z81Var4 = ((fk6) obj).h;
                if (z81Var4 != null) {
                    z81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
