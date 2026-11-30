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
public final class i7c extends FrameLayout implements qrb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final p7c d;

    public i7c(p7c p7cVar, Context context) {
        super(context);
        this.d = p7cVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(xrb.v0(xrb.h5, p7cVar.J0));
        xrb.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int v;
        p7c p7cVar = this.d;
        boolean z2 = true;
        float G0 = p7cVar.G0(true);
        float V1 = hl.V1(xxe.a(G0 / hl.O(24.0f), 0.0f, 1.0f), 0, hl.M(12.0f));
        p7cVar.w1.setTranslationY(Math.max(hl.m, G0));
        if (G0 <= hl.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = p7cVar.getWindow();
            if (z) {
                v = xrb.v0(xrb.h5, p7cVar.J0);
            } else {
                v = xrb.v(xrb.v0(xrb.s8, p7cVar.J0), 855638016);
            }
            if (hl.B(v) <= 0.721f) {
                z2 = false;
            }
            hl.o3(window, z2);
        }
        FrameLayout frameLayout = p7cVar.F;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - p7cVar.F.getHeight());
        int i = hl.m;
        frameLayout.setTranslationY(Math.max(p7cVar.F.getHeight() + hl.M(56.0f) + i, G0) + translationY);
        this.a.rewind();
        RectF rectF = hl.P;
        rectF.set(0.0f, G0, getWidth(), getHeight() + V1);
        this.a.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p7c p7cVar = this.d;
        jqb jqbVar = p7cVar.J1;
        ypb ypbVar = p7cVar.I1;
        if (ypbVar != null && jqbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + ypbVar.w());
            }
            if (ypbVar.w() && jqbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = jqbVar.b(motionEvent);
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
        p7c p7cVar = this.d;
        FrameLayout frameLayout = p7cVar.F;
        frameLayout.setTranslationY(Math.max(p7cVar.F.getHeight() + hl.M(56.0f) + hl.m, p7cVar.G0(true)) + ((-frameLayout.getTop()) - p7cVar.F.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(xrb.v0(xrb.h5, this.d.J0));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
