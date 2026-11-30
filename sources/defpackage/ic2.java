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
public final class ic2 {
    public final ec2 a;
    public int b;
    public rj2 c;
    public String d;
    public g0d e;
    public Drawable f;
    public int g = -1;

    public ic2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public final void a(Canvas canvas) {
        ec2 ec2Var = this.a;
        ml mlVar = ec2Var.U0;
        vy6 vy6Var = ec2Var.fc;
        Drawable drawable = (Drawable) vy6Var.d;
        if (drawable == null) {
            drawable = b00.e((Context) vy6Var.b, 2131231653);
            vy6Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) dp1.z(mlVar.N0, intrinsicWidth, 2.0f, mlVar.L0);
        int interpolation = (int) ((((mlVar.O0 / 2.0f) - intrinsicHeight) + mlVar.M0) - ((1.0f - t43.k.getInterpolation(mlVar.i1)) * gl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, mlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (mlVar.i1 < 1.0f) {
            ec2Var.invalidate();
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
        ec2 ec2Var;
        ImageReceiver imageReceiver;
        lc2 lc2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        ec2 ec2Var2 = this.a;
        int i3 = ec2Var2.a6;
        ImageReceiver imageReceiver2 = ec2Var2.F7;
        lc2 lc2Var2 = ec2Var2.vb;
        RectF rectF2 = ec2Var2.c4;
        ml mlVar = ec2Var2.U0;
        if (ec2Var2.e3 != null) {
            if (ec2Var2.Q5.O3()) {
                pqb.H2.setColor(pqb.v0(pqb.Wc, ec2Var2.dc));
                TextPaint textPaint = pqb.I2;
                if (ec2Var2.A2()) {
                    i2 = pqb.Cc;
                } else {
                    i2 = pqb.Bc;
                }
                textPaint.setColor(pqb.v0(i2, ec2Var2.dc));
            } else {
                pqb.H2.setColor(pqb.v0(pqb.Vc, ec2Var2.dc));
                TextPaint textPaint2 = pqb.I2;
                if (ec2Var2.A2()) {
                    i = pqb.Ae;
                } else {
                    i = pqb.ze;
                }
                textPaint2.setColor(pqb.v0(i, ec2Var2.dc));
            }
            if (y57.n1(ec2Var2.Q5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (mlVar.x() + gl.M(30.0f));
                if (ec2Var2.h3 && !lc2Var2.j) {
                    lc2Var2.l = null;
                    lc2Var2.n = null;
                    lc2Var2.o = null;
                    ec2Var = ec2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    ec2Var2.T9 = true;
                    StaticLayout staticLayout = ec2Var2.e3;
                    StaticLayout staticLayout2 = ec2Var2.x3;
                    f = 1.0f;
                    boolean z = false;
                    if (lc2Var2.j) {
                        float f9 = lc2Var2.m;
                        String str = lc2Var2.l;
                        staticLayout = lc2Var2.n;
                        StaticLayout staticLayout3 = lc2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - lc2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (y57.n1(ec2Var2.Q5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = sc6.C(Math.abs(y57.n1(ec2Var2.Q5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - ec2Var2.Q5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - ec2Var2.Q5.k.date) / y57.n1(ec2Var2.Q5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(mlVar.w() - gl.M(43.0f), x - gl.M(15.0f), mlVar.w() - gl.M(13.0f), gl.M(15.0f) + x);
                    if (ec2Var2.Q5.O3()) {
                        Paint paint = pqb.l2;
                        int i4 = pqb.Mb;
                        paint.setColor(pqb.v0(i4, ec2Var2.dc));
                        pqb.F2.setColor(pqb.v0(i4, ec2Var2.dc));
                    } else {
                        Paint paint2 = pqb.l2;
                        int i5 = pqb.ud;
                        paint2.setColor(pqb.v0(i5, ec2Var2.dc));
                        pqb.F2.setColor(pqb.v0(i5, ec2Var2.dc));
                    }
                    int alpha = pqb.H2.getAlpha();
                    int alpha2 = pqb.I2.getAlpha();
                    int alpha3 = pqb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        pqb.H2.setAlpha((int) (alpha * f10));
                        pqb.I2.setAlpha((int) (alpha2 * f10));
                        pqb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-gl.M(50.0f)) * lc2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    pqb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), gl.M(15.0f), pqb.l2);
                    pqb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    ec2Var = ec2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, pqb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = ec2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (pqb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = pqb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        lc2Var = lc2Var2;
                        f6 = abs;
                        this.f.setBounds(dp1.A(2, (int) rectF3.centerX(), this.f), dp1.y(2, (int) rectF3.centerY(), this.f), dp1.w(2, (int) rectF3.centerX(), this.f), dp1.i(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        lc2Var = lc2Var2;
                        f6 = abs;
                        float measureText = pqb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), gl.M(4.0f) + x, pqb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(mlVar.L0 + gl.M(10.0f), mlVar.x() + gl.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, gl.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        pqb.H2.setAlpha(alpha);
                        pqb.I2.setAlpha(alpha2);
                        pqb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    lc2 lc2Var3 = lc2Var;
                    lc2Var3.m = f6;
                    lc2Var3.l = C;
                    lc2Var3.n = staticLayout5;
                    lc2Var3.o = staticLayout4;
                }
                if (mlVar.G()) {
                    f8 = f;
                } else {
                    f8 = mlVar.i1;
                }
                if (f8 > 0.0f) {
                    if (mlVar.E() || mlVar.G()) {
                        int M = (int) (((mlVar.N0 / f3) + mlVar.L0) - gl.M(31.0f));
                        int M2 = (int) ((((mlVar.O0 / f3) + mlVar.M0) - gl.M(38.0f)) - ((f - t43.k.getInterpolation(f8)) * gl.M(16.0f)));
                        vy6 vy6Var = ec2Var.fc;
                        Drawable drawable2 = (Drawable) vy6Var.c;
                        if (drawable2 == null) {
                            drawable2 = b00.e((Context) vy6Var.b, 2131231641);
                            vy6Var.c = drawable2;
                        }
                        jf0.u(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(gl.M(5.0f) + M, gl.M(5.0f) + M2, gl.M(52.0f), gl.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(mlVar.L0 + gl.M(6.0f), mlVar.x() + gl.M(8.0f));
            ec2Var2.e3.draw(canvas);
            if (ec2Var2.x3 != null) {
                canvas.translate(0.0f, gl.M(21.0f));
                ec2Var2.x3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
