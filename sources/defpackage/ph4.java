package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
public final class ph4 extends pj6 {
    public final krd P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public ph4(int i, krd krdVar, Context context) {
        super(context, krdVar);
        this.V = new Matrix();
        this.P = krdVar;
        this.Q = i;
        qsd.X(this, i, krdVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        int i = (this.W > 0.0f ? 1 : (this.W == 0.0f ? 0 : -1));
        krd krdVar = this.P;
        int i2 = this.Q;
        if (i <= 0) {
            f = ord.u0(i2, krdVar);
        } else {
            f = gr2.f(this.W, ord.u0(i2, krdVar), ord.u0(ord.D6, krdVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int scrollY;
        if (this.W > 0.0f) {
            f();
        }
        if (this.R) {
            int i = this.Q;
            krd krdVar = this.P;
            int u0 = ord.u0(i, krdVar);
            if (this.S == null || this.T != u0) {
                this.T = u0;
                this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, gr2.f(0.75f, u0, ord.u0(ord.X5, krdVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
            }
            float M = an.M(48.0f);
            float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 1700)) / 1100.0f);
            Matrix matrix = this.V;
            matrix.setScale(M, 1.0f);
            matrix.postTranslate(ayb.f(Math.max(1, getWidth()), M, min, -M), 0.0f);
            this.S.setLocalMatrix(matrix);
            if (this.U == null) {
                Paint paint = new Paint(1);
                this.U = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.U.setShader(this.S);
            int scrollX = getScrollX();
            float f = scrollX;
            float scrollY2 = getScrollY();
            canvas.saveLayer(f, scrollY2, getWidth() + scrollX, getHeight() + scrollY, null);
            super.onDraw(canvas);
            canvas.save();
            canvas.translate(f, scrollY2);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
            canvas.restore();
            canvas.restore();
            postInvalidateOnAnimation();
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((getVisibility() != 0 || getAlpha() < 0.5f) && motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY()) != null && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }
}
