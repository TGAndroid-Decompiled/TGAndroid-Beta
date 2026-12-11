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
public final class bp8 extends Drawable implements ss3 {
    public final on0 E;
    public final RadialProgress2 F;
    public ca7 G;
    public final jq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final ho a;
    public final td0 b;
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

    public bp8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new jq((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new on0(380L, view, r63.h);
        ho hoVar = new ho(false, false, false);
        this.a = hoVar;
        hoVar.b = 21;
        hoVar.w(am.M(11.0f));
        hoVar.setCallback(view);
        this.b = new td0(i, view, am.M(18.0f), am.M(8.33f), am.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(am.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(am.M(18.0f));
        radialProgress2.d = -1;
        this.J = us3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, ca7 ca7Var) {
        long j;
        TLRPC.PhotoSize x = gf4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = gf4.x(photo.sizes, am.M(36.0f), false, x, true);
        vs5 f = vs5.f(x2, photo);
        vs5 f2 = vs5.f(x, photo);
        if (x2 != null) {
            j = x2.size;
        } else {
            j = 0;
        }
        this.c.Z(f, "36_36", f2, "36_36_b", null, j, null, ca7Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.G.o4() && !this.G.Z2()) {
            if (!TextUtils.isEmpty(this.I) && gf4.H(this.e).U(this.I)) {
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
        int x0;
        Rect bounds = getBounds();
        if (this.f) {
            f = 56.33f;
        } else {
            f = 19.0f;
        }
        int M = am.M(f);
        if (this.E.e > 0.0f) {
            sc6 sc6Var = this.b.c.d;
            float f2 = sc6Var.c.a;
            int i3 = (int) sc6Var.f.a;
            int X1 = (bounds.right - M) - am.X1(f2, am.M(2.0f), am.M(4.0f) + i3);
            if (f2 > 0.0f) {
                td0 td0Var = this.b;
                td0Var.i = (int) (this.E.e * 255.0f);
                td0Var.setBounds((bounds.right - M) - i3, bounds.bottom - am.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - am.M(21.33f);
            ho hoVar = this.a;
            hoVar.C = (int) (this.E.e * 255.0f);
            hoVar.setBounds(bounds.left, am.M(15.0f) + M2, X1, M2 - am.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = am.M(36.0f);
            Rect rect = am.Q;
            rect.set(xz6.x(9.0f, bounds.right, M3), xz6.x(4.0f, bounds.bottom, M3), bounds.right - am.M(9.0f), bounds.bottom - am.M(4.0f));
            RectF rectF = am.P;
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
                        i = jwb.Wc;
                    } else {
                        i = jwb.Vc;
                    }
                    paint.setColor(vo2.o(jwb.x0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, am.M(5.0f), am.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, am.M(5.0f), am.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = j10.e(a.b, 2131231753);
                    this.s = drawable;
                }
                jq jqVar = this.H;
                if (this.r) {
                    x0 = -1;
                } else {
                    if (this.G.P3()) {
                        i2 = jwb.jc;
                    } else {
                        i2 = jwb.ee;
                    }
                    x0 = jwb.x0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jqVar.c;
                if (porterDuffColorFilter == null || jqVar.b != x0 || ((PorterDuff.Mode) jqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(x0, mode);
                    jqVar.c = porterDuffColorFilter;
                    jqVar.b = x0;
                    jqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                kt3.e(this.s, rectF.centerX(), rectF.centerY(), am.M(24.0f), am.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        td0 td0Var = this.b;
        float c = this.a.c() + td0Var.c.d.f.a;
        float f2 = td0Var.c.d.c.a;
        float f3 = this.E.e;
        return (f * f3) + (f2 * am.M(4.0f) * f3) + c;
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
            i = am.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.ca7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.ca7 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp8.g(ca7, org.telegram.tgnet.TLRPC$MessageMedia, ca7, java.lang.String, boolean):void");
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
            str = jh6.S(null, i);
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
    public final void C(boolean z) {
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
