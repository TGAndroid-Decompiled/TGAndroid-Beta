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
public final class qy8 extends TextView {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public qy8(byc bycVar, Context context) {
        super(context);
        this.d = bycVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[bycVar.e.length];
        cp7 cp7Var = bycVar.S;
        cp7Var.setBounds(0, 0, 80, 80);
        cp7 cp7Var2 = bycVar.T;
        cp7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = bycVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = bycVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        cp7Var.x = 255;
        cp7Var2.x = 255;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) eqVar.b).drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        cp7Var.draw((Canvas) eqVar.b);
        cp7Var2.draw((Canvas) eqVar2.b);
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
                byc bycVar = (byc) frameLayout;
                qy8 qy8Var = bycVar.c;
                bycVar.Q.j(-getX(), -getY(), bycVar.getWidth() - getX(), bycVar.getHeight() - getY());
                bycVar.R.j(-getX(), -getY(), bycVar.getWidth() - getX(), bycVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[bycVar.w].setAlpha(255);
                float M = bm.M(8.0f) + ((int) ((1.0f - bycVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[bycVar.w]);
                float f = bycVar.s;
                if (f > 0.0f && (i = bycVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[bycVar.w + 1]);
                }
                float f2 = bycVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (bycVar.P) {
                    canvas.drawText(wi6.M0(2131742713, null), getWidth() / 2, (int) ((getHeight() / 2) - ((qy8Var.getPaint().ascent() + qy8Var.getPaint().descent()) / 2.0f)), qy8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                zzc zzcVar = (zzc) frameLayout;
                dxc dxcVar = (dxc) obj;
                dxcVar.d(((View) zzcVar.getParent()).getX() + zzcVar.getX() + ((View) getParent()).getX() + getX(), ((View) zzcVar.getParent()).getY() + zzcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), dxcVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                byc bycVar = (byc) this.d;
                eq eqVar = bycVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) eqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) bycVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) eqVar.a;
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

    public qy8(zzc zzcVar, Activity activity, dxc dxcVar) {
        super(activity);
        this.d = zzcVar;
        this.c = dxcVar;
        this.b = new RectF();
        dxcVar.a(this);
    }
}
