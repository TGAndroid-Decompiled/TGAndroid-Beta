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
public final class ooc extends FrameLayout implements e8c {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final voc d;

    public ooc(voc vocVar, Context context) {
        super(context);
        this.d = vocVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(l8c.u0(l8c.b5, vocVar.K0));
        l8c.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        voc vocVar = this.d;
        boolean z2 = true;
        float C0 = vocVar.C0(true);
        float Y1 = cn.Y1(qhf.a(C0 / cn.O(24.0f), 0.0f, 1.0f), 0, cn.M(12.0f));
        vocVar.v1.setTranslationY(Math.max(cn.m, C0));
        if (C0 <= cn.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = vocVar.getWindow();
            if (z) {
                s = l8c.u0(l8c.b5, vocVar.K0);
            } else {
                s = l8c.s(l8c.u0(l8c.m8, vocVar.K0), 855638016);
            }
            if (cn.B(s) <= 0.721f) {
                z2 = false;
            }
            cn.r3(window, z2);
        }
        FrameLayout frameLayout = vocVar.H;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - vocVar.H.getHeight());
        int i = cn.m;
        frameLayout.setTranslationY(Math.max(vocVar.H.getHeight() + cn.M(56.0f) + i, C0) + translationY);
        this.a.rewind();
        RectF rectF = cn.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        voc vocVar = this.d;
        x6c x6cVar = vocVar.I1;
        m6c m6cVar = vocVar.H1;
        if (m6cVar != null && x6cVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + m6cVar.w());
            }
            if (m6cVar.w() && x6cVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = x6cVar.b(motionEvent);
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
        setTag(2131296353, new f10((byte) 16));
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
        voc vocVar = this.d;
        FrameLayout frameLayout = vocVar.H;
        frameLayout.setTranslationY(Math.max(vocVar.H.getHeight() + cn.M(56.0f) + cn.m, vocVar.C0(true)) + ((-frameLayout.getTop()) - vocVar.H.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(l8c.u0(l8c.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
