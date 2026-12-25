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
public final class oma extends FrameLayout implements w6c {
    public final vj7 H;
    public final io I;
    public final io J;
    public final io K;
    public final jp L;
    public final k3a a;
    public final int b;
    public int c;
    public final int d;
    public final q4b e;
    public final q4b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final z6c x;
    public boolean y;

    public oma(defpackage.z6c r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oma.<init>(z6c, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        oq6 h = pq6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = uo6.M0(2131744291, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, uo6.D(j));
                return;
            }
            b(uo6.M0(2131744950, null), uo6.M0(2131744949, null));
            return;
        }
        b(uo6.M0(2131745174, null), uo6.M0(2131745169, null));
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
            vj7 vj7Var = this.H;
            cn.r(vj7Var);
            cn.h3(vj7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.H);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        int i;
        Paint V0;
        float M;
        int i2;
        boolean z = this.y;
        z6c z6cVar = this.x;
        if (z && (V0 = d7c.V0(z6cVar)) != null) {
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i2 = cn.M(73.0f);
            } else {
                i2 = 0;
            }
            float f3 = M;
            canvas2 = canvas;
            canvas2.drawRect(f3, measuredHeight, measuredWidth - i2, getMeasuredHeight(), V0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            oq6 h = pq6.f(i3).h(this.n);
            io ioVar = this.I;
            float f4 = ioVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            io ioVar2 = this.J;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f4 = Math.abs(i - currentTime) / h.d;
                f = ioVar2.e(true);
            } else {
                ioVar2.getClass();
                f = ioVar2.f(false, 0.0f);
            }
            float f5 = f;
            float f6 = f4;
            if (f5 <= 0.0f) {
                return;
            }
            boolean z2 = uo6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(cn.M(13.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), cn.M(43.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - cn.M(43.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), getMeasuredWidth() - cn.M(13.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
            }
            canvas2.save();
            float V1 = cn.V1(0.6f, 1.0f, f5);
            canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
            int u0 = d7c.u0(d7c.bj, z6cVar);
            d7c.f2.setColor(u0);
            int alpha = d7c.f2.getAlpha();
            float f7 = alpha;
            d7c.f2.setAlpha((int) (0.2f * f7 * f5));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, d7c.f2);
            d7c.f2.setAlpha((int) (f7 * f5));
            canvas.drawArc(this.r, -90.0f, ioVar.f(false, f6) * (-360.0f), false, d7c.f2);
            d7c.f2.setAlpha(alpha);
            jp jpVar = this.L;
            if (h != null) {
                jpVar.t(uo6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = jpVar.i.length();
            if (length > 4) {
                f2 = 0.75f;
            } else if (length > 3) {
                f2 = 0.85f;
            } else {
                f2 = 1.0f;
            }
            float f8 = this.K.f(false, f2);
            canvas.scale(f8, f8, rectF.centerX(), rectF.centerY());
            jpVar.u(u0);
            jpVar.C = (int) (f5 * 255.0f);
            jpVar.setBounds((int) rectF.left, (int) (rectF.centerY() - cn.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + cn.M(12.0f)));
            jpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), 1073741824));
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
        if (pq6.f(this.d).h(this.n) == null) {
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
        int u0;
        k3a k3aVar = this.a;
        if (k3aVar != null) {
            try {
                int i = this.b;
                if (i >= 0 && (u0 = d7c.u0(i, this.x)) != this.c) {
                    this.c = u0;
                    d7c.G1(k3aVar, u0, false);
                    d7c.G1(k3aVar, u0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.L && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
