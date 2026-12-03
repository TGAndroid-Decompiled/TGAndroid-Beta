package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class kt8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public kt8(jqc jqcVar, Context context) {
        super(context);
        this.d = jqcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[jqcVar.e.length];
        ml7 ml7Var = jqcVar.S;
        ml7Var.setBounds(0, 0, 80, 80);
        ml7 ml7Var2 = jqcVar.T;
        ml7Var2.setBounds(0, 0, 80, 80);
        qp qpVar = jqcVar.Q;
        qpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        qp qpVar2 = jqcVar.R;
        qpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        ml7Var.t = 255;
        ml7Var2.t = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) qpVar.b).drawColor(0, mode);
        ((Canvas) qpVar2.b).drawColor(0, mode);
        ml7Var.draw((Canvas) qpVar.b);
        ml7Var2.draw((Canvas) qpVar2.b);
        paint.setColor(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        FrameLayout frameLayout = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Paint paint = (Paint) obj2;
                jqc jqcVar = (jqc) frameLayout;
                kt8 kt8Var = jqcVar.c;
                jqcVar.Q.j(-getX(), -getY(), jqcVar.getWidth() - getX(), jqcVar.getHeight() - getY());
                jqcVar.R.j(-getX(), -getY(), jqcVar.getWidth() - getX(), jqcVar.getHeight() - getY());
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[jqcVar.w].setAlpha(255);
                float M = ol.M(8.0f) + ((int) ((1.0f - jqcVar.E) * (ol.M(26.0f) - ol.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[jqcVar.w]);
                float f = jqcVar.s;
                if (f > 0.0f && (i = jqcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[jqcVar.w + 1]);
                }
                float f2 = jqcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (jqcVar.P) {
                    canvas.drawText(of6.M0(2131742878, null), getWidth() / 2, (int) ((getHeight() / 2) - ((kt8Var.getPaint().ascent() + kt8Var.getPaint().descent()) / 2.0f)), kt8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                gsc gscVar = (gsc) frameLayout;
                lpc lpcVar = (lpc) obj;
                lpcVar.d(((View) gscVar.getParent()).getX() + gscVar.getX() + ((View) getParent()).getX() + getX(), ((View) gscVar.getParent()).getY() + gscVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, ol.M(16.0f), ol.M(16.0f), lpcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                jqc jqcVar = (jqc) this.d;
                qp qpVar = jqcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) qpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) jqcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) qpVar.a;
                        }
                        i5++;
                    } else {
                        return;
                    }
                }
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    public kt8(gsc gscVar, Activity activity, lpc lpcVar) {
        super(activity);
        this.d = gscVar;
        this.c = lpcVar;
        this.b = new RectF();
        lpcVar.a(this);
    }
}
