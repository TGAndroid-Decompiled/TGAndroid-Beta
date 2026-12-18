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
public final class ff2 {
    public final bf2 a;
    public int b;
    public wm2 c;
    public String d;
    public vid e;
    public Drawable f;
    public int g = -1;

    public ff2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final void a(Canvas canvas) {
        bf2 bf2Var = this.a;
        im imVar = bf2Var.X0;
        p97 p97Var = bf2Var.rc;
        Drawable drawable = (Drawable) p97Var.d;
        if (drawable == null) {
            drawable = y40.e((Context) p97Var.b, 2131231655);
            p97Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int x = (int) fr1.x(imVar.Q0, intrinsicWidth, 2.0f, imVar.O0);
        int interpolation = (int) ((((imVar.R0 / 2.0f) - intrinsicHeight) + imVar.P0) - ((1.0f - i83.k.getInterpolation(imVar.l1)) * cm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, imVar.l1 * 5.0f) * 255.0f));
        drawable.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (imVar.l1 < 1.0f) {
            bf2Var.invalidate();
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
        bf2 bf2Var;
        ImageReceiver imageReceiver;
        if2 if2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        bf2 bf2Var2 = this.a;
        int i3 = bf2Var2.g6;
        ImageReceiver imageReceiver2 = bf2Var2.N7;
        if2 if2Var2 = bf2Var2.Hb;
        RectF rectF2 = bf2Var2.i4;
        im imVar = bf2Var2.X0;
        if (bf2Var2.k3 != null) {
            if (bf2Var2.W5.T3()) {
                j6c.B2.setColor(j6c.u0(j6c.Qc, bf2Var2.pc));
                TextPaint textPaint = j6c.C2;
                if (bf2Var2.B2()) {
                    i2 = j6c.wc;
                } else {
                    i2 = j6c.vc;
                }
                textPaint.setColor(j6c.u0(i2, bf2Var2.pc));
            } else {
                j6c.B2.setColor(j6c.u0(j6c.Pc, bf2Var2.pc));
                TextPaint textPaint2 = j6c.C2;
                if (bf2Var2.B2()) {
                    i = j6c.ue;
                } else {
                    i = j6c.te;
                }
                textPaint2.setColor(j6c.u0(i, bf2Var2.pc));
            }
            if (ug7.o1(bf2Var2.W5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int w = (int) (imVar.w() + cm.M(30.0f));
                if (bf2Var2.n3 && !if2Var2.j) {
                    if2Var2.l = null;
                    if2Var2.n = null;
                    if2Var2.o = null;
                    bf2Var = bf2Var2;
                    imageReceiver = imageReceiver2;
                    f4 = 1.0f;
                    f2 = 2.0f;
                    f = 255.0f;
                } else {
                    bf2Var2.ba = true;
                    StaticLayout staticLayout = bf2Var2.k3;
                    StaticLayout staticLayout2 = bf2Var2.D3;
                    boolean z = false;
                    if (if2Var2.j) {
                        float f9 = if2Var2.m;
                        String str = if2Var2.l;
                        staticLayout = if2Var2.n;
                        staticLayout2 = if2Var2.o;
                        f = 255.0f;
                        abs = f9;
                        f3 = 1.0f - if2Var2.L1;
                        C = str;
                        f2 = 2.0f;
                    } else {
                        f = 255.0f;
                        if (ug7.o1(bf2Var2.W5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f3 = 1.0f;
                            abs = 1.0f;
                            f2 = 2.0f;
                            z = true;
                        } else {
                            f2 = 2.0f;
                            C = on6.C(Math.abs(ug7.o1(bf2Var2.W5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - bf2Var2.W5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - bf2Var2.W5.k.date) / ug7.o1(bf2Var2.W5.k).period);
                            f3 = 1.0f;
                        }
                    }
                    f4 = 1.0f;
                    float f10 = f3;
                    rectF2.set(imVar.v() - cm.M(43.0f), w - cm.M(15.0f), imVar.v() - cm.M(13.0f), cm.M(15.0f) + w);
                    if (bf2Var2.W5.T3()) {
                        Paint paint = j6c.f2;
                        int i4 = j6c.Gb;
                        paint.setColor(j6c.u0(i4, bf2Var2.pc));
                        j6c.z2.setColor(j6c.u0(i4, bf2Var2.pc));
                    } else {
                        Paint paint2 = j6c.f2;
                        int i5 = j6c.od;
                        paint2.setColor(j6c.u0(i5, bf2Var2.pc));
                        j6c.z2.setColor(j6c.u0(i5, bf2Var2.pc));
                    }
                    int alpha = j6c.B2.getAlpha();
                    int alpha2 = j6c.C2.getAlpha();
                    int alpha3 = j6c.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        j6c.B2.setAlpha((int) (alpha * f10));
                        j6c.C2.setAlpha((int) (alpha2 * f10));
                        j6c.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-cm.M(50.0f)) * if2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    j6c.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout3 = staticLayout;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), cm.M(15.0f), j6c.f2);
                    j6c.f2.setAlpha((int) (f10 * f));
                    StaticLayout staticLayout4 = staticLayout2;
                    bf2Var = bf2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, j6c.f2);
                    if (z) {
                        if (this.f == null) {
                            this.f = bf2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (j6c.z2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = j6c.z2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        if2Var = if2Var2;
                        f6 = abs;
                        this.f.setBounds(fr1.z(2, (int) rectF3.centerX(), this.f), fr1.y(2, (int) rectF3.centerY(), this.f), fr1.w(2, (int) rectF3.centerX(), this.f), fr1.j(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        if2Var = if2Var2;
                        f6 = abs;
                        float measureText = j6c.z2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f2), cm.M(4.0f) + w, j6c.z2);
                        canvas.restore();
                    }
                    if (staticLayout3 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(imVar.O0 + cm.M(10.0f), imVar.w() + cm.M(10.0f));
                        staticLayout3.draw(canvas);
                        canvas.translate(0.0f, cm.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        j6c.B2.setAlpha(alpha);
                        j6c.C2.setAlpha(alpha2);
                        j6c.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    if2 if2Var3 = if2Var;
                    if2Var3.m = f6;
                    if2Var3.l = C;
                    if2Var3.n = staticLayout3;
                    if2Var3.o = staticLayout4;
                }
                if (imVar.F()) {
                    f8 = f4;
                } else {
                    f8 = imVar.l1;
                }
                if (f8 > 0.0f) {
                    if (imVar.D() || imVar.F()) {
                        int M = (int) (((imVar.Q0 / f2) + imVar.O0) - cm.M(31.0f));
                        int M2 = (int) ((((imVar.R0 / f2) + imVar.P0) - cm.M(38.0f)) - ((f4 - i83.k.getInterpolation(f8)) * cm.M(16.0f)));
                        p97 p97Var = bf2Var.rc;
                        Drawable drawable2 = (Drawable) p97Var.c;
                        if (drawable2 == null) {
                            drawable2 = y40.e((Context) p97Var.b, 2131231643);
                            p97Var.c = drawable2;
                        }
                        ch0.r(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f4, f11) * f));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.h0(cm.M(5.0f) + M, cm.M(5.0f) + M2, cm.M(52.0f), cm.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.g(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(imVar.O0 + cm.M(6.0f), imVar.w() + cm.M(8.0f));
            bf2Var2.k3.draw(canvas);
            if (bf2Var2.D3 != null) {
                canvas.translate(0.0f, cm.M(21.0f));
                bf2Var2.D3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
