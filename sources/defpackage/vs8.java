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
public final class vs8 extends TextView {
    public final byte a = 1;
    public final Object b;
    public final Object c;
    public final FrameLayout d;

    public vs8(mpc mpcVar, Context context) {
        super(context);
        this.d = mpcVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[mpcVar.e.length];
        tk7 tk7Var = mpcVar.S;
        tk7Var.setBounds(0, 0, 80, 80);
        tk7 tk7Var2 = mpcVar.T;
        tk7Var2.setBounds(0, 0, 80, 80);
        dp dpVar = mpcVar.Q;
        dpVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dp dpVar2 = mpcVar.R;
        dpVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        tk7Var.setAlpha(255);
        tk7Var2.setAlpha(255);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ((Canvas) dpVar.b).drawColor(0, mode);
        ((Canvas) dpVar2.b).drawColor(0, mode);
        tk7Var.draw((Canvas) dpVar.b);
        tk7Var2.draw((Canvas) dpVar2.b);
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
                mpc mpcVar = (mpc) frameLayout;
                vs8 vs8Var = mpcVar.c;
                mpcVar.Q.j(-getX(), -getY(), mpcVar.getWidth() - getX(), mpcVar.getHeight() - getY());
                mpcVar.R.j(-getX(), -getY(), mpcVar.getWidth() - getX(), mpcVar.getHeight() - getY());
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[mpcVar.w].setAlpha(255);
                float M = gl.M(8.0f) + ((int) ((1.0f - mpcVar.E) * (gl.M(26.0f) - gl.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[mpcVar.w]);
                float f = mpcVar.s;
                if (f > 0.0f && (i = mpcVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[mpcVar.w + 1]);
                }
                float f2 = mpcVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (mpcVar.P) {
                    canvas.drawText(ve6.M0(2131742884, null), getWidth() / 2, (int) ((getHeight() / 2) - ((vs8Var.getPaint().ascent() + vs8Var.getPaint().descent()) / 2.0f)), vs8Var.getPaint());
                    return;
                }
                return;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                krc krcVar = (krc) frameLayout;
                noc nocVar = (noc) obj;
                nocVar.d(((View) krcVar.getParent()).getX() + krcVar.getX() + ((View) getParent()).getX() + getX(), ((View) krcVar.getParent()).getY() + krcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, gl.M(16.0f), gl.M(16.0f), nocVar.b());
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                mpc mpcVar = (mpc) this.d;
                dp dpVar = mpcVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 < paintArr.length) {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) dpVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) mpcVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) dpVar.a;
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

    public vs8(krc krcVar, Activity activity, noc nocVar) {
        super(activity);
        this.d = krcVar;
        this.c = nocVar;
        this.b = new RectF();
        nocVar.a(this);
    }
}
