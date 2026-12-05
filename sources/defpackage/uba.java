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
public final class uba extends FrameLayout implements evb {
    public final k97 E;
    public final um F;
    public final um G;
    public final um H;
    public final un I;
    public final fg0 a;
    public final int b;
    public int c;
    public final int d;
    public final gta e;
    public final gta f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final hvb x;
    public boolean y;

    public uba(defpackage.hvb r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uba.<init>(hvb, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        th6 h = uh6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = ag6.M0(2131744436, null);
                TLRPC.Message message = h.h.k;
                int i = message.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = message.date;
                }
                b(M0, ag6.D(j));
                return;
            }
            b(ag6.M0(2131745066, null), ag6.M0(2131745065, null));
            return;
        }
        b(ag6.M0(2131745290, null), ag6.M0(2131745285, null));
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
            k97 k97Var = this.E;
            pl.r(k97Var);
            pl.f3(k97Var, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.E);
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
        hvb hvbVar = this.x;
        if (z && (U0 = lvb.U0("paintDivider", hvbVar)) != null) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i2 = pl.M(73.0f);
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
            th6 h = uh6.f(i3).h(this.n);
            um umVar = this.F;
            float f3 = umVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            um umVar2 = this.G;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f3 = Math.abs(i - currentTime) / h.d;
                e = umVar2.d(true);
            } else {
                umVar2.getClass();
                e = umVar2.e(false, 0.0f);
            }
            float f4 = e;
            float f5 = f3;
            if (f4 <= 0.0f) {
                return;
            }
            boolean z2 = ag6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(pl.M(13.0f), (getMeasuredHeight() / 2.0f) - pl.M(15.0f), pl.M(43.0f), (getMeasuredHeight() / 2.0f) + pl.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - pl.M(43.0f), (getMeasuredHeight() / 2.0f) - pl.M(15.0f), getMeasuredWidth() - pl.M(13.0f), (getMeasuredHeight() / 2.0f) + pl.M(15.0f));
            }
            canvas2.save();
            float T1 = pl.T1(0.6f, 1.0f, f4);
            canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
            int v0 = lvb.v0(lvb.jj, hvbVar);
            lvb.l2.setColor(v0);
            int alpha = lvb.l2.getAlpha();
            float f6 = alpha;
            lvb.l2.setAlpha((int) (0.2f * f6 * f4));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, lvb.l2);
            lvb.l2.setAlpha((int) (f6 * f4));
            canvas.drawArc(this.r, -90.0f, umVar.e(false, f5) * (-360.0f), false, lvb.l2);
            lvb.l2.setAlpha(alpha);
            un unVar = this.I;
            if (h != null) {
                unVar.t(ag6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = unVar.i.length();
            if (length > 4) {
                f = 0.75f;
            } else if (length > 3) {
                f = 0.85f;
            } else {
                f = 1.0f;
            }
            float e2 = this.H.e(false, f);
            canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
            unVar.u(v0);
            unVar.C = (int) (f4 * 255.0f);
            unVar.setBounds((int) rectF.left, (int) (rectF.centerY() - pl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + pl.M(12.0f)));
            unVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), 1073741824));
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
        if (uh6.f(this.d).h(this.n) == null) {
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
        fg0 fg0Var = this.a;
        if (fg0Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (v0 = lvb.v0(i, this.x)) != this.c) {
                    this.c = v0;
                    lvb.F1(fg0Var, v0, false);
                    lvb.F1(fg0Var, v0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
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
