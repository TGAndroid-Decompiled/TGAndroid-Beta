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
public final class t8a extends FrameLayout implements qrb {
    public final wk7 E;
    public final mm F;
    public final mm G;
    public final mm H;
    public final hn I;
    public final hf0 a;
    public final int b;
    public int c;
    public final int d;
    public final xpa e;
    public final xpa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final trb x;
    public boolean y;

    public t8a(defpackage.trb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8a.<init>(trb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        qf6 h = rf6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = xd6.M0(2131744487, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, xd6.D(j));
                return;
            }
            b(xd6.M0(2131745114, null), xd6.M0(2131745113, null));
            return;
        }
        b(xd6.M0(2131745338, null), xd6.M0(2131745333, null));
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
            wk7 wk7Var = this.E;
            hl.r(wk7Var);
            hl.e3(wk7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.E);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        float f;
        int i;
        Paint U0;
        float M;
        int i2;
        boolean z = this.y;
        trb trbVar = this.x;
        if (z && (U0 = xrb.U0("paintDivider", trbVar)) != null) {
            if (xd6.a0) {
                M = 0.0f;
            } else {
                M = hl.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i2 = hl.M(73.0f);
            } else {
                i2 = 0;
            }
            float f2 = M;
            canvas2 = canvas;
            canvas2.drawRect(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight(), U0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            qf6 h = rf6.f(i3).h(this.n);
            mm mmVar = this.F;
            float f3 = mmVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            mm mmVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = mmVar2.d(true);
            } else {
                mmVar2.getClass();
                e = mmVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = xd6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(hl.M(13.0f), (getMeasuredHeight() / 2.0f) - hl.M(15.0f), hl.M(43.0f), (getMeasuredHeight() / 2.0f) + hl.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - hl.M(43.0f), (getMeasuredHeight() / 2.0f) - hl.M(15.0f), getMeasuredWidth() - hl.M(13.0f), (getMeasuredHeight() / 2.0f) + hl.M(15.0f));
            }
            canvas2.save();
            float S1 = hl.S1(0.6f, 1.0f, f4);
            canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
            int v0 = xrb.v0(xrb.jj, trbVar);
            xrb.l2.setColor(v0);
            int alpha = xrb.l2.getAlpha();
            float f6 = alpha;
            xrb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, xrb.l2);
            xrb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, mmVar.e(false, f5) * (-360.0f), false, xrb.l2);
            xrb.l2.setAlpha(alpha);
            hn hnVar = this.I;
            if (h != null) {
                hnVar.t(xd6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = hnVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            hnVar.u(v0);
            hnVar.C = (int) (f4 * 255.0f);
            hnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - hl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + hl.M(12.0f)));
            hnVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), 1073741824));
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
        if (rf6.f(this.d).h(this.n) == null) {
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
        int v0;
        hf0 hf0Var = this.a;
        if (hf0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (v0 = xrb.v0(i, this.x)) != this.c) {
                    this.c = v0;
                    xrb.F1(hf0Var, v0, false);
                    xrb.F1(hf0Var, v0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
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
