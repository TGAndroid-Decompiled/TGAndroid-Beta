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
public final class ud2 {
    public final qd2 a;
    public int b;
    public dl2 c;
    public String d;
    public x5d e;
    public Drawable f;
    public int g = -1;

    public ud2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final void a(Canvas canvas) {
        qd2 qd2Var = this.a;
        am amVar = qd2Var.T0;
        f27 f27Var = qd2Var.hc;
        Drawable drawable = (Drawable) f27Var.d;
        if (drawable == null) {
            drawable = f10.e((Context) f27Var.b, 2131231653);
            f27Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) iq1.y(amVar.N0, intrinsicWidth, 2.0f, amVar.L0);
        int interpolation = (int) ((((amVar.O0 / 2.0f) - intrinsicHeight) + amVar.M0) - ((1.0f - n63.k.getInterpolation(amVar.i1)) * ul.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, amVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (amVar.i1 < 1.0f) {
            qd2Var.invalidate();
        }
    }

    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        String C;
        float abs;
        float f4;
        RectF rectF;
        float f5;
        qd2 qd2Var;
        ImageReceiver imageReceiver;
        xd2 xd2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        qd2 qd2Var2 = this.a;
        int i3 = qd2Var2.c6;
        ImageReceiver imageReceiver2 = qd2Var2.H7;
        xd2 xd2Var2 = qd2Var2.xb;
        RectF rectF2 = qd2Var2.e4;
        am amVar = qd2Var2.T0;
        if (qd2Var2.g3 != null) {
            if (qd2Var2.S5.P3()) {
                svb.H2.setColor(svb.w0(svb.Wc, qd2Var2.fc));
                TextPaint textPaint = svb.I2;
                if (qd2Var2.y2()) {
                    i2 = svb.Cc;
                } else {
                    i2 = svb.Bc;
                }
                textPaint.setColor(svb.w0(i2, qd2Var2.fc));
            } else {
                svb.H2.setColor(svb.w0(svb.Vc, qd2Var2.fc));
                TextPaint textPaint2 = svb.I2;
                if (qd2Var2.y2()) {
                    i = svb.Ae;
                } else {
                    i = svb.ze;
                }
                textPaint2.setColor(svb.w0(i, qd2Var2.fc));
            }
            if (k97.o1(qd2Var2.S5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (amVar.x() + ul.M(30.0f));
                if (qd2Var2.j3 && !xd2Var2.j) {
                    xd2Var2.l = null;
                    xd2Var2.n = null;
                    xd2Var2.o = null;
                    qd2Var = qd2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    qd2Var2.V9 = true;
                    StaticLayout staticLayout = qd2Var2.g3;
                    StaticLayout staticLayout2 = qd2Var2.z3;
                    f = 1.0f;
                    boolean z = false;
                    if (xd2Var2.j) {
                        float f9 = xd2Var2.m;
                        String str = xd2Var2.l;
                        staticLayout = xd2Var2.n;
                        StaticLayout staticLayout3 = xd2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - xd2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (k97.o1(qd2Var2.S5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = fg6.C(Math.abs(k97.o1(qd2Var2.S5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - qd2Var2.S5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - qd2Var2.S5.k.date) / k97.o1(qd2Var2.S5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(amVar.w() - ul.M(43.0f), x - ul.M(15.0f), amVar.w() - ul.M(13.0f), ul.M(15.0f) + x);
                    if (qd2Var2.S5.P3()) {
                        Paint paint = svb.l2;
                        int i4 = svb.Mb;
                        paint.setColor(svb.w0(i4, qd2Var2.fc));
                        svb.F2.setColor(svb.w0(i4, qd2Var2.fc));
                    } else {
                        Paint paint2 = svb.l2;
                        int i5 = svb.ud;
                        paint2.setColor(svb.w0(i5, qd2Var2.fc));
                        svb.F2.setColor(svb.w0(i5, qd2Var2.fc));
                    }
                    int alpha = svb.H2.getAlpha();
                    int alpha2 = svb.I2.getAlpha();
                    int alpha3 = svb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        svb.H2.setAlpha((int) (alpha * f10));
                        svb.I2.setAlpha((int) (alpha2 * f10));
                        svb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-ul.M(50.0f)) * xd2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    svb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), ul.M(15.0f), svb.l2);
                    svb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    qd2Var = qd2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, svb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = qd2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (svb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = svb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        xd2Var = xd2Var2;
                        f6 = abs;
                        this.f.setBounds(iq1.A(2, (int) rectF3.centerX(), this.f), iq1.z(2, (int) rectF3.centerY(), this.f), iq1.x(2, (int) rectF3.centerX(), this.f), iq1.k(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        xd2Var = xd2Var2;
                        f6 = abs;
                        float measureText = svb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), ul.M(4.0f) + x, svb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(amVar.L0 + ul.M(10.0f), amVar.x() + ul.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, ul.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        svb.H2.setAlpha(alpha);
                        svb.I2.setAlpha(alpha2);
                        svb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    xd2 xd2Var3 = xd2Var;
                    xd2Var3.m = f6;
                    xd2Var3.l = C;
                    xd2Var3.n = staticLayout5;
                    xd2Var3.o = staticLayout4;
                }
                if (amVar.G()) {
                    f8 = f;
                } else {
                    f8 = amVar.i1;
                }
                if (f8 > 0.0f) {
                    if (amVar.E() || amVar.G()) {
                        int M = (int) (((amVar.N0 / f3) + amVar.L0) - ul.M(31.0f));
                        int M2 = (int) ((((amVar.O0 / f3) + amVar.M0) - ul.M(38.0f)) - ((f - n63.k.getInterpolation(f8)) * ul.M(16.0f)));
                        f27 f27Var = qd2Var.hc;
                        Drawable drawable2 = (Drawable) f27Var.c;
                        if (drawable2 == null) {
                            drawable2 = f10.e((Context) f27Var.b, 2131231641);
                            f27Var.c = drawable2;
                        }
                        mg0.s(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(ul.M(5.0f) + M, ul.M(5.0f) + M2, ul.M(52.0f), ul.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(amVar.L0 + ul.M(6.0f), amVar.x() + ul.M(8.0f));
            qd2Var2.g3.draw(canvas);
            if (qd2Var2.z3 != null) {
                canvas.translate(0.0f, ul.M(21.0f));
                qd2Var2.z3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
