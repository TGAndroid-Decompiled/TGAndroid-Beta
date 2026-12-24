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

    public vc0(vw0 vw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = vw0Var;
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
                k91 k91Var = ((pj1) obj).f;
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
                if (!op5.b(this)) {
                    super.invalidate();
                    ((u14) obj).f();
                    return;
                }
                return;
            case 5:
                k91 k91Var3 = ((uj5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                k91 k91Var4 = ((nn6) obj).h;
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
                if (((vw0) obj).w) {
                    super.onDraw(canvas);
                    return;
                }
                Drawable s = this.a.s();
                if (s != null) {
                    this.a.g0(0.0f, 0.0f, getWidth(), (getWidth() / s.getIntrinsicWidth()) * s.getIntrinsicHeight());
                    this.a.g(canvas);
                    return;
                }
                return;
            case 8:
                if (this.a.R0) {
                    RectF rectF = bm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((sg8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                jqa jqaVar = (jqa) obj;
                vc0 vc0Var = jqaVar.b;
                if (vc0Var.getImageReceiver().A()) {
                    f = 1.0f - vc0Var.getImageReceiver().i1;
                }
                jqaVar.d.setAlpha(f);
                jqaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                wnc wncVar = (wnc) obj;
                u92 u92Var = wncVar.U;
                if (wncVar.G) {
                    u92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    oib.h(wncVar.V, canvas, this.a, u92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                l9d l9dVar = (l9d) obj;
                m9d m9dVar = l9dVar.s;
                Object obj2 = l9dVar.h;
                if ((obj2 instanceof kad) || (obj2 instanceof lad)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, m9dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), m9dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), m9dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, m9dVar.n);
                }
                if (l9dVar.e) {
                    m9dVar.r.setColor(p0c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, bm.M(20.0f), m9dVar.r);
                    Drawable drawable = m9dVar.w;
                    drawable.setBounds(xr1.A(2, measuredWidth, drawable), xr1.z(2, measuredHeight, m9dVar.w), xr1.x(2, measuredWidth, m9dVar.w), xr1.m(2, measuredHeight, m9dVar.w));
                    m9dVar.w.draw(canvas);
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
                if (((wnc) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((bk6) this.I).n && !super.verifyDrawable(drawable)) {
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
                k91 k91Var = ((pj1) obj).f;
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
                if (op5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                k91 k91Var3 = ((uj5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                k91 k91Var4 = ((nn6) obj).h;
                if (k91Var4 != null) {
                    k91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
