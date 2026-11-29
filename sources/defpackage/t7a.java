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
public final class t7a extends FrameLayout implements tqb {
    public final pk7 E;
    public final mn F;
    public final mn G;
    public final mn H;
    public final io I;
    public final hg0 a;
    public final int b;
    public int c;
    public final int d;
    public final yoa e;
    public final yoa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final wqb x;
    public boolean y;

    public t7a(defpackage.wqb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7a.<init>(wqb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        gf6 h = hf6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = nd6.M0(2131744463, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, nd6.D(j));
                return;
            }
            b(nd6.M0(2131745090, null), nd6.M0(2131745089, null));
            return;
        }
        b(nd6.M0(2131745314, null), nd6.M0(2131745309, null));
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
            pk7 pk7Var = this.E;
            hm.r(pk7Var);
            hm.d3(pk7Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.r(this.E);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        float f;
        int i;
        Paint U0;
        float L;
        int i2;
        boolean z = this.y;
        wqb wqbVar = this.x;
        if (z && (U0 = brb.U0("paintDivider", wqbVar)) != null) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i2 = hm.L(73.0f);
            } else {
                i2 = 0;
            }
            float f2 = L;
            canvas2 = canvas;
            canvas2.drawRect(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight(), U0);
        } else {
            canvas2 = canvas;
        }
        if (!this.w) {
            int i3 = this.d;
            gf6 h = hf6.f(i3).h(this.n);
            mn mnVar = this.F;
            float f3 = mnVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            mn mnVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = mnVar2.d(true);
            } else {
                mnVar2.getClass();
                e = mnVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = nd6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(hm.L(13.0f), (getMeasuredHeight() / 2.0f) - hm.L(15.0f), hm.L(43.0f), (getMeasuredHeight() / 2.0f) + hm.L(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - hm.L(43.0f), (getMeasuredHeight() / 2.0f) - hm.L(15.0f), getMeasuredWidth() - hm.L(13.0f), (getMeasuredHeight() / 2.0f) + hm.L(15.0f));
            }
            canvas2.save();
            float R1 = hm.R1(0.6f, 1.0f, f4);
            canvas2.scale(R1, R1, rectF.centerX(), rectF.centerY());
            int v0 = brb.v0(brb.jj, wqbVar);
            brb.l2.setColor(v0);
            int alpha = brb.l2.getAlpha();
            float f6 = alpha;
            brb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, brb.l2);
            brb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, mnVar.e(false, f5) * (-360.0f), false, brb.l2);
            brb.l2.setAlpha(alpha);
            io ioVar = this.I;
            if (h != null) {
                ioVar.t(nd6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = ioVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            ioVar.u(v0);
            ioVar.C = (int) (f4 * 255.0f);
            ioVar.setBounds((int) rectF.left, (int) (rectF.centerY() - hm.L(13.0f)), (int) rectF.right, (int) (rectF.centerY() + hm.L(12.0f)));
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), 1073741824));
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
        if (hf6.f(this.d).h(this.n) == null) {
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
        hg0 hg0Var = this.a;
        if (hg0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (v0 = brb.v0(i, this.x)) != this.c) {
                    this.c = v0;
                    brb.F1(hg0Var, v0, false);
                    brb.F1(hg0Var, v0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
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
