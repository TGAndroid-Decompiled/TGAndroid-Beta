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
public final class sg4 extends mi6 {
    public final f6c P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public sg4(int i, f6c f6cVar, Context context) {
        super(context, f6cVar);
        this.V = new Matrix();
        this.P = f6cVar;
        this.Q = i;
        m7c.X(this, i, f6cVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void e() {
        int f;
        int i = (this.W > 0.0f ? 1 : (this.W == 0.0f ? 0 : -1));
        f6c f6cVar = this.P;
        int i2 = this.Q;
        if (i <= 0) {
            f = j6c.u0(i2, f6cVar);
        } else {
            f = lq2.f(this.W, j6c.u0(i2, f6cVar), j6c.u0(j6c.D6, f6cVar));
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
            e();
        }
        if (this.R) {
            int i = this.Q;
            f6c f6cVar = this.P;
            int u0 = j6c.u0(i, f6cVar);
            if (this.S == null || this.T != u0) {
                this.T = u0;
                this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, lq2.f(0.75f, u0, j6c.u0(j6c.X5, f6cVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
            }
            float M = cm.M(48.0f);
            float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() % 1700)) / 1100.0f);
            Matrix matrix = this.V;
            matrix.setScale(M, 1.0f);
            matrix.postTranslate(cyb.e(Math.max(1, getWidth()), M, min, -M), 0.0f);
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
