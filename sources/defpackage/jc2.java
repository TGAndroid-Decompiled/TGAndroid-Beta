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
public final class jc2 {
    public final fc2 a;
    public int b;
    public sj2 c;
    public String d;
    public y1d e;
    public Drawable f;
    public int g = -1;

    public jc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final void a(Canvas canvas) {
        fc2 fc2Var = this.a;
        nl nlVar = fc2Var.U0;
        wz6 wz6Var = fc2Var.fc;
        Drawable drawable = (Drawable) wz6Var.d;
        if (drawable == null) {
            drawable = b00.e((Context) wz6Var.b, 2131231653);
            wz6Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) dp1.z(nlVar.N0, intrinsicWidth, 2.0f, nlVar.L0);
        int interpolation = (int) ((((nlVar.O0 / 2.0f) - intrinsicHeight) + nlVar.M0) - ((1.0f - v43.k.getInterpolation(nlVar.i1)) * hl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, nlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (nlVar.i1 < 1.0f) {
            fc2Var.invalidate();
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
        fc2 fc2Var;
        ImageReceiver imageReceiver;
        mc2 mc2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        fc2 fc2Var2 = this.a;
        int i3 = fc2Var2.a6;
        ImageReceiver imageReceiver2 = fc2Var2.F7;
        mc2 mc2Var2 = fc2Var2.vb;
        RectF rectF2 = fc2Var2.c4;
        nl nlVar = fc2Var2.U0;
        if (fc2Var2.e3 != null) {
            if (fc2Var2.Q5.O3()) {
                xrb.H2.setColor(xrb.v0(xrb.Wc, fc2Var2.dc));
                TextPaint textPaint = xrb.I2;
                if (fc2Var2.A2()) {
                    i2 = xrb.Cc;
                } else {
                    i2 = xrb.Bc;
                }
                textPaint.setColor(xrb.v0(i2, fc2Var2.dc));
            } else {
                xrb.H2.setColor(xrb.v0(xrb.Vc, fc2Var2.dc));
                TextPaint textPaint2 = xrb.I2;
                if (fc2Var2.A2()) {
                    i = xrb.Ae;
                } else {
                    i = xrb.ze;
                }
                textPaint2.setColor(xrb.v0(i, fc2Var2.dc));
            }
            if (a77.n1(fc2Var2.Q5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (nlVar.x() + hl.M(30.0f));
                if (fc2Var2.h3 && !mc2Var2.j) {
                    mc2Var2.l = null;
                    mc2Var2.n = null;
                    mc2Var2.o = null;
                    fc2Var = fc2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    fc2Var2.T9 = true;
                    StaticLayout staticLayout = fc2Var2.e3;
                    StaticLayout staticLayout2 = fc2Var2.x3;
                    f = 1.0f;
                    boolean z = false;
                    if (mc2Var2.j) {
                        float f9 = mc2Var2.m;
                        String str = mc2Var2.l;
                        staticLayout = mc2Var2.n;
                        StaticLayout staticLayout3 = mc2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - mc2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (a77.n1(fc2Var2.Q5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = xd6.C(Math.abs(a77.n1(fc2Var2.Q5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - fc2Var2.Q5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - fc2Var2.Q5.k.date) / a77.n1(fc2Var2.Q5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(nlVar.w() - hl.M(43.0f), x - hl.M(15.0f), nlVar.w() - hl.M(13.0f), hl.M(15.0f) + x);
                    if (fc2Var2.Q5.O3()) {
                        Paint paint = xrb.l2;
                        int i4 = xrb.Mb;
                        paint.setColor(xrb.v0(i4, fc2Var2.dc));
                        xrb.F2.setColor(xrb.v0(i4, fc2Var2.dc));
                    } else {
                        Paint paint2 = xrb.l2;
                        int i5 = xrb.ud;
                        paint2.setColor(xrb.v0(i5, fc2Var2.dc));
                        xrb.F2.setColor(xrb.v0(i5, fc2Var2.dc));
                    }
                    int alpha = xrb.H2.getAlpha();
                    int alpha2 = xrb.I2.getAlpha();
                    int alpha3 = xrb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        xrb.H2.setAlpha((int) (alpha * f10));
                        xrb.I2.setAlpha((int) (alpha2 * f10));
                        xrb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-hl.M(50.0f)) * mc2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    xrb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), hl.M(15.0f), xrb.l2);
                    xrb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    fc2Var = fc2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, xrb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = fc2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (xrb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = xrb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        mc2Var = mc2Var2;
                        f6 = abs;
                        this.f.setBounds(dp1.A(2, (int) rectF3.centerX(), this.f), dp1.y(2, (int) rectF3.centerY(), this.f), dp1.w(2, (int) rectF3.centerX(), this.f), dp1.i(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        mc2Var = mc2Var2;
                        f6 = abs;
                        float measureText = xrb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), hl.M(4.0f) + x, xrb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(nlVar.L0 + hl.M(10.0f), nlVar.x() + hl.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, hl.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        xrb.H2.setAlpha(alpha);
                        xrb.I2.setAlpha(alpha2);
                        xrb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    mc2 mc2Var3 = mc2Var;
                    mc2Var3.m = f6;
                    mc2Var3.l = C;
                    mc2Var3.n = staticLayout5;
                    mc2Var3.o = staticLayout4;
                }
                if (nlVar.G()) {
                    f8 = f;
                } else {
                    f8 = nlVar.i1;
                }
                if (f8 > 0.0f) {
                    if (nlVar.E() || nlVar.G()) {
                        int M = (int) (((nlVar.N0 / f3) + nlVar.L0) - hl.M(31.0f));
                        int M2 = (int) ((((nlVar.O0 / f3) + nlVar.M0) - hl.M(38.0f)) - ((f - v43.k.getInterpolation(f8)) * hl.M(16.0f)));
                        wz6 wz6Var = fc2Var.fc;
                        Drawable drawable2 = (Drawable) wz6Var.c;
                        if (drawable2 == null) {
                            drawable2 = b00.e((Context) wz6Var.b, 2131231641);
                            wz6Var.c = drawable2;
                        }
                        jf0.s(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(hl.M(5.0f) + M, hl.M(5.0f) + M2, hl.M(52.0f), hl.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(nlVar.L0 + hl.M(6.0f), nlVar.x() + hl.M(8.0f));
            fc2Var2.e3.draw(canvas);
            if (fc2Var2.x3 != null) {
                canvas.translate(0.0f, hl.M(21.0f));
                fc2Var2.x3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
