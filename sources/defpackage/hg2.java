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
public final class hg2 {
    public final dg2 a;
    public int b;
    public xn2 c;
    public String d;
    public bkd e;
    public Drawable f;
    public int g = -1;

    public hg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final void a(Canvas canvas) {
        dg2 dg2Var = this.a;
        rf2 rf2Var = dg2Var.X0;
        ma7 ma7Var = dg2Var.rc;
        Drawable drawable = (Drawable) ma7Var.d;
        if (drawable == null) {
            drawable = y50.e((Context) ma7Var.b, 2131231656);
            ma7Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) bs1.x(rf2Var.Q0, intrinsicWidth, 2.0f, rf2Var.O0);
        int interpolation = (int) ((((rf2Var.R0 / 2.0f) - intrinsicHeight) + rf2Var.P0) - ((1.0f - k93.k.getInterpolation(rf2Var.l1)) * cn.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, rf2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (rf2Var.l1 < 1.0f) {
            dg2Var.invalidate();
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
        dg2 dg2Var;
        ImageReceiver imageReceiver;
        kg2 kg2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        dg2 dg2Var2 = this.a;
        int i3 = dg2Var2.g6;
        ImageReceiver imageReceiver2 = dg2Var2.N7;
        kg2 kg2Var2 = dg2Var2.Hb;
        RectF rectF2 = dg2Var2.i4;
        rf2 rf2Var = dg2Var2.X0;
        if (dg2Var2.k3 != null) {
            if (dg2Var2.W5.a4()) {
                d7c.B2.setColor(d7c.u0(d7c.Qc, dg2Var2.pc));
                TextPaint textPaint = d7c.C2;
                if (dg2Var2.J2()) {
                    i2 = d7c.wc;
                } else {
                    i2 = d7c.vc;
                }
                textPaint.setColor(d7c.u0(i2, dg2Var2.pc));
            } else {
                d7c.B2.setColor(d7c.u0(d7c.Pc, dg2Var2.pc));
                TextPaint textPaint2 = d7c.C2;
                if (dg2Var2.J2()) {
                    i = d7c.ue;
                } else {
                    i = d7c.te;
                }
                textPaint2.setColor(d7c.u0(i, dg2Var2.pc));
            }
            if (qh7.r1(dg2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int w = (int) (rf2Var.w() + cn.M(30.0f));
                if (dg2Var2.n3 && !kg2Var2.j) {
                    kg2Var2.l = null;
                    kg2Var2.n = null;
                    kg2Var2.o = null;
                    dg2Var = dg2Var2;
                    imageReceiver = imageReceiver2;
                    f4 = 1.0f;
                    f2 = 2.0f;
                    f = 255.0f;
                } else {
                    dg2Var2.ba = true;
                    StaticLayout staticLayout = dg2Var2.k3;
                    StaticLayout staticLayout2 = dg2Var2.D3;
                    boolean z = false;
                    if (kg2Var2.j) {
                        float f9 = kg2Var2.m;
                        String str = kg2Var2.l;
                        staticLayout = kg2Var2.n;
                        staticLayout2 = kg2Var2.o;
                        f = 255.0f;
                        abs = f9;
                        f3 = 1.0f - kg2Var2.N1;
                        C = str;
                        f2 = 2.0f;
                    } else {
                        f = 255.0f;
                        if (qh7.r1(dg2Var2.W5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f3 = 1.0f;
                            abs = 1.0f;
                            f2 = 2.0f;
                            z = true;
                        } else {
                            f2 = 2.0f;
                            C = uo6.C(Math.abs(qh7.r1(dg2Var2.W5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - dg2Var2.W5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - dg2Var2.W5.k.date) / qh7.r1(dg2Var2.W5.k).period);
                            f3 = 1.0f;
                        }
                    }
                    f4 = 1.0f;
                    float f10 = f3;
                    rectF2.set(rf2Var.v() - cn.M(43.0f), w - cn.M(15.0f), rf2Var.v() - cn.M(13.0f), cn.M(15.0f) + w);
                    if (dg2Var2.W5.a4()) {
                        Paint paint = d7c.f2;
                        int i4 = d7c.Gb;
                        paint.setColor(d7c.u0(i4, dg2Var2.pc));
                        d7c.z2.setColor(d7c.u0(i4, dg2Var2.pc));
                    } else {
                        Paint paint2 = d7c.f2;
                        int i5 = d7c.od;
                        paint2.setColor(d7c.u0(i5, dg2Var2.pc));
                        d7c.z2.setColor(d7c.u0(i5, dg2Var2.pc));
                    }
                    int alpha = d7c.B2.getAlpha();
                    int alpha2 = d7c.C2.getAlpha();
                    int alpha3 = d7c.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        d7c.B2.setAlpha((int) (alpha * f10));
                        d7c.C2.setAlpha((int) (alpha2 * f10));
                        d7c.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-cn.M(50.0f)) * kg2Var2.N1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    d7c.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout3 = staticLayout;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), cn.M(15.0f), d7c.f2);
                    d7c.f2.setAlpha((int) (f10 * f));
                    StaticLayout staticLayout4 = staticLayout2;
                    dg2Var = dg2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, d7c.f2);
                    if (z) {
                        if (this.f == null) {
                            this.f = dg2Var.getContext().getResources().getDrawable(2131231136).mutate();
                        }
                        if (d7c.z2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = d7c.z2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        kg2Var = kg2Var2;
                        f6 = abs;
                        this.f.setBounds(bs1.z(2, (int) rectF3.centerX(), this.f), bs1.y(2, (int) rectF3.centerY(), this.f), bs1.w(2, (int) rectF3.centerX(), this.f), bs1.j(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        kg2Var = kg2Var2;
                        f6 = abs;
                        float measureText = d7c.z2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f2), cn.M(4.0f) + w, d7c.z2);
                        canvas.restore();
                    }
                    if (staticLayout3 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(rf2Var.O0 + cn.M(10.0f), rf2Var.w() + cn.M(10.0f));
                        staticLayout3.draw(canvas);
                        canvas.translate(0.0f, cn.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        d7c.B2.setAlpha(alpha);
                        d7c.C2.setAlpha(alpha2);
                        d7c.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    kg2 kg2Var3 = kg2Var;
                    kg2Var3.m = f6;
                    kg2Var3.l = C;
                    kg2Var3.n = staticLayout3;
                    kg2Var3.o = staticLayout4;
                }
                if (rf2Var.F()) {
                    f8 = f4;
                } else {
                    f8 = rf2Var.l1;
                }
                if (f8 > 0.0f) {
                    if (rf2Var.D() || rf2Var.F()) {
                        int M = (int) (((rf2Var.Q0 / f2) + rf2Var.O0) - cn.M(31.0f));
                        int M2 = (int) ((((rf2Var.R0 / f2) + rf2Var.P0) - cn.M(38.0f)) - ((f4 - k93.k.getInterpolation(f8)) * cn.M(16.0f)));
                        ma7 ma7Var = dg2Var.rc;
                        Drawable drawable2 = (Drawable) ma7Var.c;
                        if (drawable2 == null) {
                            drawable2 = y50.e((Context) ma7Var.b, 2131231644);
                            ma7Var.c = drawable2;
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
            canvas.translate(rf2Var.O0 + cn.M(6.0f), rf2Var.w() + cn.M(8.0f));
            dg2Var2.k3.draw(canvas);
            if (dg2Var2.D3 != null) {
                canvas.translate(0.0f, cn.M(21.0f));
                dg2Var2.D3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
