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
public final class ss8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public ss8(jpc jpcVar, Context context) {
        super(context);
        this.d = jpcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[jpcVar.e.length];
        sk7 sk7Var = jpcVar.S;
        sk7Var.setBounds(0, 0, 80, 80);
        sk7 sk7Var2 = jpcVar.T;
        sk7Var2.setBounds(0, 0, 80, 80);
        dp dpVar = jpcVar.Q;
        dpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dp dpVar2 = jpcVar.R;
        dpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        sk7Var.setAlpha(255);
        sk7Var2.setAlpha(255);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) dpVar.b).drawColor(0, mode);
        ((Canvas) dpVar2.b).drawColor(0, mode);
        sk7Var.draw((Canvas) dpVar.b);
        sk7Var2.draw((Canvas) dpVar2.b);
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
                jpc jpcVar = (jpc) frameLayout;
                ss8 ss8Var = jpcVar.c;
                jpcVar.Q.j(-getX(), -getY(), jpcVar.getWidth() - getX(), jpcVar.getHeight() - getY());
                jpcVar.R.j(-getX(), -getY(), jpcVar.getWidth() - getX(), jpcVar.getHeight() - getY());
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[jpcVar.w].setAlpha(255);
                float M = gl.M(8.0f) + ((int) ((1.0f - jpcVar.E) * (gl.M(26.0f) - gl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[jpcVar.w]);
                float f = jpcVar.s;
                if (f > 0.0f && (i = jpcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[jpcVar.w + 1]);
                }
                float f2 = jpcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (jpcVar.P) {
                    canvas.drawText(ue6.M0(2131742884, null), getWidth() / 2, (int) ((getHeight() / 2) - ((ss8Var.getPaint().ascent() + ss8Var.getPaint().descent()) / 2.0f)), ss8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                hrc hrcVar = (hrc) frameLayout;
                koc kocVar = (koc) obj;
                kocVar.d(((View) hrcVar.getParent()).getX() + hrcVar.getX() + ((View) getParent()).getX() + getX(), ((View) hrcVar.getParent()).getY() + hrcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), kocVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                jpc jpcVar = (jpc) this.d;
                dp dpVar = jpcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) dpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) jpcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) dpVar.a;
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

    public ss8(hrc hrcVar, Activity activity, koc kocVar) {
        super(activity);
        this.d = hrcVar;
        this.c = kocVar;
        this.b = new RectF();
        kocVar.a(this);
    }
}
