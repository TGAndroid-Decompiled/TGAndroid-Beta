package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class sca extends FrameLayout implements bwb {
    public final ic7 E;
    public final fn F;
    public final fn G;
    public final fn H;
    public final ho I;
    public final pg0 a;
    public final int b;
    public int c;
    public final int d;
    public final kua e;
    public final kua f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ewb x;
    public boolean y;

    public sca(defpackage.ewb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sca.<init>(ewb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        cj6 h = dj6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = jh6.M0(2131744414, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, jh6.D(j));
                return;
            }
            b(jh6.M0(2131745044, null), jh6.M0(2131745043, null));
            return;
        }
        b(jh6.M0(2131745268, null), jh6.M0(2131745263, null));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        int i = this.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public final void b(String str, String str2) {
        this.f.l(str, false);
        this.e.l(str2, false);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            ic7 ic7Var = this.E;
            am.r(ic7Var);
            am.g3(ic7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.r(this.E);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        float f;
        int i;
        Paint V0;
        float M;
        int i2;
        boolean z = this.y;
        ewb ewbVar = this.x;
        if (z && (V0 = jwb.V0("paintDivider", ewbVar)) != null) {
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i2 = am.M(73.0f);
            } else {
                i2 = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawRect(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight(), V0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            cj6 h = dj6.f(i3).h(this.n);
            fn fnVar = this.F;
            float f3 = fnVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            fn fnVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = fnVar2.d(true);
            } else {
                fnVar2.getClass();
                e = fnVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = jh6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(am.M(13.0f), (getMeasuredHeight() / 2.0f) - am.M(15.0f), am.M(43.0f), (getMeasuredHeight() / 2.0f) + am.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - am.M(43.0f), (getMeasuredHeight() / 2.0f) - am.M(15.0f), getMeasuredWidth() - am.M(13.0f), (getMeasuredHeight() / 2.0f) + am.M(15.0f));
            }
            canvas2.save();
            float U1 = am.U1(0.6f, 1.0f, f4);
            canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
            int w0 = jwb.w0(jwb.hj, ewbVar);
            jwb.l2.setColor(w0);
            int alpha = jwb.l2.getAlpha();
            float f6 = alpha;
            jwb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, jwb.l2);
            jwb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, fnVar.e(false, f5) * (-360.0f), false, jwb.l2);
            jwb.l2.setAlpha(alpha);
            ho hoVar = this.I;
            if (h != null) {
                hoVar.t(jh6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = hoVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            hoVar.u(w0);
            hoVar.C = (int) (f4 * 255.0f);
            hoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - am.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + am.M(12.0f)));
            hoVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(60.0f), 1073741824));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        float f;
        float f2;
        if (dj6.f(this.d).h(this.n) == null) {
            float f3 = 0.5f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            this.f.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            this.e.setAlpha(f2);
            if (z) {
                f3 = 1.0f;
            }
            this.h.setAlpha(f3);
        }
        if (this.s) {
            a();
        }
    }

    @Override
    public final void updateColors() {
        int w0;
        pg0 pg0Var = this.a;
        if (pg0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (w0 = jwb.w0(i, this.x)) != this.c) {
                    this.c = w0;
                    jwb.H1(pg0Var, w0, false);
                    jwb.H1(pg0Var, w0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.I && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
