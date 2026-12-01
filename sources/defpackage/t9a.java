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
public final class t9a extends FrameLayout implements ssb {
    public final f87 E;
    public final lm F;
    public final lm G;
    public final lm H;
    public final gn I;
    public final rf0 a;
    public final int b;
    public int c;
    public final int d;
    public final ara e;
    public final ara f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final vsb x;
    public boolean y;

    public t9a(defpackage.vsb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9a.<init>(vsb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        ng6 h = og6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = ue6.M0(2131744487, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, ue6.D(j));
                return;
            }
            b(ue6.M0(2131745114, null), ue6.M0(2131745113, null));
            return;
        }
        b(ue6.M0(2131745338, null), ue6.M0(2131745333, null));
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
            f87 f87Var = this.E;
            gl.r(f87Var);
            gl.e3(f87Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.E);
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
        vsb vsbVar = this.x;
        if (z && (U0 = zsb.U0("paintDivider", vsbVar)) != null) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i2 = gl.M(73.0f);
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
            ng6 h = og6.f(i3).h(this.n);
            lm lmVar = this.F;
            float f3 = lmVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            lm lmVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = lmVar2.d(true);
            } else {
                lmVar2.getClass();
                e = lmVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = ue6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(gl.M(13.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), gl.M(43.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - gl.M(43.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), getMeasuredWidth() - gl.M(13.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
            }
            canvas2.save();
            float S1 = gl.S1(0.6f, 1.0f, f4);
            canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
            int v0 = zsb.v0(zsb.jj, vsbVar);
            zsb.l2.setColor(v0);
            int alpha = zsb.l2.getAlpha();
            float f6 = alpha;
            zsb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, zsb.l2);
            zsb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, lmVar.e(false, f5) * (-360.0f), false, zsb.l2);
            zsb.l2.setAlpha(alpha);
            gn gnVar = this.I;
            if (h != null) {
                gnVar.t(ue6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = gnVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            gnVar.u(v0);
            gnVar.C = (int) (f4 * 255.0f);
            gnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - gl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + gl.M(12.0f)));
            gnVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), 1073741824));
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
        if (og6.f(this.d).h(this.n) == null) {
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
        rf0 rf0Var = this.a;
        if (rf0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (v0 = zsb.v0(i, this.x)) != this.c) {
                    this.c = v0;
                    zsb.F1(rf0Var, v0, false);
                    zsb.F1(rf0Var, v0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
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
