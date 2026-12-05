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
public final class uu8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public uu8(yrc yrcVar, Context context) {
        super(context);
        this.d = yrcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[yrcVar.e.length];
        yl7 yl7Var = yrcVar.S;
        yl7Var.setBounds(0, 0, 80, 80);
        yl7 yl7Var2 = yrcVar.T;
        yl7Var2.setBounds(0, 0, 80, 80);
        rp rpVar = yrcVar.Q;
        rpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        rp rpVar2 = yrcVar.R;
        rpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        yl7Var.x = 255;
        yl7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) rpVar.b).drawColor(0, mode);
        ((Canvas) rpVar2.b).drawColor(0, mode);
        yl7Var.draw((Canvas) rpVar.b);
        yl7Var2.draw((Canvas) rpVar2.b);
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
                yrc yrcVar = (yrc) frameLayout;
                uu8 uu8Var = yrcVar.c;
                yrcVar.Q.j(-getX(), -getY(), yrcVar.getWidth() - getX(), yrcVar.getHeight() - getY());
                yrcVar.R.j(-getX(), -getY(), yrcVar.getWidth() - getX(), yrcVar.getHeight() - getY());
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[yrcVar.w].setAlpha(255);
                float M = pl.M(8.0f) + ((int) ((1.0f - yrcVar.E) * (pl.M(26.0f) - pl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[yrcVar.w]);
                float f = yrcVar.s;
                if (f > 0.0f && (i = yrcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[yrcVar.w + 1]);
                }
                float f2 = yrcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (yrcVar.P) {
                    canvas.drawText(ag6.M0(2131742833, null), getWidth() / 2, (int) ((getHeight() / 2) - ((uu8Var.getPaint().ascent() + uu8Var.getPaint().descent()) / 2.0f)), uu8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                wtc wtcVar = (wtc) frameLayout;
                brc brcVar = (brc) obj;
                brcVar.d(((View) wtcVar.getParent()).getX() + wtcVar.getX() + ((View) getParent()).getX() + getX(), ((View) wtcVar.getParent()).getY() + wtcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, pl.M(16.0f), pl.M(16.0f), brcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                yrc yrcVar = (yrc) this.d;
                rp rpVar = yrcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) rpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) yrcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) rpVar.a;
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

    public uu8(wtc wtcVar, Activity activity, brc brcVar) {
        super(activity);
        this.d = wtcVar;
        this.c = brcVar;
        this.b = new RectF();
        brcVar.a(this);
    }
}
