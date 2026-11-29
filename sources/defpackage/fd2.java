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
public final class fd2 {
    public final bd2 a;
    public int b;
    public qk2 c;
    public String d;
    public r0d e;
    public Drawable f;
    public int g = -1;

    public fd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final void a(Canvas canvas) {
        bd2 bd2Var = this.a;
        nm nmVar = bd2Var.U0;
        oz6 oz6Var = bd2Var.fc;
        Drawable drawable = (Drawable) oz6Var.d;
        if (drawable == null) {
            drawable = b10.e((Context) oz6Var.b, 2131231651);
            oz6Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) bq1.z(nmVar.N0, intrinsicWidth, 2.0f, nmVar.L0);
        int interpolation = (int) ((((nmVar.O0 / 2.0f) - intrinsicHeight) + nmVar.M0) - ((1.0f - r53.k.getInterpolation(nmVar.i1)) * hm.L(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, nmVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (nmVar.i1 < 1.0f) {
            bd2Var.invalidate();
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
        bd2 bd2Var;
        ImageReceiver imageReceiver;
        id2 id2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        bd2 bd2Var2 = this.a;
        int i3 = bd2Var2.a6;
        ImageReceiver imageReceiver2 = bd2Var2.F7;
        id2 id2Var2 = bd2Var2.vb;
        RectF rectF2 = bd2Var2.c4;
        nm nmVar = bd2Var2.U0;
        if (bd2Var2.e3 != null) {
            if (bd2Var2.Q5.O3()) {
                brb.H2.setColor(brb.v0(brb.Wc, bd2Var2.dc));
                TextPaint textPaint = brb.I2;
                if (bd2Var2.A2()) {
                    i2 = brb.Cc;
                } else {
                    i2 = brb.Bc;
                }
                textPaint.setColor(brb.v0(i2, bd2Var2.dc));
            } else {
                brb.H2.setColor(brb.v0(brb.Vc, bd2Var2.dc));
                TextPaint textPaint2 = brb.I2;
                if (bd2Var2.A2()) {
                    i = brb.Ae;
                } else {
                    i = brb.ze;
                }
                textPaint2.setColor(brb.v0(i, bd2Var2.dc));
            }
            if (s67.n1(bd2Var2.Q5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (nmVar.x() + hm.L(30.0f));
                if (bd2Var2.h3 && !id2Var2.j) {
                    id2Var2.l = null;
                    id2Var2.n = null;
                    id2Var2.o = null;
                    bd2Var = bd2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    bd2Var2.T9 = true;
                    StaticLayout staticLayout = bd2Var2.e3;
                    StaticLayout staticLayout2 = bd2Var2.x3;
                    f = 1.0f;
                    boolean z = false;
                    if (id2Var2.j) {
                        float f9 = id2Var2.m;
                        String str = id2Var2.l;
                        staticLayout = id2Var2.n;
                        StaticLayout staticLayout3 = id2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - id2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (s67.n1(bd2Var2.Q5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = nd6.C(Math.abs(s67.n1(bd2Var2.Q5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - bd2Var2.Q5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - bd2Var2.Q5.k.date) / s67.n1(bd2Var2.Q5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(nmVar.w() - hm.L(43.0f), x - hm.L(15.0f), nmVar.w() - hm.L(13.0f), hm.L(15.0f) + x);
                    if (bd2Var2.Q5.O3()) {
                        Paint paint = brb.l2;
                        int i4 = brb.Mb;
                        paint.setColor(brb.v0(i4, bd2Var2.dc));
                        brb.F2.setColor(brb.v0(i4, bd2Var2.dc));
                    } else {
                        Paint paint2 = brb.l2;
                        int i5 = brb.ud;
                        paint2.setColor(brb.v0(i5, bd2Var2.dc));
                        brb.F2.setColor(brb.v0(i5, bd2Var2.dc));
                    }
                    int alpha = brb.H2.getAlpha();
                    int alpha2 = brb.I2.getAlpha();
                    int alpha3 = brb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        brb.H2.setAlpha((int) (alpha * f10));
                        brb.I2.setAlpha((int) (alpha2 * f10));
                        brb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-hm.L(50.0f)) * id2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    brb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), hm.L(15.0f), brb.l2);
                    brb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    bd2Var = bd2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, brb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = bd2Var.getContext().getResources().getDrawable(2131231133).mutate();
                        }
                        if (brb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = brb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        id2Var = id2Var2;
                        f6 = abs;
                        this.f.setBounds(bq1.A(2, (int) rectF3.centerX(), this.f), bq1.y(2, (int) rectF3.centerY(), this.f), bq1.w(2, (int) rectF3.centerX(), this.f), bq1.i(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        id2Var = id2Var2;
                        f6 = abs;
                        float measureText = brb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), hm.L(4.0f) + x, brb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(nmVar.L0 + hm.L(10.0f), nmVar.x() + hm.L(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, hm.L(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        brb.H2.setAlpha(alpha);
                        brb.I2.setAlpha(alpha2);
                        brb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    id2 id2Var3 = id2Var;
                    id2Var3.m = f6;
                    id2Var3.l = C;
                    id2Var3.n = staticLayout5;
                    id2Var3.o = staticLayout4;
                }
                if (nmVar.G()) {
                    f8 = f;
                } else {
                    f8 = nmVar.i1;
                }
                if (f8 > 0.0f) {
                    if (nmVar.E() || nmVar.G()) {
                        int L = (int) (((nmVar.N0 / f3) + nmVar.L0) - hm.L(31.0f));
                        int L2 = (int) ((((nmVar.O0 / f3) + nmVar.M0) - hm.L(38.0f)) - ((f - r53.k.getInterpolation(f8)) * hm.L(16.0f)));
                        oz6 oz6Var = bd2Var.fc;
                        Drawable drawable2 = (Drawable) oz6Var.c;
                        if (drawable2 == null) {
                            drawable2 = b10.e((Context) oz6Var.b, 2131231639);
                            oz6Var.c = drawable2;
                        }
                        jg0.s(L, L2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(hm.L(5.0f) + L, hm.L(5.0f) + L2, hm.L(52.0f), hm.L(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(nmVar.L0 + hm.L(6.0f), nmVar.x() + hm.L(8.0f));
            bd2Var2.e3.draw(canvas);
            if (bd2Var2.x3 != null) {
                canvas.translate(0.0f, hm.L(21.0f));
                bd2Var2.x3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
