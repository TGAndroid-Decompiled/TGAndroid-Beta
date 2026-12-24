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
public final class ig2 {
    public final eg2 a;
    public int b;
    public zn2 c;
    public String d;
    public kld e;
    public Drawable f;
    public int g = -1;

    public ig2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final void a(Canvas canvas) {
        eg2 eg2Var = this.a;
        sf2 sf2Var = eg2Var.X0;
        bb7 bb7Var = eg2Var.rc;
        Drawable drawable = (Drawable) bb7Var.d;
        if (drawable == null) {
            drawable = y50.e((Context) bb7Var.b, 2131231656);
            bb7Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) ds1.x(sf2Var.Q0, intrinsicWidth, 2.0f, sf2Var.O0);
        int interpolation = (int) ((((sf2Var.R0 / 2.0f) - intrinsicHeight) + sf2Var.P0) - ((1.0f - m93.k.getInterpolation(sf2Var.l1)) * cn.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, sf2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (sf2Var.l1 < 1.0f) {
            eg2Var.invalidate();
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
        eg2 eg2Var;
        ImageReceiver imageReceiver;
        lg2 lg2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        eg2 eg2Var2 = this.a;
        int i3 = eg2Var2.g6;
        ImageReceiver imageReceiver2 = eg2Var2.N7;
        lg2 lg2Var2 = eg2Var2.Hb;
        RectF rectF2 = eg2Var2.i4;
        sf2 sf2Var = eg2Var2.X0;
        if (eg2Var2.k3 != null) {
            if (eg2Var2.W5.a4()) {
                l8c.B2.setColor(l8c.u0(l8c.Qc, eg2Var2.pc));
                TextPaint textPaint = l8c.C2;
                if (eg2Var2.J2()) {
                    i2 = l8c.wc;
                } else {
                    i2 = l8c.vc;
                }
                textPaint.setColor(l8c.u0(i2, eg2Var2.pc));
            } else {
                l8c.B2.setColor(l8c.u0(l8c.Pc, eg2Var2.pc));
                TextPaint textPaint2 = l8c.C2;
                if (eg2Var2.J2()) {
                    i = l8c.ue;
                } else {
                    i = l8c.te;
                }
                textPaint2.setColor(l8c.u0(i, eg2Var2.pc));
            }
            if (fi7.r1(eg2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int w = (int) (sf2Var.w() + cn.M(30.0f));
                if (eg2Var2.n3 && !lg2Var2.j) {
                    lg2Var2.l = null;
                    lg2Var2.n = null;
                    lg2Var2.o = null;
                    eg2Var = eg2Var2;
                    imageReceiver = imageReceiver2;
                    f4 = 1.0f;
                    f2 = 2.0f;
                    f = 255.0f;
                } else {
                    eg2Var2.ba = true;
                    StaticLayout staticLayout = eg2Var2.k3;
                    StaticLayout staticLayout2 = eg2Var2.D3;
                    boolean z = false;
                    if (lg2Var2.j) {
                        float f9 = lg2Var2.m;
                        String str = lg2Var2.l;
                        staticLayout = lg2Var2.n;
                        staticLayout2 = lg2Var2.o;
                        f = 255.0f;
                        abs = f9;
                        f3 = 1.0f - lg2Var2.N1;
                        C = str;
                        f2 = 2.0f;
                    } else {
                        f = 255.0f;
                        if (fi7.r1(eg2Var2.W5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f3 = 1.0f;
                            abs = 1.0f;
                            f2 = 2.0f;
                            z = true;
                        } else {
                            f2 = 2.0f;
                            C = xo6.C(Math.abs(fi7.r1(eg2Var2.W5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - eg2Var2.W5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - eg2Var2.W5.k.date) / fi7.r1(eg2Var2.W5.k).period);
                            f3 = 1.0f;
                        }
                    }
                    f4 = 1.0f;
                    float f10 = f3;
                    rectF2.set(sf2Var.v() - cn.M(43.0f), w - cn.M(15.0f), sf2Var.v() - cn.M(13.0f), cn.M(15.0f) + w);
                    if (eg2Var2.W5.a4()) {
                        Paint paint = l8c.f2;
                        int i4 = l8c.Gb;
                        paint.setColor(l8c.u0(i4, eg2Var2.pc));
                        l8c.z2.setColor(l8c.u0(i4, eg2Var2.pc));
                    } else {
                        Paint paint2 = l8c.f2;
                        int i5 = l8c.od;
                        paint2.setColor(l8c.u0(i5, eg2Var2.pc));
                        l8c.z2.setColor(l8c.u0(i5, eg2Var2.pc));
                    }
                    int alpha = l8c.B2.getAlpha();
                    int alpha2 = l8c.C2.getAlpha();
                    int alpha3 = l8c.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        l8c.B2.setAlpha((int) (alpha * f10));
                        l8c.C2.setAlpha((int) (alpha2 * f10));
                        l8c.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-cn.M(50.0f)) * lg2Var2.N1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    l8c.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout3 = staticLayout;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), cn.M(15.0f), l8c.f2);
                    l8c.f2.setAlpha((int) (f10 * f));
                    StaticLayout staticLayout4 = staticLayout2;
                    eg2Var = eg2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, l8c.f2);
                    if (z) {
                        if (this.f == null) {
                            this.f = eg2Var.getContext().getResources().getDrawable(2131231136).mutate();
                        }
                        if (l8c.z2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = l8c.z2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        lg2Var = lg2Var2;
                        f6 = abs;
                        this.f.setBounds(ds1.z(2, (int) rectF3.centerX(), this.f), ds1.y(2, (int) rectF3.centerY(), this.f), ds1.w(2, (int) rectF3.centerX(), this.f), ds1.j(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        lg2Var = lg2Var2;
                        f6 = abs;
                        float measureText = l8c.z2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f2), cn.M(4.0f) + w, l8c.z2);
                        canvas.restore();
                    }
                    if (staticLayout3 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(sf2Var.O0 + cn.M(10.0f), sf2Var.w() + cn.M(10.0f));
                        staticLayout3.draw(canvas);
                        canvas.translate(0.0f, cn.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        l8c.B2.setAlpha(alpha);
                        l8c.C2.setAlpha(alpha2);
                        l8c.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    lg2 lg2Var3 = lg2Var;
                    lg2Var3.m = f6;
                    lg2Var3.l = C;
                    lg2Var3.n = staticLayout3;
                    lg2Var3.o = staticLayout4;
                }
                if (sf2Var.F()) {
                    f8 = f4;
                } else {
                    f8 = sf2Var.l1;
                }
                if (f8 > 0.0f) {
                    if (sf2Var.D() || sf2Var.F()) {
                        int M = (int) (((sf2Var.Q0 / f2) + sf2Var.O0) - cn.M(31.0f));
                        int M2 = (int) ((((sf2Var.R0 / f2) + sf2Var.P0) - cn.M(38.0f)) - ((f4 - m93.k.getInterpolation(f8)) * cn.M(16.0f)));
                        bb7 bb7Var = eg2Var.rc;
                        Drawable drawable2 = (Drawable) bb7Var.c;
                        if (drawable2 == null) {
                            drawable2 = y50.e((Context) bb7Var.b, 2131231644);
                            bb7Var.c = drawable2;
                        }
                        di0.o(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.h0(cn.M(5.0f) + M, cn.M(5.0f) + M2, cn.M(52.0f), cn.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.g(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(sf2Var.O0 + cn.M(6.0f), sf2Var.w() + cn.M(8.0f));
            eg2Var2.k3.draw(canvas);
            if (eg2Var2.D3 != null) {
                canvas.translate(0.0f, cn.M(21.0f));
                eg2Var2.D3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
