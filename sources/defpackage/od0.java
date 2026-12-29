package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class od0 extends cg0 {
    public final byte K;
    public final Object L;

    public od0(hx0 hx0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = hx0Var;
        this.a = new tm(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new tm(this, this, (byte) 3);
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
                ((pd0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                u91 u91Var = ((vj1) obj).f;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                u91 u91Var2 = ((bb2) obj).f;
                if (u91Var2 != null) {
                    u91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!gp5.b(this)) {
                    super.invalidate();
                    ((o24) obj).f();
                    return;
                }
                return;
            case 5:
                u91 u91Var3 = ((pj5) obj).e;
                if (u91Var3 != null) {
                    u91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                u91 u91Var4 = ((xn6) obj).h;
                if (u91Var4 != null) {
                    u91Var4.invalidate();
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
                if (((hx0) obj).w) {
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
                if (this.a.U0) {
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((qg8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                cpa cpaVar = (cpa) obj;
                od0 od0Var = cpaVar.b;
                if (od0Var.getImageReceiver().A()) {
                    f = 1.0f - od0Var.getImageReceiver().l1;
                }
                cpaVar.d.setAlpha(f);
                cpaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                q9f q9fVar = (q9f) obj;
                r92 r92Var = q9fVar.a0;
                if (q9fVar.J) {
                    r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    mgb.h(q9fVar.b0, canvas, this.a, r92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                nwf nwfVar = (nwf) obj;
                owf owfVar = nwfVar.s;
                Object obj2 = nwfVar.h;
                if ((obj2 instanceof mxf) || (obj2 instanceof nxf)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, owfVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), owfVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), owfVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, owfVar.n);
                }
                if (nwfVar.e) {
                    owfVar.r.setColor(yle.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, nm.M(20.0f), owfVar.r);
                    Drawable drawable = owfVar.w;
                    drawable.setBounds(oq1.z(2, measuredWidth, drawable), oq1.y(2, measuredHeight, owfVar.w), oq1.w(2, measuredWidth, owfVar.w), oq1.j(2, measuredHeight, owfVar.w));
                    owfVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(240.0f), 1073741824));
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
                if (((q9f) this.L).a0.a(this, motionEvent)) {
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
                if (drawable != ((kk6) this.L).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public od0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((pd0) this.L).invalidate();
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
                ((pd0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                u91 u91Var = ((vj1) obj).f;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                u91 u91Var2 = ((bb2) obj).f;
                if (u91Var2 != null) {
                    u91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (gp5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                u91 u91Var3 = ((pj5) obj).e;
                if (u91Var3 != null) {
                    u91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                u91 u91Var4 = ((xn6) obj).h;
                if (u91Var4 != null) {
                    u91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
