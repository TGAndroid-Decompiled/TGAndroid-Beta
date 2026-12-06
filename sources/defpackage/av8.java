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
public final class av8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public av8(gsc gscVar, Context context) {
        super(context);
        this.d = gscVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[gscVar.e.length];
        em7 em7Var = gscVar.S;
        em7Var.setBounds(0, 0, 80, 80);
        em7 em7Var2 = gscVar.T;
        em7Var2.setBounds(0, 0, 80, 80);
        wp wpVar = gscVar.Q;
        wpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        wp wpVar2 = gscVar.R;
        wpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        em7Var.x = 255;
        em7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) wpVar.b).drawColor(0, mode);
        ((Canvas) wpVar2.b).drawColor(0, mode);
        em7Var.draw((Canvas) wpVar.b);
        em7Var2.draw((Canvas) wpVar2.b);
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
                gsc gscVar = (gsc) frameLayout;
                av8 av8Var = gscVar.c;
                gscVar.Q.j(-getX(), -getY(), gscVar.getWidth() - getX(), gscVar.getHeight() - getY());
                gscVar.R.j(-getX(), -getY(), gscVar.getWidth() - getX(), gscVar.getHeight() - getY());
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[gscVar.w].setAlpha(255);
                float M = ul.M(8.0f) + ((int) ((1.0f - gscVar.E) * (ul.M(26.0f) - ul.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[gscVar.w]);
                float f = gscVar.s;
                if (f > 0.0f && (i = gscVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[gscVar.w + 1]);
                }
                float f2 = gscVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (gscVar.P) {
                    canvas.drawText(fg6.M0(2131742834, null), getWidth() / 2, (int) ((getHeight() / 2) - ((av8Var.getPaint().ascent() + av8Var.getPaint().descent()) / 2.0f)), av8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                duc ducVar = (duc) frameLayout;
                irc ircVar = (irc) obj;
                ircVar.d(((View) ducVar.getParent()).getX() + ducVar.getX() + ((View) getParent()).getX() + getX(), ((View) ducVar.getParent()).getY() + ducVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, ul.M(16.0f), ul.M(16.0f), ircVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                gsc gscVar = (gsc) this.d;
                wp wpVar = gscVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) wpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) gscVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) wpVar.a;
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

    public av8(duc ducVar, Activity activity, irc ircVar) {
        super(activity);
        this.d = ducVar;
        this.c = ircVar;
        this.b = new RectF();
        ircVar.a(this);
    }
}
