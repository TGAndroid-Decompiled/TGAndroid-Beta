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
public final class i49 extends TextView {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public i49(b6d b6dVar, Context context) {
        super(context);
        this.d = b6dVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[b6dVar.e.length];
        pu7 pu7Var = b6dVar.V;
        pu7Var.setBounds(0, 0, 80, 80);
        pu7 pu7Var2 = b6dVar.W;
        pu7Var2.setBounds(0, 0, 80, 80);
        fr frVar = b6dVar.T;
        frVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        fr frVar2 = b6dVar.U;
        frVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        pu7Var.x = 255;
        pu7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) frVar.b).drawColor(0, mode);
        ((Canvas) frVar2.b).drawColor(0, mode);
        pu7Var.draw((Canvas) frVar.b);
        pu7Var2.draw((Canvas) frVar2.b);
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
                b6d b6dVar = (b6d) frameLayout;
                i49 i49Var = b6dVar.c;
                b6dVar.T.j(-getX(), -getY(), b6dVar.getWidth() - getX(), b6dVar.getHeight() - getY());
                b6dVar.U.j(-getX(), -getY(), b6dVar.getWidth() - getX(), b6dVar.getHeight() - getY());
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[b6dVar.w].setAlpha(255);
                float M = cn.M(8.0f) + ((int) ((1.0f - b6dVar.H) * (cn.M(26.0f) - cn.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[b6dVar.w]);
                float f = b6dVar.s;
                if (f > 0.0f && (i = b6dVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[b6dVar.w + 1]);
                }
                float f2 = b6dVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (b6dVar.S) {
                    canvas.drawText(uo6.M0(2131742685, null), getWidth() / 2, (int) ((getHeight() / 2) - ((i49Var.getPaint().ascent() + i49Var.getPaint().descent()) / 2.0f)), i49Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                b8d b8dVar = (b8d) frameLayout;
                d5d d5dVar = (d5d) obj;
                d5dVar.d(((View) b8dVar.getParent()).getX() + b8dVar.getX() + ((View) getParent()).getX() + getX(), ((View) b8dVar.getParent()).getY() + b8dVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cn.M(16.0f), cn.M(16.0f), d5dVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                b6d b6dVar = (b6d) this.d;
                fr frVar = b6dVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) frVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) b6dVar.U.a;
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

    public i49(b8d b8dVar, Activity activity, d5d d5dVar) {
        super(activity);
        this.d = b8dVar;
        this.c = d5dVar;
        this.b = new RectF();
        d5dVar.a(this);
    }
}
