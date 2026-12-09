package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class uc0 extends lf0 {
    public final byte H;
    public final Object I;

    public uc0(zw0 zw0Var, Context context) {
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
                ((vc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                k91 k91Var = ((rj1) obj).h;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                k91 k91Var2 = ((eb2) obj).f;
                if (k91Var2 != null) {
                    k91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!eo5.b(this)) {
                    super.invalidate();
                    ((h14) obj).f();
                    return;
                }
                return;
            case 5:
                k91 k91Var3 = ((ki5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                k91 k91Var4 = ((am6) obj).h;
                if (k91Var4 != null) {
                    k91Var4.invalidate();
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
                    ((fe8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                dna dnaVar = (dna) obj;
                uc0 uc0Var = dnaVar.b;
                if (uc0Var.getImageReceiver().B()) {
                    f = 1.0f - uc0Var.getImageReceiver().i1;
                }
                dnaVar.d.setAlpha(f);
                dnaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                kjc kjcVar = (kjc) obj;
                x92 x92Var = kjcVar.U;
                if (kjcVar.G) {
                    x92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    hfb.h(kjcVar.V, canvas, this.a, x92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                h4d h4dVar = (h4d) obj;
                i4d i4dVar = h4dVar.s;
                Object obj2 = h4dVar.h;
                if ((obj2 instanceof g5d) || (obj2 instanceof h5d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, i4dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), i4dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), i4dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, i4dVar.n);
                }
                if (h4dVar.e) {
                    i4dVar.r.setColor(nwb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, bm.M(20.0f), i4dVar.r);
                    Drawable drawable = i4dVar.w;
                    drawable.setBounds(nq1.A(2, measuredWidth, drawable), nq1.z(2, measuredHeight, i4dVar.w), nq1.x(2, measuredWidth, i4dVar.w), nq1.k(2, measuredHeight, i4dVar.w));
                    i4dVar.w.draw(canvas);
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
                if (((kjc) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((pi6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public uc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((vc0) this.I).invalidate();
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
                ((vc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                k91 k91Var = ((rj1) obj).h;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                k91 k91Var2 = ((eb2) obj).f;
                if (k91Var2 != null) {
                    k91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (eo5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                k91 k91Var3 = ((ki5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                k91 k91Var4 = ((am6) obj).h;
                if (k91Var4 != null) {
                    k91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
