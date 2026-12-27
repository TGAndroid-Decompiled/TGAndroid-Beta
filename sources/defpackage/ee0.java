package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ee0 extends vg0 {
    public final byte K;
    public final Object L;

    public ee0(hy0 hy0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = hy0Var;
        this.a = new gn(this, this, (byte) 1);
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new gn(this, this, (byte) 3);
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
                ((fe0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate();
                return;
            case 2:
                ya1 ya1Var = ((fl1) obj).f;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                super.invalidate();
                return;
            case 3:
                ya1 ya1Var2 = ((cd2) obj).f;
                if (ya1Var2 != null) {
                    ya1Var2.invalidate();
                }
                super.invalidate();
                return;
            case 4:
                if (!tu5.b(this)) {
                    super.invalidate();
                    ((r54) obj).f();
                    return;
                }
                return;
            case 5:
                ya1 ya1Var3 = ((ap5) obj).e;
                if (ya1Var3 != null) {
                    ya1Var3.invalidate();
                }
                super.invalidate();
                return;
            case 7:
                ya1 ya1Var4 = ((jt6) obj).h;
                if (ya1Var4 != null) {
                    ya1Var4.invalidate();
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
                if (((hy0) obj).w) {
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
                    RectF rectF = an.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((cn8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                return;
            case 9:
                rxa rxaVar = (rxa) obj;
                ee0 ee0Var = rxaVar.b;
                if (ee0Var.getImageReceiver().A()) {
                    f = 1.0f - ee0Var.getImageReceiver().l1;
                }
                rxaVar.d.setAlpha(f);
                rxaVar.a.setAlpha(f);
                super.onDraw(canvas);
                return;
            case 10:
                jfe jfeVar = (jfe) obj;
                rb2 rb2Var = jfeVar.a0;
                if (jfeVar.J) {
                    rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    dqb.h(jfeVar.b0, canvas, this.a, rb2Var);
                    return;
                }
                super.onDraw(canvas);
                return;
            case 11:
                super.onDraw(canvas);
                i2f i2fVar = (i2f) obj;
                j2f j2fVar = i2fVar.s;
                Object obj2 = i2fVar.h;
                if ((obj2 instanceof g3f) || (obj2 instanceof h3f)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, j2fVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), j2fVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), j2fVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, j2fVar.n);
                }
                if (i2fVar.e) {
                    j2fVar.r.setColor(ord.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, an.M(20.0f), j2fVar.r);
                    Drawable drawable = j2fVar.w;
                    drawable.setBounds(xr1.z(2, measuredWidth, drawable), xr1.y(2, measuredHeight, j2fVar.w), xr1.w(2, measuredWidth, j2fVar.w), xr1.j(2, measuredHeight, j2fVar.w));
                    j2fVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(240.0f), 1073741824));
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
                if (((jfe) this.L).a0.a(this, motionEvent)) {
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
                if (drawable != ((wp6) this.L).n && !super.verifyDrawable(drawable)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public ee0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((fe0) this.L).invalidate();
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
                ((fe0) obj).invalidate();
                return;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                return;
            case 2:
                ya1 ya1Var = ((fl1) obj).f;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 3:
                ya1 ya1Var2 = ((cd2) obj).f;
                if (ya1Var2 != null) {
                    ya1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 4:
                if (tu5.b(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 5:
                ya1 ya1Var3 = ((ap5) obj).e;
                if (ya1Var3 != null) {
                    ya1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 7:
                ya1 ya1Var4 = ((jt6) obj).h;
                if (ya1Var4 != null) {
                    ya1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }
}
