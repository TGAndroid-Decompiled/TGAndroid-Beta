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
public final class um8 extends Drawable implements js3 {
    public final zn0 H;
    public final RadialProgress2 I;
    public z77 J;
    public final yq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final wo a;
    public final fe0 b;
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

    public um8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new yq((byte) 13, false);
        this.e = i;
        this.d = view;
        this.H = new zn0(380L, view, t43.h);
        wo woVar = new wo(false, false, false);
        this.a = woVar;
        woVar.b = 21;
        woVar.w(pm.M(11.0f));
        woVar.setCallback(view);
        this.b = new fe0(i, view, pm.M(18.0f), pm.M(8.33f), pm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(18.0f));
        radialProgress2.d = -1;
        this.M = ls3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        long j;
        TLRPC.PhotoSize y = le4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = le4.y(photo.sizes, pm.M(36.0f), false, y, true);
        tq5 f = tq5.f(y2, photo);
        tq5 f2 = tq5.f(y, photo);
        if (y2 != null) {
            j = y2.size;
        } else {
            j = 0;
        }
        this.c.X(f, "36_36", f2, "36_36_b", null, j, null, obj, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.J.B4() && !this.J.m3()) {
            if (!TextUtils.isEmpty(this.L) && le4.I(this.e).V(this.L)) {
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
        int M = pm.M(f);
        if (this.H.e > 0.0f) {
            la6 la6Var = this.b.c.d;
            float f2 = la6Var.c.a;
            int i3 = (int) la6Var.f.a;
            int Y1 = (bounds.right - M) - pm.Y1(f2, pm.M(2.0f), pm.M(4.0f) + i3);
            if (f2 > 0.0f) {
                fe0 fe0Var = this.b;
                fe0Var.i = (int) (this.H.e * 255.0f);
                fe0Var.setBounds((bounds.right - M) - i3, bounds.bottom - pm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - pm.M(21.33f);
            wo woVar = this.a;
            woVar.C = (int) (this.H.e * 255.0f);
            woVar.setBounds(bounds.left, pm.M(15.0f) + M2, Y1, M2 - pm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = pm.M(36.0f);
            Rect rect = pm.Q;
            rect.set(zo6.A(9.0f, bounds.right, M3), zo6.A(4.0f, bounds.bottom, M3), bounds.right - pm.M(9.0f), bounds.bottom - pm.M(4.0f));
            RectF rectF = pm.P;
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
                        i = ave.Qc;
                    } else {
                        i = ave.Pc;
                    }
                    paint.setColor(en2.p(ave.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, pm.M(5.0f), pm.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = c50.e(a.b, 2131231758);
                    this.s = drawable;
                }
                yq yqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.J.c4()) {
                        i2 = ave.dc;
                    } else {
                        i2 = ave.Yd;
                    }
                    v0 = ave.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                yqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) yqVar.c;
                if (porterDuffColorFilter == null || yqVar.b != v0 || ((PorterDuff.Mode) yqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    yqVar.c = porterDuffColorFilter;
                    yqVar.b = v0;
                    yqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                ct3.e(this.s, rectF.centerX(), rectF.centerY(), pm.M(24.0f), pm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        fe0 fe0Var = this.b;
        float c = this.a.c() + fe0Var.c.d.f.a;
        float f2 = fe0Var.c.d.c.a;
        float f3 = this.H.e;
        return (f * f3) + (f2 * pm.M(4.0f) * f3) + c;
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
            i = pm.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.z77 r27, defpackage.mfc r28, java.lang.Object r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um8.g(z77, mfc, java.lang.Object, java.lang.String, boolean):void");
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
            str = rf6.S(null, i);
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
    public final void G(boolean z) {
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
