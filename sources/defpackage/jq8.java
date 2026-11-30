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
public final class jq8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public jq8(ymc ymcVar, Context context) {
        super(context);
        this.d = ymcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[ymcVar.e.length];
        pi7 pi7Var = ymcVar.S;
        pi7Var.setBounds(0, 0, 80, 80);
        pi7 pi7Var2 = ymcVar.T;
        pi7Var2.setBounds(0, 0, 80, 80);
        ep epVar = ymcVar.Q;
        epVar.i(0.0f, 0.0f, 80.0f, 80.0f);
        ep epVar2 = ymcVar.R;
        epVar2.i(0.0f, 0.0f, 80.0f, 80.0f);
        pi7Var.setAlpha(255);
        pi7Var2.setAlpha(255);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) epVar.b).drawColor(0, mode);
        ((Canvas) epVar2.b).drawColor(0, mode);
        pi7Var.draw((Canvas) epVar.b);
        pi7Var2.draw((Canvas) epVar2.b);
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
                ymc ymcVar = (ymc) frameLayout;
                jq8 jq8Var = ymcVar.c;
                ymcVar.Q.i(-getX(), -getY(), ymcVar.getWidth() - getX(), ymcVar.getHeight() - getY());
                ymcVar.R.i(-getX(), -getY(), ymcVar.getWidth() - getX(), ymcVar.getHeight() - getY());
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[ymcVar.w].setAlpha(255);
                float M = gl.M(8.0f) + ((int) ((1.0f - ymcVar.E) * (gl.M(26.0f) - gl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[ymcVar.w]);
                float f = ymcVar.s;
                if (f > 0.0f && (i = ymcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[ymcVar.w + 1]);
                }
                float f2 = ymcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (ymcVar.P) {
                    canvas.drawText(sc6.M0(2131742884, null), getWidth() / 2, (int) ((getHeight() / 2) - ((jq8Var.getPaint().ascent() + jq8Var.getPaint().descent()) / 2.0f)), jq8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                xoc xocVar = (xoc) frameLayout;
                bmc bmcVar = (bmc) obj;
                bmcVar.d(((View) xocVar.getParent()).getX() + xocVar.getX() + ((View) getParent()).getX() + getX(), ((View) xocVar.getParent()).getY() + xocVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), bmcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                ymc ymcVar = (ymc) this.d;
                ep epVar = ymcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) epVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) ymcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) epVar.a;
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

    public jq8(xoc xocVar, Activity activity, bmc bmcVar) {
        super(activity);
        this.d = xocVar;
        this.c = bmcVar;
        this.b = new RectF();
        bmcVar.a(this);
    }
}
