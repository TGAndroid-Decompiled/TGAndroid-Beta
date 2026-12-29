package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class td2 {
    public final pd2 a;
    public int b;
    public dl2 c;
    public String d;
    public wyf e;
    public Drawable f;
    public int g = -1;

    public td2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final void a(Canvas canvas) {
        pd2 pd2Var = this.a;
        dd2 dd2Var = pd2Var.X0;
        d57 d57Var = pd2Var.Fc;
        Drawable drawable = (Drawable) d57Var.d;
        if (drawable == null) {
            drawable = h50.e((Context) d57Var.b, 2131231656);
            d57Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) oq1.x(dd2Var.Q0, intrinsicWidth, 2.0f, dd2Var.O0);
        int interpolation = (int) ((((dd2Var.R0 / 2.0f) - intrinsicHeight) + dd2Var.P0) - ((1.0f - i63.k.getInterpolation(dd2Var.l1)) * nm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, dd2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (dd2Var.l1 < 1.0f) {
            pd2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        String C;
        float abs;
        float f3;
        float f4;
        RectF rectF;
        float f5;
        pd2 pd2Var;
        ImageReceiver imageReceiver;
        wd2 wd2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        pd2 pd2Var2 = this.a;
        int i3 = pd2Var2.g6;
        ImageReceiver imageReceiver2 = pd2Var2.N7;
        wd2 wd2Var2 = pd2Var2.Vb;
        RectF rectF2 = pd2Var2.i4;
        dd2 dd2Var = pd2Var2.X0;
        if (pd2Var2.k3 != null) {
            if (pd2Var2.W5.c4()) {
                yle.B2.setColor(yle.u0(yle.Qc, pd2Var2.Dc));
                TextPaint textPaint = yle.C2;
                if (pd2Var2.M2()) {
                    i2 = yle.wc;
                } else {
                    i2 = yle.vc;
                }
                textPaint.setColor(yle.u0(i2, pd2Var2.Dc));
            } else {
                yle.B2.setColor(yle.u0(yle.Pc, pd2Var2.Dc));
                TextPaint textPaint2 = yle.C2;
                if (pd2Var2.M2()) {
                    i = yle.ue;
                } else {
                    i = yle.te;
                }
                textPaint2.setColor(yle.u0(i, pd2Var2.Dc));
            }
            if (dc7.s1(pd2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int w = (int) (dd2Var.w() + nm.M(30.0f));
                if (pd2Var2.n3 && !wd2Var2.j) {
                    wd2Var2.l = null;
                    wd2Var2.n = null;
                    wd2Var2.o = null;
                    pd2Var = pd2Var2;
                    imageReceiver = imageReceiver2;
                    f4 = 1.0f;
                    f2 = 2.0f;
                    f = 255.0f;
                } else {
                    pd2Var2.oa = true;
                    StaticLayout staticLayout = pd2Var2.k3;
                    StaticLayout staticLayout2 = pd2Var2.D3;
                    boolean z = false;
                    if (wd2Var2.j) {
                        float f9 = wd2Var2.m;
                        String str = wd2Var2.l;
                        staticLayout = wd2Var2.n;
                        staticLayout2 = wd2Var2.o;
                        f = 255.0f;
                        abs = f9;
                        f3 = 1.0f - wd2Var2.N1;
                        C = str;
                        f2 = 2.0f;
                    } else {
                        f = 255.0f;
                        if (dc7.s1(pd2Var2.W5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f3 = 1.0f;
                            abs = 1.0f;
                            f2 = 2.0f;
                            z = true;
                        } else {
                            f2 = 2.0f;
                            C = fj6.C(Math.abs(dc7.s1(pd2Var2.W5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - pd2Var2.W5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - pd2Var2.W5.k.date) / dc7.s1(pd2Var2.W5.k).period);
                            f3 = 1.0f;
                        }
                    }
                    f4 = 1.0f;
                    float f10 = f3;
                    rectF2.set(dd2Var.v() - nm.M(43.0f), w - nm.M(15.0f), dd2Var.v() - nm.M(13.0f), nm.M(15.0f) + w);
                    if (pd2Var2.W5.c4()) {
                        Paint paint = yle.f2;
                        int i4 = yle.Gb;
                        paint.setColor(yle.u0(i4, pd2Var2.Dc));
                        yle.z2.setColor(yle.u0(i4, pd2Var2.Dc));
                    } else {
                        Paint paint2 = yle.f2;
                        int i5 = yle.od;
                        paint2.setColor(yle.u0(i5, pd2Var2.Dc));
                        yle.z2.setColor(yle.u0(i5, pd2Var2.Dc));
                    }
                    int alpha = yle.B2.getAlpha();
                    int alpha2 = yle.C2.getAlpha();
                    int alpha3 = yle.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        yle.B2.setAlpha((int) (alpha * f10));
                        yle.C2.setAlpha((int) (alpha2 * f10));
                        yle.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-nm.M(50.0f)) * wd2Var2.N1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    yle.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout3 = staticLayout;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), nm.M(15.0f), yle.f2);
                    yle.f2.setAlpha((int) (f10 * f));
                    StaticLayout staticLayout4 = staticLayout2;
                    pd2Var = pd2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, yle.f2);
                    if (z) {
                        if (this.f == null) {
                            this.f = pd2Var.getContext().getResources().getDrawable(2131231136).mutate();
                        }
                        if (yle.z2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = yle.z2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        wd2Var = wd2Var2;
                        f6 = abs;
                        this.f.setBounds(oq1.z(2, (int) rectF3.centerX(), this.f), oq1.y(2, (int) rectF3.centerY(), this.f), oq1.w(2, (int) rectF3.centerX(), this.f), oq1.j(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        wd2Var = wd2Var2;
                        f6 = abs;
                        float measureText = yle.z2.measureText(C);
                        int length = C.length();
                        if (length > 4) {
                            f7 = 0.75f;
                        } else if (length > 3) {
                            f7 = 0.85f;
                        } else {
                            f7 = 1.0f;
                        }
                        canvas.save();
                        canvas.scale(f7, f7, rectF3.centerX(), rectF3.centerY());
                        canvas.drawText(C, rectF3.centerX() - (measureText / f2), nm.M(4.0f) + w, yle.z2);
                        canvas.restore();
                    }
                    if (staticLayout3 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(dd2Var.O0 + nm.M(10.0f), dd2Var.w() + nm.M(10.0f));
                        staticLayout3.draw(canvas);
                        canvas.translate(0.0f, nm.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        yle.B2.setAlpha(alpha);
                        yle.C2.setAlpha(alpha2);
                        yle.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    wd2 wd2Var3 = wd2Var;
                    wd2Var3.m = f6;
                    wd2Var3.l = C;
                    wd2Var3.n = staticLayout3;
                    wd2Var3.o = staticLayout4;
                }
                if (dd2Var.F()) {
                    f8 = f4;
                } else {
                    f8 = dd2Var.l1;
                }
                if (f8 > 0.0f) {
                    if (dd2Var.D() || dd2Var.F()) {
                        int M = (int) (((dd2Var.Q0 / f2) + dd2Var.O0) - nm.M(31.0f));
                        int M2 = (int) ((((dd2Var.R0 / f2) + dd2Var.P0) - nm.M(38.0f)) - ((f4 - i63.k.getInterpolation(f8)) * nm.M(16.0f)));
                        d57 d57Var = pd2Var.Fc;
                        Drawable drawable2 = (Drawable) d57Var.c;
                        if (drawable2 == null) {
                            drawable2 = h50.e((Context) d57Var.b, 2131231644);
                            d57Var.c = drawable2;
                        }
                        hh0.r(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.g0(nm.M(5.0f) + M, nm.M(5.0f) + M2, nm.M(52.0f), nm.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.g(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(dd2Var.O0 + nm.M(6.0f), dd2Var.w() + nm.M(8.0f));
            pd2Var2.k3.draw(canvas);
            if (pd2Var2.D3 != null) {
                canvas.translate(0.0f, nm.M(21.0f));
                pd2Var2.D3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
