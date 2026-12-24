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
public final class h59 extends TextView {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public h59(l7d l7dVar, Context context) {
        super(context);
        this.d = l7dVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[l7dVar.e.length];
        dv7 dv7Var = l7dVar.V;
        dv7Var.setBounds(0, 0, 80, 80);
        dv7 dv7Var2 = l7dVar.W;
        dv7Var2.setBounds(0, 0, 80, 80);
        fr frVar = l7dVar.T;
        frVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        fr frVar2 = l7dVar.U;
        frVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        dv7Var.x = 255;
        dv7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) frVar.b).drawColor(0, mode);
        ((Canvas) frVar2.b).drawColor(0, mode);
        dv7Var.draw((Canvas) frVar.b);
        dv7Var2.draw((Canvas) frVar2.b);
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
                l7d l7dVar = (l7d) frameLayout;
                h59 h59Var = l7dVar.c;
                l7dVar.T.j(-getX(), -getY(), l7dVar.getWidth() - getX(), l7dVar.getHeight() - getY());
                l7dVar.U.j(-getX(), -getY(), l7dVar.getWidth() - getX(), l7dVar.getHeight() - getY());
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[l7dVar.w].setAlpha(255);
                float M = cn.M(8.0f) + ((int) ((1.0f - l7dVar.H) * (cn.M(26.0f) - cn.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[l7dVar.w]);
                float f = l7dVar.s;
                if (f > 0.0f && (i = l7dVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[l7dVar.w + 1]);
                }
                float f2 = l7dVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (l7dVar.S) {
                    canvas.drawText(xo6.M0(2131742682, null), getWidth() / 2, (int) ((getHeight() / 2) - ((h59Var.getPaint().ascent() + h59Var.getPaint().descent()) / 2.0f)), h59Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                n9d n9dVar = (n9d) frameLayout;
                o6d o6dVar = (o6d) obj;
                o6dVar.d(((View) n9dVar.getParent()).getX() + n9dVar.getX() + ((View) getParent()).getX() + getX(), ((View) n9dVar.getParent()).getY() + n9dVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), o6dVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                l7d l7dVar = (l7d) this.d;
                fr frVar = l7dVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) frVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) l7dVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) frVar.a;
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

    public h59(n9d n9dVar, Activity activity, o6d o6dVar) {
        super(activity);
        this.d = n9dVar;
        this.c = o6dVar;
        this.b = new RectF();
        o6dVar.a(this);
    }
}
