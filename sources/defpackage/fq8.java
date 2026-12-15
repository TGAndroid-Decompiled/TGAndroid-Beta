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
public final class fq8 extends Drawable implements jt3 {
    public final on0 E;
    public final RadialProgress2 F;
    public bb7 G;
    public final kq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final io a;
    public final ud0 b;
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

    public fq8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new kq((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new on0(380L, view, f73.h);
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.b = 21;
        ioVar.w(bm.M(11.0f));
        ioVar.setCallback(view);
        this.b = new ud0(i, view, bm.M(18.0f), bm.M(8.33f), bm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(bm.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(18.0f));
        radialProgress2.d = -1;
        this.J = lt3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, bb7 bb7Var) {
        long j;
        TLRPC.PhotoSize x = xf4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = xf4.x(photo.sizes, bm.M(36.0f), false, x, true);
        tt5 f = tt5.f(x2, photo);
        tt5 f2 = tt5.f(x, photo);
        if (x2 != null) {
            j = x2.size;
        } else {
            j = 0;
        }
        this.c.Z(f, "36_36", f2, "36_36_b", null, j, null, bb7Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.G.p4() && !this.G.a3()) {
            if (!TextUtils.isEmpty(this.I) && xf4.H(this.e).U(this.I)) {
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
        int M = bm.M(f);
        if (this.E.e > 0.0f) {
            rd6 rd6Var = this.b.c.d;
            float f2 = rd6Var.c.a;
            int i3 = (int) rd6Var.f.a;
            int X1 = (bounds.right - M) - bm.X1(f2, bm.M(2.0f), bm.M(4.0f) + i3);
            if (f2 > 0.0f) {
                ud0 ud0Var = this.b;
                ud0Var.i = (int) (this.E.e * 255.0f);
                ud0Var.setBounds((bounds.right - M) - i3, bounds.bottom - bm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - bm.M(21.33f);
            io ioVar = this.a;
            ioVar.C = (int) (this.E.e * 255.0f);
            ioVar.setBounds(bounds.left, bm.M(15.0f) + M2, X1, M2 - bm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = bm.M(36.0f);
            Rect rect = bm.Q;
            rect.set(e37.x(9.0f, bounds.right, M3), e37.x(4.0f, bounds.bottom, M3), bounds.right - bm.M(9.0f), bounds.bottom - bm.M(4.0f));
            RectF rectF = bm.P;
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
                    if (this.G.Q3()) {
                        i = eyb.Qc;
                    } else {
                        i = eyb.Pc;
                    }
                    paint.setColor(hp2.o(eyb.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = o40.e(a.b, 2131231753);
                    this.s = drawable;
                }
                kq kqVar = this.H;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.G.Q3()) {
                        i2 = eyb.dc;
                    } else {
                        i2 = eyb.Yd;
                    }
                    v0 = eyb.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                kqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kqVar.c;
                if (porterDuffColorFilter == null || kqVar.b != v0 || ((PorterDuff.Mode) kqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    kqVar.c = porterDuffColorFilter;
                    kqVar.b = v0;
                    kqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                bu3.e(this.s, rectF.centerX(), rectF.centerY(), bm.M(24.0f), bm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ud0 ud0Var = this.b;
        float c = this.a.c() + ud0Var.c.d.f.a;
        float f2 = ud0Var.c.d.c.a;
        float f3 = this.E.e;
        return (f * f3) + (f2 * bm.M(4.0f) * f3) + c;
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
            i = bm.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.bb7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.bb7 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq8.g(bb7, org.telegram.tgnet.TLRPC$MessageMedia, bb7, java.lang.String, boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.J;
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
        this.L = i;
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
        this.F.n(true, min);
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
            str = ii6.S(null, i);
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
        this.F.n(true, min);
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
