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
public final class u8a extends FrameLayout implements tue {
    public final o6a H;
    public final un I;
    public final un J;
    public final un K;
    public final wo L;
    public final rq9 a;
    public final int b;
    public int c;
    public final int d;
    public final kpa e;
    public final kpa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final wue x;
    public boolean y;

    public u8a(defpackage.wue r22, android.content.Context r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8a.<init>(wue, android.content.Context, boolean, boolean):void");
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        long j;
        hh6 h = ih6.f(this.d).h(this.n);
        if (h != null) {
            if (this.w) {
                String M0 = rf6.M0(2131744256, null);
                fac facVar = h.h.k;
                int i = facVar.edit_date;
                if (i != 0) {
                    j = i;
                } else {
                    j = facVar.date;
                }
                b(M0, rf6.D(j));
                return;
            }
            b(rf6.M0(2131744917, null), rf6.M0(2131744916, null));
            return;
        }
        b(rf6.M0(2131745141, null), rf6.M0(2131745136, null));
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
            o6a o6aVar = this.H;
            pm.r(o6aVar);
            pm.i3(o6aVar, 1000L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.H);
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
        wue wueVar = this.x;
        if (z && (V0 = ave.V0(wueVar)) != null) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(73.0f);
            }
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i2 = pm.M(73.0f);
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
            hh6 h = ih6.f(i3).h(this.n);
            un unVar = this.I;
            float f4 = unVar.c;
            int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
            un unVar2 = this.J;
            if (h != null && (i = h.c) >= currentTime && h.d != Integer.MAX_VALUE) {
                f4 = Math.abs(i - currentTime) / h.d;
                f = unVar2.e(true);
            } else {
                unVar2.getClass();
                f = unVar2.f(false, 0.0f);
            }
            float f5 = f;
            float f6 = f4;
            if (f5 <= 0.0f) {
                return;
            }
            boolean z2 = rf6.a0;
            RectF rectF = this.r;
            if (z2) {
                rectF.set(pm.M(13.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), pm.M(43.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
            } else {
                rectF.set(getMeasuredWidth() - pm.M(43.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), getMeasuredWidth() - pm.M(13.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
            }
            canvas2.save();
            float V1 = pm.V1(0.6f, 1.0f, f5);
            canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
            int u0 = ave.u0(ave.bj, wueVar);
            ave.f2.setColor(u0);
            int alpha = ave.f2.getAlpha();
            float f7 = alpha;
            ave.f2.setAlpha((int) (0.2f * f7 * f5));
            canvas2.drawArc(this.r, -90.0f, 360.0f, false, ave.f2);
            ave.f2.setAlpha((int) (f7 * f5));
            canvas.drawArc(this.r, -90.0f, unVar.f(false, f6) * (-360.0f), false, ave.f2);
            ave.f2.setAlpha(alpha);
            wo woVar = this.L;
            if (h != null) {
                woVar.t(rf6.C(Math.abs(h.c - currentTime)), true, true);
            }
            int length = woVar.i.length();
            if (length > 4) {
                f2 = 0.75f;
            } else if (length > 3) {
                f2 = 0.85f;
            } else {
                f2 = 1.0f;
            }
            float f8 = this.K.f(false, f2);
            canvas.scale(f8, f8, rectF.centerX(), rectF.centerY());
            woVar.u(u0);
            woVar.C = (int) (f5 * 255.0f);
            woVar.setBounds((int) rectF.left, (int) (rectF.centerY() - pm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + pm.M(12.0f)));
            woVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), 1073741824));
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
        if (ih6.f(this.d).h(this.n) == null) {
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
        rq9 rq9Var = this.a;
        if (rq9Var != null) {
            try {
                int i = this.b;
                if (i >= 0 && (u0 = ave.u0(i, this.x)) != this.c) {
                    this.c = u0;
                    ave.G1(rq9Var, u0, false);
                    ave.G1(rq9Var, u0, true);
                    ImageView imageView = this.h;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
