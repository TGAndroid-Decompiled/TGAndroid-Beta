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
public final class u39 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public u39(c5d c5dVar, Context context) {
        super(context);
        this.d = c5dVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[c5dVar.e.length];
        rt7 rt7Var = c5dVar.V;
        rt7Var.setBounds(0, 0, 80, 80);
        rt7 rt7Var2 = c5dVar.W;
        rt7Var2.setBounds(0, 0, 80, 80);
        fq fqVar = c5dVar.T;
        fqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        fq fqVar2 = c5dVar.U;
        fqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        rt7Var.x = 255;
        rt7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) fqVar.b).drawColor(0, mode);
        ((Canvas) fqVar2.b).drawColor(0, mode);
        rt7Var.draw((Canvas) fqVar.b);
        rt7Var2.draw((Canvas) fqVar2.b);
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
                c5d c5dVar = (c5d) frameLayout;
                u39 u39Var = c5dVar.c;
                c5dVar.T.j(-getX(), -getY(), c5dVar.getWidth() - getX(), c5dVar.getHeight() - getY());
                c5dVar.U.j(-getX(), -getY(), c5dVar.getWidth() - getX(), c5dVar.getHeight() - getY());
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[c5dVar.w].setAlpha(255);
                float M = cm.M(8.0f) + ((int) ((1.0f - c5dVar.H) * (cm.M(26.0f) - cm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[c5dVar.w]);
                float f = c5dVar.s;
                if (f > 0.0f && (i = c5dVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[c5dVar.w + 1]);
                }
                float f2 = c5dVar.H;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (c5dVar.S) {
                    canvas.drawText(on6.M0(2131742758, null), getWidth() / 2, (int) ((getHeight() / 2) - ((u39Var.getPaint().ascent() + u39Var.getPaint().descent()) / 2.0f)), u39Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                b7d b7dVar = (b7d) frameLayout;
                e4d e4dVar = (e4d) obj;
                e4dVar.d(((View) b7dVar.getParent()).getX() + b7dVar.getX() + ((View) getParent()).getX() + getX(), ((View) b7dVar.getParent()).getY() + b7dVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, cm.M(16.0f), cm.M(16.0f), e4dVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                c5d c5dVar = (c5d) this.d;
                fq fqVar = c5dVar.T;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) fqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) c5dVar.U.a;
                        } else {
                            paintArr[i5] = (Paint) fqVar.a;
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

    public u39(b7d b7dVar, Activity activity, e4d e4dVar) {
        super(activity);
        this.d = b7dVar;
        this.c = e4dVar;
        this.b = new RectF();
        e4dVar.a(this);
    }
}
