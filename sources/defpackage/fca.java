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
public final class fca extends FrameLayout implements kvb {
    public final q97 E;
    public final zm F;
    public final zm G;
    public final zm H;
    public final zn I;
    public final kg0 a;
    public final int b;
    public int c;
    public final int d;
    public final tta e;
    public final tta f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final nvb x;
    public boolean y;

    public fca(defpackage.nvb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fca.<init>(nvb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        yh6 h = zh6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = fg6.M0(2131744437, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, fg6.D(j));
                return;
            }
            b(fg6.M0(2131745067, null), fg6.M0(2131745066, null));
            return;
        }
        b(fg6.M0(2131745291, null), fg6.M0(2131745286, null));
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
            q97 q97Var = this.E;
            ul.r(q97Var);
            ul.f3(q97Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.E);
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
        nvb nvbVar = this.x;
        if (z && (V0 = svb.V0("paintDivider", nvbVar)) != null) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i2 = ul.M(73.0f);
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
            yh6 h = zh6.f(i3).h(this.n);
            zm zmVar = this.F;
            float f3 = zmVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            zm zmVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = zmVar2.d(true);
            } else {
                zmVar2.getClass();
                e = zmVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = fg6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(ul.M(13.0f), (getMeasuredHeight() / 2.0f) - ul.M(15.0f), ul.M(43.0f), (getMeasuredHeight() / 2.0f) + ul.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - ul.M(43.0f), (getMeasuredHeight() / 2.0f) - ul.M(15.0f), getMeasuredWidth() - ul.M(13.0f), (getMeasuredHeight() / 2.0f) + ul.M(15.0f));
            }
            canvas2.save();
            float T1 = ul.T1(0.6f, 1.0f, f4);
            canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
            int w0 = svb.w0(svb.hj, nvbVar);
            svb.l2.setColor(w0);
            int alpha = svb.l2.getAlpha();
            float f6 = alpha;
            svb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, svb.l2);
            svb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, zmVar.e(false, f5) * (-360.0f), false, svb.l2);
            svb.l2.setAlpha(alpha);
            zn znVar = this.I;
            if (h != null) {
                znVar.t(fg6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = znVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            znVar.u(w0);
            znVar.C = (int) (f4 * 255.0f);
            znVar.setBounds((int) rectF.left, (int) (rectF.centerY() - ul.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + ul.M(12.0f)));
            znVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), 1073741824));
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
        if (zh6.f(this.d).h(this.n) == null) {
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
        kg0 kg0Var = this.a;
        if (kg0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (w0 = svb.w0(i, this.x)) != this.c) {
                    this.c = w0;
                    svb.H1(kg0Var, w0, false);
                    svb.H1(kg0Var, w0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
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
