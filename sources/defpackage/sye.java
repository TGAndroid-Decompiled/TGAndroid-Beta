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
public final class sye extends FrameLayout implements tie {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final yye d;

    public sye(yye yyeVar, Context context) {
        super(context);
        this.d = yyeVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(aje.u0(aje.b5, yyeVar.K0));
        aje.m(paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int s;
        yye yyeVar = this.d;
        boolean z2 = true;
        float C0 = yyeVar.C0(true);
        float Y1 = nm.Y1(trh.a(C0 / nm.O(24.0f), 0.0f, 1.0f), 0, nm.M(12.0f));
        yyeVar.v1.setTranslationY(Math.max(nm.m, C0));
        if (C0 <= nm.m / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            Window window = yyeVar.getWindow();
            if (z) {
                s = aje.u0(aje.b5, yyeVar.K0);
            } else {
                s = aje.s(aje.u0(aje.m8, yyeVar.K0), 855638016);
            }
            if (nm.B(s) <= 0.721f) {
                z2 = false;
            }
            nm.s3(window, z2);
        }
        FrameLayout frameLayout = yyeVar.H;
        float translationY = getTranslationY() + ((-frameLayout.getTop()) - yyeVar.H.getHeight());
        int i = nm.m;
        frameLayout.setTranslationY(Math.max(yyeVar.H.getHeight() + nm.M(56.0f) + i, C0) + translationY);
        this.a.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, C0, getWidth(), getHeight() + Y1);
        this.a.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yye yyeVar = this.d;
        nhe nheVar = yyeVar.I1;
        che cheVar = yyeVar.H1;
        if (cheVar != null && nheVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + cheVar.w());
            }
            if (cheVar.w() && nheVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = nheVar.b(motionEvent);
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
        setTag(2131296353, new o00((byte) 17));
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
        yye yyeVar = this.d;
        FrameLayout frameLayout = yyeVar.H;
        frameLayout.setTranslationY(Math.max(yyeVar.H.getHeight() + nm.M(56.0f) + nm.m, yyeVar.C0(true)) + ((-frameLayout.getTop()) - yyeVar.H.getHeight()) + f);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(aje.u0(aje.b5, this.d.K0));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
