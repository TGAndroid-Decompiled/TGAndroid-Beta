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
public final class fw8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public fw8(ysc yscVar, Context context) {
        super(context);
        this.d = yscVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[yscVar.e.length];
        kn7 kn7Var = yscVar.S;
        kn7Var.setBounds(0, 0, 80, 80);
        kn7 kn7Var2 = yscVar.T;
        kn7Var2.setBounds(0, 0, 80, 80);
        dq dqVar = yscVar.Q;
        dqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dq dqVar2 = yscVar.R;
        dqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        kn7Var.x = 255;
        kn7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) dqVar.b).drawColor(0, mode);
        ((Canvas) dqVar2.b).drawColor(0, mode);
        kn7Var.draw((Canvas) dqVar.b);
        kn7Var2.draw((Canvas) dqVar2.b);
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
                ysc yscVar = (ysc) frameLayout;
                fw8 fw8Var = yscVar.c;
                yscVar.Q.j(-getX(), -getY(), yscVar.getWidth() - getX(), yscVar.getHeight() - getY());
                yscVar.R.j(-getX(), -getY(), yscVar.getWidth() - getX(), yscVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[yscVar.w].setAlpha(255);
                float M = bm.M(8.0f) + ((int) ((1.0f - yscVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[yscVar.w]);
                float f = yscVar.s;
                if (f > 0.0f && (i = yscVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[yscVar.w + 1]);
                }
                float f2 = yscVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (yscVar.P) {
                    canvas.drawText(kh6.M0(2131742825, null), getWidth() / 2, (int) ((getHeight() / 2) - ((fw8Var.getPaint().ascent() + fw8Var.getPaint().descent()) / 2.0f)), fw8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                vuc vucVar = (vuc) frameLayout;
                bsc bscVar = (bsc) obj;
                bscVar.d(((View) vucVar.getParent()).getX() + vucVar.getX() + ((View) getParent()).getX() + getX(), ((View) vucVar.getParent()).getY() + vucVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), bscVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                ysc yscVar = (ysc) this.d;
                dq dqVar = yscVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) dqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) yscVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) dqVar.a;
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

    public fw8(vuc vucVar, Activity activity, bsc bscVar) {
        super(activity);
        this.d = vucVar;
        this.c = bscVar;
        this.b = new RectF();
        bscVar.a(this);
    }
}
