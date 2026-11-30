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
public final class b6c extends FrameLayout implements hqb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final i6c d;

    public b6c(i6c i6cVar, Context context) {
        super(context);
        this.d = i6cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(pqb.v0(pqb.h5, i6cVar.J0));
        pqb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        i6c i6cVar = this.d;
        boolean z2 = true;
        float G0 = i6cVar.G0(true);
        float V1 = gl.V1(bwe.a(G0 / gl.O(24.0f), 0.0f, 1.0f), 0, gl.M(12.0f));
        i6cVar.w1.setTranslationY(Math.max(gl.m, G0));
        if (G0 <= gl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = i6cVar.getWindow();
            if (z) {
                v = pqb.v0(pqb.h5, i6cVar.J0);
            } else {
                v = pqb.v(pqb.v0(pqb.s8, i6cVar.J0), 855638016);
            }
            if (gl.B(v) <= 0.721f) {
                z2 = false;
            }
            gl.o3(window, z2);
        }
        FrameLayout frameLayout = i6cVar.F;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - i6cVar.F.getHeight());
        int i = gl.m;
        frameLayout.setTranslationY(Math.max(i6cVar.F.getHeight() + gl.M(56.0f) + i, G0) + translationY);
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i6c i6cVar = this.d;
        bpb bpbVar = i6cVar.J1;
        qob qobVar = i6cVar.I1;
        if (qobVar != null && bpbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + qobVar.w());
            }
            if (qobVar.w() && bpbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = bpbVar.b(motionEvent);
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
        setTag(2131296353, new oy((byte) 16));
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
        i6c i6cVar = this.d;
        FrameLayout frameLayout = i6cVar.F;
        frameLayout.setTranslationY(Math.max(i6cVar.F.getHeight() + gl.M(56.0f) + gl.m, i6cVar.G0(true)) + ((-frameLayout.getTop()) - i6cVar.F.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(pqb.v0(pqb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
