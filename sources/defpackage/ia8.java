package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ia8 extends df0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final ma8 L;

    public ia8(ma8 ma8Var, Context context) {
        super(context);
        this.L = ma8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        lq6 lq6Var;
        Drawable drawable;
        float floatValue;
        wm wmVar = this.e;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (this.c != -1 && this.d != -1) {
                int height = getHeight();
                int i = this.d;
                imageReceiver.i0((getWidth() - this.c) / 2, (height - i) / 2, this.c, i);
                int height2 = getHeight();
                int i2 = this.d;
                this.b.i0((getWidth() - this.c) / 2, (height2 - i2) / 2, this.c, i2);
            } else {
                imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
                this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
            }
            imageReceiver.h(canvas, null);
            ma8 ma8Var = this.L;
            if (ma8Var.P) {
                this.b.h(canvas, null);
                if (ma8Var.O == null) {
                    if (ma8Var.N == null) {
                        isa isaVar = new isa();
                        ma8Var.N = isaVar;
                        isaVar.h(co2.p(-1, 82));
                    }
                    ma8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ma8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ma8Var.W;
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Bitmap bitmap = ma8Var.U;
            if (i3 != 0) {
                if (bitmap != null) {
                    Paint paint = this.H;
                    paint.setAlpha((int) (r53.f.getInterpolation(1.0f - f) * 255.0f));
                    canvas.drawBitmap(ma8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ma8Var.V;
                    if (f2 == null) {
                        floatValue = 250.0f;
                    } else {
                        floatValue = f2.floatValue();
                    }
                    ma8Var.W = ow6.z((float) min, floatValue, ma8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ma8Var.O != null) {
                        ma8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ma8Var.U = null;
                ma8Var.V = null;
                invalidate();
            }
            if (ma8Var.s) {
                ka8 ka8Var = ma8Var.a0;
                if ((ka8Var == null || !((x62) ((yc1) ka8Var).b).s) && (lq6Var = ma8Var.I) != null && lq6Var.h() && ma8Var.I.d()) {
                    if (ma8Var.I.i()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231751).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231752).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + hm.L(8.0f)), (int) (imageReceiver.M0 + hm.L(8.0f)), (int) (imageReceiver.L0 + hm.L(30.0f)), (int) (imageReceiver.M0 + hm.L(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ma8 ma8Var = this.L;
        lq6 lq6Var = ma8Var.I;
        if (lq6Var != null && lq6Var.M) {
            z = true;
        } else {
            z = false;
        }
        ma8Var.h(z);
    }
}
