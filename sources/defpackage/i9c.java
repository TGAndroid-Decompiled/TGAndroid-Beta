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
public final class i9c extends FrameLayout implements ptb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final p9c d;

    public i9c(p9c p9cVar, Context context) {
        super(context);
        this.d = p9cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(xtb.v0(xtb.h5, p9cVar.H0));
        xtb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        p9c p9cVar = this.d;
        boolean z2 = true;
        float A0 = p9cVar.A0(true);
        float V1 = ol.V1(zze.a(A0 / ol.O(24.0f), 0.0f, 1.0f), 0, ol.M(12.0f));
        p9cVar.s1.setTranslationY(Math.max(ol.m, A0));
        if (A0 <= ol.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = p9cVar.getWindow();
            if (z) {
                v = xtb.v0(xtb.h5, p9cVar.H0);
            } else {
                v = xtb.v(xtb.v0(xtb.s8, p9cVar.H0), 855638016);
            }
            if (ol.B(v) <= 0.721f) {
                z2 = false;
            }
            ol.o3(window, z2);
        }
        FrameLayout frameLayout = p9cVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - p9cVar.E.getHeight());
        int i = ol.m;
        frameLayout.setTranslationY(Math.max(p9cVar.E.getHeight() + ol.M(56.0f) + i, A0) + translationY);
        this.a.rewind();
        RectF rectF = ol.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p9c p9cVar = this.d;
        ksb ksbVar = p9cVar.F1;
        zrb zrbVar = p9cVar.E1;
        if (zrbVar != null && ksbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + zrbVar.w());
            }
            if (zrbVar.w() && ksbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = ksbVar.b(motionEvent);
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
        setTag(2131296353, new nz((byte) 17));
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
        p9c p9cVar = this.d;
        FrameLayout frameLayout = p9cVar.E;
        frameLayout.setTranslationY(Math.max(p9cVar.E.getHeight() + ol.M(56.0f) + ol.m, p9cVar.A0(true)) + ((-frameLayout.getTop()) - p9cVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(xtb.v0(xtb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
