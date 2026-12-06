package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class pc0 extends gf0 {
    public final byte H;
    public final Object I;

    public pc0(uw0 uw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = uw0Var;
        this.a = new am(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.H) {
            case 6:
                return new am(this, this, (byte) 4);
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
                ((qc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                e91 e91Var = ((nj1) obj).h;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                e91 e91Var2 = ((za2) obj).f;
                if (e91Var2 != null) {
                    e91Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!an5.b(this)) {
                    super.invalidate();
                    ((c14) obj).f();
                    return;
                }
                return;
            case 5:
                e91 e91Var3 = ((gh5) obj).e;
                if (e91Var3 != null) {
                    e91Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                e91 e91Var4 = ((uk6) obj).h;
                if (e91Var4 != null) {
                    e91Var4.invalidate();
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
                if (((uw0) obj).w) {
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
                    RectF rectF = ul.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ad8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                hma hmaVar = (hma) obj;
                pc0 pc0Var = hmaVar.b;
                if (pc0Var.getImageReceiver().B()) {
                    f = 1.0f - pc0Var.getImageReceiver().i1;
                }
                hmaVar.d.setAlpha(f);
                hmaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                ric ricVar = (ric) obj;
                t92 t92Var = ricVar.U;
                if (ricVar.G) {
                    t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    meb.h(ricVar.V, canvas, this.a, t92Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                m3d m3dVar = (m3d) obj;
                n3d n3dVar = m3dVar.s;
                Object obj2 = m3dVar.h;
                if ((obj2 instanceof k4d) || (obj2 instanceof l4d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, n3dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), n3dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), n3dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, n3dVar.n);
                }
                if (m3dVar.e) {
                    n3dVar.r.setColor(svb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, ul.M(20.0f), n3dVar.r);
                    Drawable drawable = n3dVar.w;
                    drawable.setBounds(iq1.A(2, measuredWidth, drawable), iq1.z(2, measuredHeight, n3dVar.w), iq1.x(2, measuredWidth, n3dVar.w), iq1.k(2, measuredHeight, n3dVar.w));
                    n3dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(240.0f), 1073741824));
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
                if (((ric) this.I).U.a(this, motionEvent)) {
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
                if (drawable != ((kh6) this.I).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public pc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((qc0) this.I).invalidate();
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
                ((qc0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                e91 e91Var = ((nj1) obj).h;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                e91 e91Var2 = ((za2) obj).f;
                if (e91Var2 != null) {
                    e91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (an5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                e91 e91Var3 = ((gh5) obj).e;
                if (e91Var3 != null) {
                    e91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                e91 e91Var4 = ((uk6) obj).h;
                if (e91Var4 != null) {
                    e91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
