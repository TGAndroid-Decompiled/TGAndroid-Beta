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
public final class vk8 extends Drawable implements wq3 {
    public final fm0 E;
    public final RadialProgress2 F;
    public a77 G;
    public final kp H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final hn a;
    public final lc0 b;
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

    public vk8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new kp((byte) 12, false);
        this.e = i;
        this.d = view;
        this.E = new fm0(380L, view, v43.h);
        hn hnVar = new hn(false, false, false);
        this.a = hnVar;
        hnVar.b = 21;
        hnVar.w(hl.M(11.0f));
        hnVar.setCallback(view);
        this.b = new lc0(i, view, hl.M(18.0f), hl.M(8.33f), hl.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(hl.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(18.0f));
        radialProgress2.d = -1;
        this.J = yq3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, a77 a77Var) {
        long j;
        TLRPC.PhotoSize x = zc4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = zc4.x(photo.sizes, hl.M(36.0f), false, x, true);
        mp5 f = mp5.f(x2, photo);
        mp5 f2 = mp5.f(x, photo);
        if (x2 != null) {
            j = x2.size;
        } else {
            j = 0;
        }
        this.c.Z(f, "36_36", f2, "36_36_b", null, j, null, a77Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.G.n4() && !this.G.Y2()) {
            if (!TextUtils.isEmpty(this.I) && zc4.H(this.e).T(this.I)) {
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
        int M = hl.M(f);
        if (this.E.e > 0.0f) {
            g96 g96Var = this.b.c.d;
            float f2 = g96Var.c.a;
            int i3 = (int) g96Var.f.a;
            int V1 = (bounds.right - M) - hl.V1(f2, hl.M(2.0f), hl.M(4.0f) + i3);
            if (f2 > 0.0f) {
                lc0 lc0Var = this.b;
                lc0Var.i = (int) (this.E.e * 255.0f);
                lc0Var.setBounds((bounds.right - M) - i3, bounds.bottom - hl.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - hl.M(21.33f);
            hn hnVar = this.a;
            hnVar.C = (int) (this.E.e * 255.0f);
            hnVar.setBounds(bounds.left, hl.M(15.0f) + M2, V1, M2 - hl.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = hl.M(36.0f);
            Rect rect = hl.Q;
            rect.set(uv6.y(9.0f, bounds.right, M3), uv6.y(4.0f, bounds.bottom, M3), bounds.right - hl.M(9.0f), bounds.bottom - hl.M(4.0f));
            RectF rectF = hl.P;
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
                    if (this.G.O3()) {
                        i = xrb.Wc;
                    } else {
                        i = xrb.Vc;
                    }
                    paint.setColor(fn2.o(xrb.w0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, hl.M(5.0f), hl.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, hl.M(5.0f), hl.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = b00.e(a.b, 2131231752);
                    this.s = drawable;
                }
                kp kpVar = this.H;
                if (this.r) {
                    w0 = -1;
                } else {
                    if (this.G.O3()) {
                        i2 = xrb.jc;
                    } else {
                        i2 = xrb.ee;
                    }
                    w0 = xrb.w0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                kpVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kpVar.c;
                if (porterDuffColorFilter == null || kpVar.b != w0 || ((PorterDuff.Mode) kpVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, mode);
                    kpVar.c = porterDuffColorFilter;
                    kpVar.b = w0;
                    kpVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                or3.e(this.s, rectF.centerX(), rectF.centerY(), hl.M(24.0f), hl.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        lc0 lc0Var = this.b;
        float c = this.a.c() + lc0Var.c.d.f.a;
        float f2 = lc0Var.c.d.c.a;
        float f3 = this.E.e;
        return (f * f3) + (f2 * hl.M(4.0f) * f3) + c;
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
            i = hl.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.a77 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.a77 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk8.g(a77, org.telegram.tgnet.TLRPC$MessageMedia, a77, java.lang.String, boolean):void");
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
            str = xd6.S(null, i);
        }
        this.a.t(str, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override
    public final void l(long j, long j2) {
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
    public final void A(boolean z) {
    }

    @Override
    public final void M(String str) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
