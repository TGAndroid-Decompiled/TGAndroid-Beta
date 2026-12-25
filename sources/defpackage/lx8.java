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
public final class lx8 extends Drawable implements ex3 {
    public final ep0 H;
    public final RadialProgress2 I;
    public qh7 J;
    public final lr K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final jp a;
    public final ff0 b;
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

    public lx8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new lr((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new ep0(380L, view, k93.h);
        jp jpVar = new jp(false, false, false);
        this.a = jpVar;
        jpVar.b = 21;
        jpVar.w(cn.M(11.0f));
        jpVar.setCallback(view);
        this.b = new ff0(i, view, cn.M(18.0f), cn.M(8.33f), cn.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.p0(cn.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(18.0f));
        radialProgress2.d = -1;
        this.M = gx3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, qh7 qh7Var) {
        long j;
        TLRPC.PhotoSize y = mk4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = mk4.y(photo.sizes, cn.M(36.0f), false, y, true);
        tz5 f = tz5.f(y2, photo);
        tz5 f2 = tz5.f(y, photo);
        if (y2 != null) {
            j = y2.size;
        } else {
            j = 0;
        }
        this.c.Y(f, "36_36", f2, "36_36_b", null, j, null, qh7Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.J.z4() && !this.J.k3()) {
            if (!TextUtils.isEmpty(this.L) && mk4.I(this.e).V(this.L)) {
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
        int M = cn.M(f);
        if (this.H.e > 0.0f) {
            ek6 ek6Var = this.b.c.d;
            float f2 = ek6Var.c.a;
            int i3 = (int) ek6Var.f.a;
            int Y1 = (bounds.right - M) - cn.Y1(f2, cn.M(2.0f), cn.M(4.0f) + i3);
            if (f2 > 0.0f) {
                ff0 ff0Var = this.b;
                ff0Var.i = (int) (this.H.e * 255.0f);
                ff0Var.setBounds((bounds.right - M) - i3, bounds.bottom - cn.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - cn.M(21.33f);
            jp jpVar = this.a;
            jpVar.C = (int) (this.H.e * 255.0f);
            jpVar.setBounds(bounds.left, cn.M(15.0f) + M2, Y1, M2 - cn.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = cn.M(36.0f);
            Rect rect = cn.Q;
            rect.set(jz6.z(9.0f, bounds.right, M3), jz6.z(4.0f, bounds.bottom, M3), bounds.right - cn.M(9.0f), bounds.bottom - cn.M(4.0f));
            RectF rectF = cn.P;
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
                        i = d7c.Qc;
                    } else {
                        i = d7c.Pc;
                    }
                    paint.setColor(mr2.p(d7c.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, cn.M(5.0f), cn.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = y50.e(a.b, 2131231758);
                    this.s = drawable;
                }
                lr lrVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.J.a4()) {
                        i2 = d7c.dc;
                    } else {
                        i2 = d7c.Yd;
                    }
                    v0 = d7c.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                lrVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lrVar.c;
                if (porterDuffColorFilter == null || lrVar.b != v0 || ((PorterDuff.Mode) lrVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    lrVar.c = porterDuffColorFilter;
                    lrVar.b = v0;
                    lrVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                wx3.e(this.s, rectF.centerX(), rectF.centerY(), cn.M(24.0f), cn.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ff0 ff0Var = this.b;
        float c = this.a.c() + ff0Var.c.d.f.a;
        float f2 = ff0Var.c.d.c.a;
        float f3 = this.H.e;
        return (f * f3) + (f2 * cn.M(4.0f) * f3) + c;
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
            i = cn.M((i2 * 9.34f) + 8.66f);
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

    public final void g(defpackage.qh7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.qh7 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx8.g(qh7, org.telegram.tgnet.TLRPC$MessageMedia, qh7, java.lang.String, boolean):void");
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
            str = uo6.S(null, i);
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
