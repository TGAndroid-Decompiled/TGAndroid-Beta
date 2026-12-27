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
public final class gy8 extends Drawable implements ax3 {
    public final bp0 H;
    public final RadialProgress2 I;
    public vh7 J;
    public final jr K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final hp a;
    public final df0 b;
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

    public gy8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new jr((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new bp0(380L, view, d93.h);
        hp hpVar = new hp(false, false, false);
        this.a = hpVar;
        hpVar.b = 21;
        hpVar.w(an.M(11.0f));
        hpVar.setCallback(view);
        this.b = new df0(i, view, an.M(18.0f), an.M(8.33f), an.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(an.M(18.0f));
        radialProgress2.d = -1;
        this.M = cx3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        long j;
        TLRPC.PhotoSize y = hk4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = hk4.y(photo.sizes, an.M(36.0f), false, y, true);
        oz5 f = oz5.f(y2, photo);
        oz5 f2 = oz5.f(y, photo);
        if (y2 != null) {
            j = y2.size;
        } else {
            j = 0;
        }
        this.c.Y(f, "36_36", f2, "36_36_b", null, j, null, obj, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.J.z4() && !this.J.k3()) {
            if (!TextUtils.isEmpty(this.L) && hk4.I(this.e).V(this.L)) {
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
        int M = an.M(f);
        if (this.H.e > 0.0f) {
            ak6 ak6Var = this.b.c.d;
            float f2 = ak6Var.c.a;
            int i3 = (int) ak6Var.f.a;
            int Y1 = (bounds.right - M) - an.Y1(f2, an.M(2.0f), an.M(4.0f) + i3);
            if (f2 > 0.0f) {
                df0 df0Var = this.b;
                df0Var.i = (int) (this.H.e * 255.0f);
                df0Var.setBounds((bounds.right - M) - i3, bounds.bottom - an.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - an.M(21.33f);
            hp hpVar = this.a;
            hpVar.C = (int) (this.H.e * 255.0f);
            hpVar.setBounds(bounds.left, an.M(15.0f) + M2, Y1, M2 - an.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = an.M(36.0f);
            Rect rect = an.Q;
            rect.set(qz6.z(9.0f, bounds.right, M3), qz6.z(4.0f, bounds.bottom, M3), bounds.right - an.M(9.0f), bounds.bottom - an.M(4.0f));
            RectF rectF = an.P;
            rectF.set(rect);
            RadialProgress2 radialProgress2 = this.I;
            radialProgress2.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.i0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (this.n && !this.r) {
                    Paint paint = this.y;
                    if (this.J.a4()) {
                        i = ord.Qc;
                    } else {
                        i = ord.Pc;
                    }
                    paint.setColor(gr2.p(ord.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = w50.e(a.b, 2131231758);
                    this.s = drawable;
                }
                jr jrVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.J.a4()) {
                        i2 = ord.dc;
                    } else {
                        i2 = ord.Yd;
                    }
                    v0 = ord.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jrVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jrVar.c;
                if (porterDuffColorFilter == null || jrVar.b != v0 || ((PorterDuff.Mode) jrVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    jrVar.c = porterDuffColorFilter;
                    jrVar.b = v0;
                    jrVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                sx3.e(this.s, rectF.centerX(), rectF.centerY(), an.M(24.0f), an.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        df0 df0Var = this.b;
        float c = this.a.c() + df0Var.c.d.f.a;
        float f2 = df0Var.c.d.c.a;
        float f3 = this.H.e;
        return (f * f3) + (f2 * an.M(4.0f) * f3) + c;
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
            i = an.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.vh7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, java.lang.Object r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy8.g(vh7, org.telegram.tgnet.TLRPC$MessageMedia, java.lang.Object, java.lang.String, boolean):void");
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

    @Override
    public final void i(long j, long j2) {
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

    public final void j(int i, boolean z) {
        String str = null;
        if (i > 0) {
            str = qo6.S(null, i);
        }
        this.a.t(str, z, true);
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
    public final void F(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
