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
public final class ed4 extends id6 {
    public final cyb M;
    public final int N;
    public boolean O;
    public LinearGradient P;
    public int Q;
    public Paint R;
    public final Matrix S;
    public float T;

    public ed4(int i, cyb cybVar, Context context) {
        super(context, cybVar);
        this.S = new Matrix();
        this.M = cybVar;
        this.N = i;
        izb.X(this, i, cybVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        int i = (this.T > 0.0f ? 1 : (this.T == 0.0f ? 0 : -1));
        cyb cybVar = this.M;
        int i2 = this.N;
        if (i <= 0) {
            f = gyb.u0(i2, cybVar);
        } else {
            f = hp2.f(this.T, gyb.u0(i2, cybVar), gyb.u0(gyb.D6, cybVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int scrollY;
        if (this.T > 0.0f) {
            e();
        }
        if (this.O) {
            int i = this.N;
            cyb cybVar = this.M;
            int u0 = gyb.u0(i, cybVar);
            if (this.P == null || this.Q != u0) {
                this.Q = u0;
                this.P = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, hp2.f(0.75f, u0, gyb.u0(gyb.X5, cybVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
            }
            float M = bm.M(48.0f);
            float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 1700)) / 1100.0f);
            Matrix matrix = this.S;
            matrix.setScale(M, 1.0f);
            matrix.postTranslate(ss9.u(Math.max(1, getWidth()), M, min, -M), 0.0f);
            this.P.setLocalMatrix(matrix);
            if (this.R == null) {
                Paint paint = new Paint(1);
                this.R = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
            this.R.setShader(this.P);
            int scrollX = getScrollX();
            float f = scrollX;
            float scrollY2 = getScrollY();
            canvas.saveLayer(f, scrollY2, getWidth() + scrollX, getHeight() + scrollY, null);
            super.onDraw(canvas);
            canvas.save();
            canvas.translate(f, scrollY2);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.R);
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
