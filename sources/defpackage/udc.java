package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class udc extends FrameLayout implements zxb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final bec d;

    public udc(bec becVar, Context context) {
        super(context);
        this.d = becVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(gyb.u0(gyb.b5, becVar.H0));
        gyb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        bec becVar = this.d;
        boolean z2 = true;
        float B0 = becVar.B0(true);
        float X1 = bm.X1(q4f.a(B0 / bm.O(24.0f), 0.0f, 1.0f), 0, bm.M(12.0f));
        becVar.s1.setTranslationY(Math.max(bm.m, B0));
        if (B0 <= bm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = becVar.getWindow();
            if (z) {
                s = gyb.u0(gyb.b5, becVar.H0);
            } else {
                s = gyb.s(gyb.u0(gyb.m8, becVar.H0), 855638016);
            }
            if (bm.B(s) <= 0.721f) {
                z2 = false;
            }
            bm.q3(window, z2);
        }
        FrameLayout frameLayout = becVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - becVar.E.getHeight());
        int i = bm.m;
        frameLayout.setTranslationY(Math.max(becVar.E.getHeight() + bm.M(56.0f) + i, B0) + translationY);
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + X1);
        this.a.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bec becVar = this.d;
        uwb uwbVar = becVar.F1;
        jwb jwbVar = becVar.E1;
        if (jwbVar != null && uwbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + jwbVar.w());
            }
            if (jwbVar.w() && uwbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = uwbVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(2131296353, new zz((byte) 17));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        bec becVar = this.d;
        FrameLayout frameLayout = becVar.E;
        frameLayout.setTranslationY(Math.max(becVar.E.getHeight() + bm.M(56.0f) + bm.m, becVar.B0(true)) + ((-frameLayout.getTop()) - becVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(gyb.u0(gyb.b5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
