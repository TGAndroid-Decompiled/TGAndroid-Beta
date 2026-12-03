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
public final class h9c extends FrameLayout implements otb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final o9c d;

    public h9c(o9c o9cVar, Context context) {
        super(context);
        this.d = o9cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(wtb.v0(wtb.h5, o9cVar.H0));
        wtb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        o9c o9cVar = this.d;
        boolean z2 = true;
        float A0 = o9cVar.A0(true);
        float V1 = ol.V1(yze.a(A0 / ol.O(24.0f), 0.0f, 1.0f), 0, ol.M(12.0f));
        o9cVar.s1.setTranslationY(Math.max(ol.m, A0));
        if (A0 <= ol.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = o9cVar.getWindow();
            if (z) {
                v = wtb.v0(wtb.h5, o9cVar.H0);
            } else {
                v = wtb.v(wtb.v0(wtb.s8, o9cVar.H0), 855638016);
            }
            if (ol.B(v) <= 0.721f) {
                z2 = false;
            }
            ol.o3(window, z2);
        }
        FrameLayout frameLayout = o9cVar.E;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - o9cVar.E.getHeight());
        int i = ol.m;
        frameLayout.setTranslationY(Math.max(o9cVar.E.getHeight() + ol.M(56.0f) + i, A0) + translationY);
        this.a.rewind();
        RectF rectF = ol.P;
        rectF.set(0.0f, A0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o9c o9cVar = this.d;
        jsb jsbVar = o9cVar.F1;
        yrb yrbVar = o9cVar.E1;
        if (yrbVar != null && jsbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + yrbVar.w());
            }
            if (yrbVar.w() && jsbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jsbVar.b(motionEvent);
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
        o9c o9cVar = this.d;
        FrameLayout frameLayout = o9cVar.E;
        frameLayout.setTranslationY(Math.max(o9cVar.E.getHeight() + ol.M(56.0f) + ol.m, o9cVar.A0(true)) + ((-frameLayout.getTop()) - o9cVar.E.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(wtb.v0(wtb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
