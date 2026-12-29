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
public final class or8 extends Drawable implements zt3 {
    public final fo0 H;
    public final RadialProgress2 I;
    public dc7 J;
    public final wq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final uo a;
    public final ke0 b;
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

    public or8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new wq((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new fo0(380L, view, i63.h);
        uo uoVar = new uo(false, false, false);
        this.a = uoVar;
        uoVar.b = 21;
        uoVar.w(nm.M(11.0f));
        uoVar.setCallback(view);
        this.b = new ke0(i, view, nm.M(18.0f), nm.M(8.33f), nm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.o0(nm.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(18.0f));
        radialProgress2.d = -1;
        this.M = bu3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, dc7 dc7Var) {
        long j;
        TLRPC.PhotoSize y = pg4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = pg4.y(photo.sizes, nm.M(36.0f), false, y, true);
        au5 f = au5.f(y2, photo);
        au5 f2 = au5.f(y, photo);
        if (y2 != null) {
            j = y2.size;
        } else {
            j = 0;
        }
        this.c.X(f, "36_36", f2, "36_36_b", null, j, null, dc7Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.J.B4() && !this.J.m3()) {
            if (!TextUtils.isEmpty(this.L) && pg4.I(this.e).V(this.L)) {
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
        int v0;
        Rect bounds = getBounds();
        if (this.f) {
            f = 56.33f;
        } else {
            f = 19.0f;
        }
        int M = nm.M(f);
        if (this.H.e > 0.0f) {
            zd6 zd6Var = this.b.c.d;
            float f2 = zd6Var.c.a;
            int i3 = (int) zd6Var.f.a;
            int Y1 = (bounds.right - M) - nm.Y1(f2, nm.M(2.0f), nm.M(4.0f) + i3);
            if (f2 > 0.0f) {
                ke0 ke0Var = this.b;
                ke0Var.i = (int) (this.H.e * 255.0f);
                ke0Var.setBounds((bounds.right - M) - i3, bounds.bottom - nm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - nm.M(21.33f);
            uo uoVar = this.a;
            uoVar.C = (int) (this.H.e * 255.0f);
            uoVar.setBounds(bounds.left, nm.M(15.0f) + M2, Y1, M2 - nm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = nm.M(36.0f);
            Rect rect = nm.Q;
            rect.set(zt6.A(9.0f, bounds.right, M3), zt6.A(4.0f, bounds.bottom, M3), bounds.right - nm.M(9.0f), bounds.bottom - nm.M(4.0f));
            RectF rectF = nm.P;
            rectF.set(rect);
            RadialProgress2 radialProgress2 = this.I;
            radialProgress2.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.h0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (this.n && !this.r) {
                    Paint paint = this.y;
                    if (this.J.c4()) {
                        i = yle.Qc;
                    } else {
                        i = yle.Pc;
                    }
                    paint.setColor(so2.p(yle.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = h50.e(a.b, 2131231758);
                    this.s = drawable;
                }
                wq wqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.J.c4()) {
                        i2 = yle.dc;
                    } else {
                        i2 = yle.Yd;
                    }
                    v0 = yle.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                wqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wqVar.c;
                if (porterDuffColorFilter == null || wqVar.b != v0 || ((PorterDuff.Mode) wqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    wqVar.c = porterDuffColorFilter;
                    wqVar.b = v0;
                    wqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                su3.e(this.s, rectF.centerX(), rectF.centerY(), nm.M(24.0f), nm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ke0 ke0Var = this.b;
        float c = this.a.c() + ke0Var.c.d.f.a;
        float f2 = ke0Var.c.d.c.a;
        float f3 = this.H.e;
        return (f * f3) + (f2 * nm.M(4.0f) * f3) + c;
    }

    @Override
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        int i;
        float f = this.a.d;
        int i2 = this.O;
        if (i2 > 0) {
            i = nm.M((i2 * 9.34f) + 8.66f);
        } else {
            i = 0;
        }
        return f + i;
    }

    public final void f(int i, boolean z) {
        if (this.P != i) {
            this.P = i;
            this.I.setIcon(i, true, z);
        }
    }

    public final void g(defpackage.dc7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.dc7 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or8.g(dc7, org.telegram.tgnet.TLRPC$MessageMedia, dc7, java.lang.String, boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.M;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        int i;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        this.O = i;
        this.b.d(arrayList, z);
    }

    public final void i(int i, boolean z) {
        String str = null;
        if (i > 0) {
            str = fj6.S(null, i);
        }
        this.a.t(str, z, true);
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.I.n(true, min);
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

    public final void k(int i) {
        this.a.u(i);
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.I.n(true, min);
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
    public final void H(boolean z) {
    }

    @Override
    public final void T(String str) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
