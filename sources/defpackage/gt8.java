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
public final class gt8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public gt8(itf itfVar, Context context) {
        super(context);
        this.d = itfVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[itfVar.e.length];
        vk7 vk7Var = itfVar.V;
        vk7Var.setBounds(0, 0, 80, 80);
        vk7 vk7Var2 = itfVar.W;
        vk7Var2.setBounds(0, 0, 80, 80);
        sq sqVar = itfVar.T;
        sqVar.m(0.0f, 0.0f, 80.0f, 80.0f);
        sq sqVar2 = itfVar.U;
        sqVar2.m(0.0f, 0.0f, 80.0f, 80.0f);
        vk7Var.x = 255;
        vk7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) sqVar.b).drawColor(0, mode);
        ((Canvas) sqVar2.b).drawColor(0, mode);
        vk7Var.draw((Canvas) sqVar.b);
        vk7Var2.draw((Canvas) sqVar2.b);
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
                itf itfVar = (itf) frameLayout;
                gt8 gt8Var = itfVar.c;
                itfVar.T.m(-getX(), -getY(), itfVar.getWidth() - getX(), itfVar.getHeight() - getY());
                itfVar.U.m(-getX(), -getY(), itfVar.getWidth() - getX(), itfVar.getHeight() - getY());
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[itfVar.w].setAlpha(255);
                float M = pm.M(8.0f) + ((int) ((1.0f - itfVar.H) * (pm.M(26.0f) - pm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[itfVar.w]);
                float f = itfVar.s;
                if (f > 0.0f && (i = itfVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[itfVar.w + 1]);
                }
                float f2 = itfVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (itfVar.S) {
                    canvas.drawText(rf6.M0(2131742648, null), getWidth() / 2, (int) ((getHeight() / 2) - ((gt8Var.getPaint().ascent() + gt8Var.getPaint().descent()) / 2.0f)), gt8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                evf evfVar = (evf) frameLayout;
                ksf ksfVar = (ksf) obj;
                ksfVar.d(((View) evfVar.getParent()).getX() + evfVar.getX() + ((View) getParent()).getX() + getX(), ((View) evfVar.getParent()).getY() + evfVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, pm.M(16.0f), pm.M(16.0f), ksfVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                itf itfVar = (itf) this.d;
                sq sqVar = itfVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) sqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) itfVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) sqVar.a;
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

    public gt8(evf evfVar, Activity activity, ksf ksfVar) {
        super(activity);
        this.d = evfVar;
        this.c = ksfVar;
        this.b = new RectF();
        ksfVar.a(this);
    }
}
