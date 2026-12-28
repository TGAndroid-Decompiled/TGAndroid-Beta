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
public final class pw8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public pw8(hhf hhfVar, Context context) {
        super(context);
        this.d = hhfVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[hhfVar.e.length];
        wn7 wn7Var = hhfVar.V;
        wn7Var.setBounds(0, 0, 80, 80);
        wn7 wn7Var2 = hhfVar.W;
        wn7Var2.setBounds(0, 0, 80, 80);
        qq qqVar = hhfVar.T;
        qqVar.l(0.0f, 0.0f, 80.0f, 80.0f);
        qq qqVar2 = hhfVar.U;
        qqVar2.l(0.0f, 0.0f, 80.0f, 80.0f);
        wn7Var.x = 255;
        wn7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) qqVar.b).drawColor(0, mode);
        ((Canvas) qqVar2.b).drawColor(0, mode);
        wn7Var.draw((Canvas) qqVar.b);
        wn7Var2.draw((Canvas) qqVar2.b);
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
                hhf hhfVar = (hhf) frameLayout;
                pw8 pw8Var = hhfVar.c;
                hhfVar.T.l(-getX(), -getY(), hhfVar.getWidth() - getX(), hhfVar.getHeight() - getY());
                hhfVar.U.l(-getX(), -getY(), hhfVar.getWidth() - getX(), hhfVar.getHeight() - getY());
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[hhfVar.w].setAlpha(255);
                float M = nm.M(8.0f) + ((int) ((1.0f - hhfVar.H) * (nm.M(26.0f) - nm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[hhfVar.w]);
                float f = hhfVar.s;
                if (f > 0.0f && (i = hhfVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[hhfVar.w + 1]);
                }
                float f2 = hhfVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (hhfVar.S) {
                    canvas.drawText(ki6.M0(2131742685, null), getWidth() / 2, (int) ((getHeight() / 2) - ((pw8Var.getPaint().ascent() + pw8Var.getPaint().descent()) / 2.0f)), pw8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                gjf gjfVar = (gjf) frameLayout;
                jgf jgfVar = (jgf) obj;
                jgfVar.d(((View) gjfVar.getParent()).getX() + gjfVar.getX() + ((View) getParent()).getX() + getX(), ((View) gjfVar.getParent()).getY() + gjfVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, nm.M(16.0f), nm.M(16.0f), jgfVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                hhf hhfVar = (hhf) this.d;
                qq qqVar = hhfVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) qqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) hhfVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) qqVar.a;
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

    public pw8(gjf gjfVar, Activity activity, jgf jgfVar) {
        super(activity);
        this.d = gjfVar;
        this.c = jgfVar;
        this.b = new RectF();
        jgfVar.a(this);
    }
}
