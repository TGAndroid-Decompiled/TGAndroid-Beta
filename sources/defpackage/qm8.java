package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class qm8 extends Drawable implements ls3 {
    public final dn0 E;
    public final RadialProgress2 F;
    public u87 G;
    public final xp H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final un a;
    public final jd0 b;
    public final ImageReceiver c;
    public final View d;
    public final int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public Drawable s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public qm8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new xp((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new dn0(380L, view, k63.h);
        un unVar = new un(false, false, false);
        this.a = unVar;
        unVar.b = 21;
        unVar.w(pl.M(11.0f));
        unVar.setCallback(view);
        this.b = new jd0(i, view, pl.M(18.0f), pl.M(8.33f), pl.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(pl.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(18.0f));
        radialProgress2.d = -1;
        this.J = ns3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, u87 u87Var) {
        long j;
        TLRPC.PhotoSize x = qe4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = qe4.x(photo.sizes, pl.M(36.0f), false, x, true);
        er5 f = er5.f(x2, photo);
        er5 f2 = er5.f(x, photo);
        if (x2 != null) {
            j = x2.size;
        } else {
            j = 0;
        }
        this.c.Z(f, "36_36", f2, "36_36_b", null, j, null, u87Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.G.o4() && !this.G.Z2()) {
            if (!TextUtils.isEmpty(this.I) && qe4.H(this.e).U(this.I)) {
                f(3, z);
                return;
            }
            if (this.w) {
                i = 0;
            } else {
                i = 4;
            }
            f(i, z);
        }
    }

    public final void c(Canvas canvas) {
        float f;
        int i;
        int i2;
        int w0;
        Rect bounds = getBounds();
        if (this.f) {
            f = 56.33f;
        } else {
            f = 19.0f;
        }
        int M = pl.M(f);
        if (this.E.e > 0.0f) {
            za6 za6Var = this.b.c.d;
            float f2 = za6Var.c.a;
            int i3 = (int) za6Var.f.a;
            int W1 = (bounds.right - M) - pl.W1(f2, pl.M(2.0f), pl.M(4.0f) + i3);
            if (f2 > 0.0f) {
                jd0 jd0Var = this.b;
                jd0Var.i = (int) (this.E.e * 255.0f);
                jd0Var.setBounds((bounds.right - M) - i3, bounds.bottom - pl.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - pl.M(21.33f);
            un unVar = this.a;
            unVar.C = (int) (this.E.e * 255.0f);
            unVar.setBounds(bounds.left, pl.M(15.0f) + M2, W1, M2 - pl.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = pl.M(36.0f);
            Rect rect = pl.Q;
            rect.set(x07.x(9.0f, bounds.right, M3), x07.x(4.0f, bounds.bottom, M3), bounds.right - pl.M(9.0f), bounds.bottom - pl.M(4.0f));
            RectF rectF = pl.P;
            rectF.set(rect);
            RadialProgress2 radialProgress2 = this.F;
            radialProgress2.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (this.n && !this.r) {
                    Paint paint = this.y;
                    if (this.G.P3()) {
                        i = wtb.Wc;
                    } else {
                        i = wtb.Vc;
                    }
                    paint.setColor(mo2.o(wtb.w0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, pl.M(5.0f), pl.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, pl.M(5.0f), pl.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = a10.e(a.b, 2131231752);
                    this.s = drawable;
                }
                xp xpVar = this.H;
                if (this.r) {
                    w0 = -1;
                } else {
                    if (this.G.P3()) {
                        i2 = wtb.jc;
                    } else {
                        i2 = wtb.ee;
                    }
                    w0 = wtb.w0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                xpVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) xpVar.c;
                if (porterDuffColorFilter == null || xpVar.b != w0 || ((PorterDuff.Mode) xpVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, mode);
                    xpVar.c = porterDuffColorFilter;
                    xpVar.b = w0;
                    xpVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                dt3.e(this.s, rectF.centerX(), rectF.centerY(), pl.M(24.0f), pl.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        jd0 jd0Var = this.b;
        float c = this.a.c() + jd0Var.c.d.f.a;
        float f2 = jd0Var.c.d.c.a;
        float f3 = this.E.e;
        return (f * f3) + (f2 * pl.M(4.0f) * f3) + c;
    }

    @Override
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        int i;
        float f = this.a.d;
        int i2 = this.L;
        if (i2 > 0) {
            i = pl.M((i2 * 9.34f) + 8.66f);
        } else {
            i = 0;
        }
        return f + i;
    }

    public final void f(int i, boolean z) {
        if (this.M != i) {
            this.M = i;
            this.F.setIcon(i, true, z);
        }
    }

    public final void g(defpackage.u87 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.u87 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm8.g(u87, org.telegram.tgnet.TLRPC$MessageMedia, u87, java.lang.String, boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.J;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.F.o(true, min);
        if (min < 1.0f) {
            i = 3;
        } else if (this.w) {
            i = 0;
        } else {
            i = 4;
        }
        f(i, true);
        this.d.invalidate();
    }

    public final void i(ArrayList arrayList, boolean z) {
        int i;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        this.L = i;
        this.b.d(arrayList, z);
    }

    public final void j(int i, boolean z) {
        String str = null;
        if (i > 0) {
            str = qf6.S(null, i);
        }
        this.a.t(str, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.F.o(true, min);
        if (min < 1.0f) {
            i = 3;
        } else if (this.w) {
            i = 0;
        } else {
            i = 4;
        }
        f(i, true);
        this.d.invalidate();
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void O(String str) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
