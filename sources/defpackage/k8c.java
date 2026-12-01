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
public final class k8c extends FrameLayout implements ssb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final r8c d;

    public k8c(r8c r8cVar, Context context) {
        super(context);
        this.d = r8cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(zsb.v0(zsb.h5, r8cVar.H0));
        zsb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        r8c r8cVar = this.d;
        boolean z2 = true;
        float A0 = r8cVar.A0(true);
        float V1 = gl.V1(xye.a(A0 / gl.O(24.0f), 0.0f, 1.0f), 0, gl.M(12.0f));
        r8cVar.s1.setTranslationY(Math.max(gl.m, A0));
        if (A0 <= gl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = r8cVar.getWindow();
            if (z) {
                v = zsb.v0(zsb.h5, r8cVar.H0);
            } else {
                v = zsb.v(zsb.v0(zsb.s8, r8cVar.H0), 855638016);
            }
            if (gl.B(v) <= 0.721f) {
                z2 = false;
            }
            gl.o3(window, z2);
        }
        FrameLayout frameLayout = r8cVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - r8cVar.E.getHeight());
        int i = gl.m;
        frameLayout.setTranslationY(Math.max(r8cVar.E.getHeight() + gl.M(56.0f) + i, A0) + translationY);
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        r8c r8cVar = this.d;
        mrb mrbVar = r8cVar.F1;
        brb brbVar = r8cVar.E1;
        if (brbVar != null && mrbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + brbVar.w());
            }
            if (brbVar.w() && mrbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = mrbVar.b(motionEvent);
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
        setTag(2131296353, new az((byte) 17));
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
        r8c r8cVar = this.d;
        FrameLayout frameLayout = r8cVar.E;
        frameLayout.setTranslationY(Math.max(r8cVar.E.getHeight() + gl.M(56.0f) + gl.m, r8cVar.A0(true)) + ((-frameLayout.getTop()) - r8cVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(zsb.v0(zsb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
