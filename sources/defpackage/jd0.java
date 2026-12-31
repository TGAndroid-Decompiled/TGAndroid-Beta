package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class jd0 extends wf0 {
    public final byte K;
    public final Object L;

    public jd0(ww0 ww0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = ww0Var;
        this.a = new vm(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 7:
                return new vm(this, this, (byte) 3);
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
                ((kd0) obj).invalidate();
                return;
            case 1:
            case 5:
            case 7:
            default:
                super.invalidate();
                return;
            case 2:
                i91 i91Var = ((ej1) obj).f;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                i91 i91Var2 = ((u92) obj).f;
                if (i91Var2 != null) {
                    i91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!cm5.b(this)) {
                    super.invalidate();
                    ((u04) obj).f();
                    return;
                }
                return;
            case 6:
                i91 i91Var3 = ((qg5) obj).e;
                if (i91Var3 != null) {
                    i91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 8:
                i91 i91Var4 = ((gk6) obj).h;
                if (i91Var4 != null) {
                    i91Var4.invalidate();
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
                if (((ww0) obj).w) {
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
            case 5:
                super.onDraw(canvas);
                u34 u34Var = (u34) obj;
                w34 w34Var = u34Var.d;
                boolean z = u34Var.c;
                if (!z) {
                    if (cw6.e0(w34Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((szc) getTag()).set.id)) && w34Var.w1 != null) {
                        canvas.drawCircle(canvas.getWidth() - pm.M(8.0f), pm.M(14.0f), pm.M(3.0f), w34Var.w1);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                if (this.a.U0) {
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ub8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 10:
                qia qiaVar = (qia) obj;
                jd0 jd0Var = qiaVar.b;
                if (jd0Var.getImageReceiver().A()) {
                    f = 1.0f - jd0Var.getImageReceiver().l1;
                }
                qiaVar.d.setAlpha(f);
                qiaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 11:
                whf whfVar = (whf) obj;
                k82 k82Var = whfVar.a0;
                if (whfVar.J) {
                    k82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    h9b.h(whfVar.b0, canvas, this.a, k82Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 12:
                super.onDraw(canvas);
                h4g h4gVar = (h4g) obj;
                i4g i4gVar = h4gVar.s;
                Object obj2 = h4gVar.h;
                if ((obj2 instanceof g5g) || (obj2 instanceof h5g)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, i4gVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), i4gVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), i4gVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, i4gVar.n);
                }
                if (h4gVar.e) {
                    i4gVar.r.setColor(ave.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pm.M(20.0f), i4gVar.r);
                    Drawable drawable = i4gVar.w;
                    drawable.setBounds(vp1.z(2, measuredWidth, drawable), vp1.y(2, measuredHeight, i4gVar.w), vp1.w(2, measuredWidth, i4gVar.w), vp1.j(2, measuredHeight, i4gVar.w));
                    i4gVar.w.draw(canvas);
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
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(240.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 11:
                if (((whf) this.L).a0.a(this, motionEvent)) {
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
            case 7:
                if (drawable != ((ug6) this.L).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public jd0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((kd0) this.L).invalidate();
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
                ((kd0) obj).invalidate();
                return;
            case 1:
            case 5:
            case 7:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                i91 i91Var = ((ej1) obj).f;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                i91 i91Var2 = ((u92) obj).f;
                if (i91Var2 != null) {
                    i91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (cm5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 6:
                i91 i91Var3 = ((qg5) obj).e;
                if (i91Var3 != null) {
                    i91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 8:
                i91 i91Var4 = ((gk6) obj).h;
                if (i91Var4 != null) {
                    i91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
