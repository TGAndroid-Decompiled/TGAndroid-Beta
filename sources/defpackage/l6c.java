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
public final class l6c extends FrameLayout implements tqb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final s6c d;

    public l6c(s6c s6cVar, Context context) {
        super(context);
        this.d = s6cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(brb.v0(brb.h5, s6cVar.J0));
        brb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        s6c s6cVar = this.d;
        boolean z2 = true;
        float G0 = s6cVar.G0(true);
        float U1 = hm.U1(owe.a(G0 / hm.N(24.0f), 0.0f, 1.0f), 0, hm.L(12.0f));
        s6cVar.w1.setTranslationY(Math.max(hm.m, G0));
        if (G0 <= hm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = s6cVar.getWindow();
            if (z) {
                v = brb.v0(brb.h5, s6cVar.J0);
            } else {
                v = brb.v(brb.v0(brb.s8, s6cVar.J0), 855638016);
            }
            if (hm.B(v) <= 0.721f) {
                z2 = false;
            }
            hm.n3(window, z2);
        }
        FrameLayout frameLayout = s6cVar.F;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - s6cVar.F.getHeight());
        int i = hm.m;
        frameLayout.setTranslationY(Math.max(s6cVar.F.getHeight() + hm.L(56.0f) + i, G0) + translationY);
        this.a.rewind();
        RectF rectF = hm.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + U1);
        this.a.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s6c s6cVar = this.d;
        npb npbVar = s6cVar.J1;
        cpb cpbVar = s6cVar.I1;
        if (cpbVar != null && npbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + cpbVar.w());
            }
            if (cpbVar.w() && npbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = npbVar.b(motionEvent);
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
        setTag(2131296353, new oz((byte) 16));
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
        s6c s6cVar = this.d;
        FrameLayout frameLayout = s6cVar.F;
        frameLayout.setTranslationY(Math.max(s6cVar.F.getHeight() + hm.L(56.0f) + hm.m, s6cVar.G0(true)) + ((-frameLayout.getTop()) - s6cVar.F.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(brb.v0(brb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
