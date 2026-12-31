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
public final class lc2 {
    public String a;
    public int b;
    public int c = -1;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public lc2(hc2 hc2Var) {
        this.d = hc2Var;
    }

    public final void a(Canvas canvas) {
        hc2 hc2Var = (hc2) this.d;
        vb2 vb2Var = hc2Var.X0;
        f17 f17Var = hc2Var.Fc;
        Drawable drawable = (Drawable) f17Var.d;
        if (drawable == null) {
            drawable = c50.e((Context) f17Var.b, 2131231656);
            f17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) vp1.x(vb2Var.Q0, intrinsicWidth, 2.0f, vb2Var.O0);
        int interpolation = (int) ((((vb2Var.R0 / 2.0f) - intrinsicHeight) + vb2Var.P0) - ((1.0f - t43.k.getInterpolation(vb2Var.l1)) * pm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, vb2Var.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (vb2Var.l1 < 1.0f) {
            hc2Var.invalidate();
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
        hc2 hc2Var;
        ImageReceiver imageReceiver;
        nc2 nc2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        hc2 hc2Var2 = (hc2) this.d;
        int i3 = hc2Var2.g6;
        ImageReceiver imageReceiver2 = hc2Var2.N7;
        nc2 nc2Var2 = hc2Var2.Vb;
        RectF rectF2 = hc2Var2.i4;
        vb2 vb2Var = hc2Var2.X0;
        if (hc2Var2.k3 != null) {
            if (hc2Var2.W5.c4()) {
                ave.B2.setColor(ave.u0(ave.Qc, hc2Var2.Dc));
                TextPaint textPaint = ave.C2;
                if (hc2Var2.M2()) {
                    i2 = ave.wc;
                } else {
                    i2 = ave.vc;
                }
                textPaint.setColor(ave.u0(i2, hc2Var2.Dc));
            } else {
                ave.B2.setColor(ave.u0(ave.Pc, hc2Var2.Dc));
                TextPaint textPaint2 = ave.C2;
                if (hc2Var2.M2()) {
                    i = ave.ue;
                } else {
                    i = ave.te;
                }
                textPaint2.setColor(ave.u0(i, hc2Var2.Dc));
            }
            if (z77.s1(hc2Var2.W5.k) instanceof yfc) {
                int w = (int) (vb2Var.w() + pm.M(30.0f));
                if (hc2Var2.n3 && !nc2Var2.j) {
                    nc2Var2.l = null;
                    nc2Var2.n = null;
                    nc2Var2.o = null;
                    hc2Var = hc2Var2;
                    imageReceiver = imageReceiver2;
                    f4 = 1.0f;
                    f2 = 2.0f;
                    f = 255.0f;
                } else {
                    hc2Var2.oa = true;
                    StaticLayout staticLayout = hc2Var2.k3;
                    StaticLayout staticLayout2 = hc2Var2.D3;
                    boolean z = false;
                    if (nc2Var2.j) {
                        float f9 = nc2Var2.m;
                        String str = nc2Var2.l;
                        staticLayout = nc2Var2.n;
                        staticLayout2 = nc2Var2.o;
                        f = 255.0f;
                        abs = f9;
                        f3 = 1.0f - nc2Var2.N1;
                        C = str;
                        f2 = 2.0f;
                    } else {
                        f = 255.0f;
                        if (z77.s1(hc2Var2.W5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f3 = 1.0f;
                            abs = 1.0f;
                            f2 = 2.0f;
                            z = true;
                        } else {
                            f2 = 2.0f;
                            C = rf6.C(Math.abs(z77.s1(hc2Var2.W5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - hc2Var2.W5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - hc2Var2.W5.k.date) / z77.s1(hc2Var2.W5.k).period);
                            f3 = 1.0f;
                        }
                    }
                    f4 = 1.0f;
                    float f10 = f3;
                    rectF2.set(vb2Var.v() - pm.M(43.0f), w - pm.M(15.0f), vb2Var.v() - pm.M(13.0f), pm.M(15.0f) + w);
                    if (hc2Var2.W5.c4()) {
                        Paint paint = ave.f2;
                        int i4 = ave.Gb;
                        paint.setColor(ave.u0(i4, hc2Var2.Dc));
                        ave.z2.setColor(ave.u0(i4, hc2Var2.Dc));
                    } else {
                        Paint paint2 = ave.f2;
                        int i5 = ave.od;
                        paint2.setColor(ave.u0(i5, hc2Var2.Dc));
                        ave.z2.setColor(ave.u0(i5, hc2Var2.Dc));
                    }
                    int alpha = ave.B2.getAlpha();
                    int alpha2 = ave.C2.getAlpha();
                    int alpha3 = ave.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        ave.B2.setAlpha((int) (alpha * f10));
                        ave.C2.setAlpha((int) (alpha2 * f10));
                        ave.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-pm.M(50.0f)) * nc2Var2.N1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    ave.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout3 = staticLayout;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), pm.M(15.0f), ave.f2);
                    ave.f2.setAlpha((int) (f10 * f));
                    StaticLayout staticLayout4 = staticLayout2;
                    hc2Var = hc2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, ave.f2);
                    if (z) {
                        if (((Drawable) this.g) == null) {
                            this.g = hc2Var.getContext().getResources().getDrawable(2131231136).mutate();
                        }
                        if (ave.z2.getColor() != this.c) {
                            int color = ave.z2.getColor();
                            this.c = color;
                            ((Drawable) this.g).setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        nc2Var = nc2Var2;
                        f6 = abs;
                        ((Drawable) this.g).setBounds(vp1.z(2, (int) rectF3.centerX(), (Drawable) this.g), vp1.y(2, (int) rectF3.centerY(), (Drawable) this.g), vp1.w(2, (int) rectF3.centerX(), (Drawable) this.g), vp1.j(2, (int) rectF3.centerY(), (Drawable) this.g));
                        ((Drawable) this.g).draw(canvas);
                    } else {
                        nc2Var = nc2Var2;
                        f6 = abs;
                        float measureText = ave.z2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f2), pm.M(4.0f) + w, ave.z2);
                        canvas.restore();
                    }
                    if (staticLayout3 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(vb2Var.O0 + pm.M(10.0f), vb2Var.w() + pm.M(10.0f));
                        staticLayout3.draw(canvas);
                        canvas.translate(0.0f, pm.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        ave.B2.setAlpha(alpha);
                        ave.C2.setAlpha(alpha2);
                        ave.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    nc2 nc2Var3 = nc2Var;
                    nc2Var3.m = f6;
                    nc2Var3.l = C;
                    nc2Var3.n = staticLayout3;
                    nc2Var3.o = staticLayout4;
                }
                if (vb2Var.F()) {
                    f8 = f4;
                } else {
                    f8 = vb2Var.l1;
                }
                if (f8 > 0.0f) {
                    if (vb2Var.D() || vb2Var.F()) {
                        int M = (int) (((vb2Var.Q0 / f2) + vb2Var.O0) - pm.M(31.0f));
                        int M2 = (int) ((((vb2Var.R0 / f2) + vb2Var.P0) - pm.M(38.0f)) - ((f4 - t43.k.getInterpolation(f8)) * pm.M(16.0f)));
                        f17 f17Var = hc2Var.Fc;
                        Drawable drawable = (Drawable) f17Var.c;
                        if (drawable == null) {
                            drawable = c50.e((Context) f17Var.b, 2131231644);
                            f17Var.c = drawable;
                        }
                        bh0.q(M, M2, drawable);
                        float f11 = f8 * 5.0f;
                        drawable.setAlpha((int) (Math.min(f4, f11) * f));
                        drawable.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.g0(pm.M(5.0f) + M, pm.M(5.0f) + M2, pm.M(52.0f), pm.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.g(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(vb2Var.O0 + pm.M(6.0f), vb2Var.w() + pm.M(8.0f));
            hc2Var2.k3.draw(canvas);
            if (hc2Var2.D3 != null) {
                canvas.translate(0.0f, pm.M(21.0f));
                hc2Var2.D3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
