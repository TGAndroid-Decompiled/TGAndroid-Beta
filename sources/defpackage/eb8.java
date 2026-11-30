package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class eb8 extends de0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final ib8 L;

    public eb8(ib8 ib8Var, Context context) {
        super(context);
        this.L = ib8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        uq6 uq6Var;
        Drawable drawable;
        float floatValue;
        wl wlVar = this.e;
        if (wlVar != null) {
            imageReceiver = wlVar.k;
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
            ib8 ib8Var = this.L;
            if (ib8Var.P) {
                this.b.h(canvas, null);
                if (ib8Var.O == null) {
                    if (ib8Var.N == null) {
                        hta htaVar = new hta();
                        ib8Var.N = htaVar;
                        htaVar.i(fn2.o(-1, 82));
                    }
                    ib8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ib8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ib8Var.W;
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Bitmap bitmap = ib8Var.U;
            if (i3 != 0) {
                if (bitmap != null) {
                    Paint paint = this.H;
                    paint.setAlpha((int) (v43.f.getInterpolation(1.0f - f) * 255.0f));
                    canvas.drawBitmap(ib8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ib8Var.V;
                    if (f2 == null) {
                        floatValue = 250.0f;
                    } else {
                        floatValue = f2.floatValue();
                    }
                    ib8Var.W = uv6.A((float) min, floatValue, ib8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ib8Var.O != null) {
                        ib8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ib8Var.U = null;
                ib8Var.V = null;
                invalidate();
            }
            if (ib8Var.s) {
                gb8 gb8Var = ib8Var.a0;
                if ((gb8Var == null || !((b62) ((ce1) gb8Var).b).s) && (uq6Var = ib8Var.I) != null && uq6Var.h() && ib8Var.I.d()) {
                    if (ib8Var.I.i()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231753).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231754).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + hl.M(8.0f)), (int) (imageReceiver.M0 + hl.M(8.0f)), (int) (imageReceiver.L0 + hl.M(30.0f)), (int) (imageReceiver.M0 + hl.M(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ib8 ib8Var = this.L;
        uq6 uq6Var = ib8Var.I;
        if (uq6Var != null && uq6Var.M) {
            z = true;
        } else {
            z = false;
        }
        ib8Var.h(z);
    }
}
