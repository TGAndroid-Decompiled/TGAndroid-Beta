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
public final class ce2 {
    public final yd2 a;
    public int b;
    public tl2 c;
    public String d;
    public k8d e;
    public Drawable f;
    public int g = -1;

    public ce2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final void a(Canvas canvas) {
        yd2 yd2Var = this.a;
        hm hmVar = yd2Var.U0;
        v37 v37Var = yd2Var.kc;
        Drawable drawable = (Drawable) v37Var.d;
        if (drawable == null) {
            drawable = o40.e((Context) v37Var.b, 2131231653);
            v37Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int y = (int) ds1.y(hmVar.N0, intrinsicWidth, 2.0f, hmVar.L0);
        int interpolation = (int) ((((hmVar.O0 / 2.0f) - intrinsicHeight) + hmVar.M0) - ((1.0f - f73.k.getInterpolation(hmVar.i1)) * bm.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, hmVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (hmVar.i1 < 1.0f) {
            yd2Var.invalidate();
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
        yd2 yd2Var;
        ImageReceiver imageReceiver;
        fe2 fe2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        yd2 yd2Var2 = this.a;
        int i3 = yd2Var2.d6;
        ImageReceiver imageReceiver2 = yd2Var2.K7;
        fe2 fe2Var2 = yd2Var2.Ab;
        RectF rectF2 = yd2Var2.f4;
        hm hmVar = yd2Var2.U0;
        if (yd2Var2.h3 != null) {
            if (yd2Var2.T5.Q3()) {
                cyb.B2.setColor(cyb.u0(cyb.Qc, yd2Var2.ic));
                TextPaint textPaint = cyb.C2;
                if (yd2Var2.A2()) {
                    i2 = cyb.wc;
                } else {
                    i2 = cyb.vc;
                }
                textPaint.setColor(cyb.u0(i2, yd2Var2.ic));
            } else {
                cyb.B2.setColor(cyb.u0(cyb.Pc, yd2Var2.ic));
                TextPaint textPaint2 = cyb.C2;
                if (yd2Var2.A2()) {
                    i = cyb.ue;
                } else {
                    i = cyb.te;
                }
                textPaint2.setColor(cyb.u0(i, yd2Var2.ic));
            }
            if (ab7.o1(yd2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (hmVar.x() + bm.M(30.0f));
                if (yd2Var2.k3 && !fe2Var2.j) {
                    fe2Var2.l = null;
                    fe2Var2.n = null;
                    fe2Var2.o = null;
                    yd2Var = yd2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    yd2Var2.Y9 = true;
                    StaticLayout staticLayout = yd2Var2.h3;
                    StaticLayout staticLayout2 = yd2Var2.A3;
                    f = 1.0f;
                    boolean z = false;
                    if (fe2Var2.j) {
                        float f9 = fe2Var2.m;
                        String str = fe2Var2.l;
                        staticLayout = fe2Var2.n;
                        StaticLayout staticLayout3 = fe2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - fe2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (ab7.o1(yd2Var2.T5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = hi6.C(Math.abs(ab7.o1(yd2Var2.T5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - yd2Var2.T5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - yd2Var2.T5.k.date) / ab7.o1(yd2Var2.T5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(hmVar.w() - bm.M(43.0f), x - bm.M(15.0f), hmVar.w() - bm.M(13.0f), bm.M(15.0f) + x);
                    if (yd2Var2.T5.Q3()) {
                        Paint paint = cyb.f2;
                        int i4 = cyb.Gb;
                        paint.setColor(cyb.u0(i4, yd2Var2.ic));
                        cyb.z2.setColor(cyb.u0(i4, yd2Var2.ic));
                    } else {
                        Paint paint2 = cyb.f2;
                        int i5 = cyb.od;
                        paint2.setColor(cyb.u0(i5, yd2Var2.ic));
                        cyb.z2.setColor(cyb.u0(i5, yd2Var2.ic));
                    }
                    int alpha = cyb.B2.getAlpha();
                    int alpha2 = cyb.C2.getAlpha();
                    int alpha3 = cyb.z2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        cyb.B2.setAlpha((int) (alpha * f10));
                        cyb.C2.setAlpha((int) (alpha2 * f10));
                        cyb.z2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-bm.M(50.0f)) * fe2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    cyb.f2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), bm.M(15.0f), cyb.f2);
                    cyb.f2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    yd2Var = yd2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, cyb.f2);
                    if (z) {
                        if (this.f == null) {
                            this.f = yd2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (cyb.z2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = cyb.z2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        fe2Var = fe2Var2;
                        f6 = abs;
                        this.f.setBounds(ds1.A(2, (int) rectF3.centerX(), this.f), ds1.z(2, (int) rectF3.centerY(), this.f), ds1.x(2, (int) rectF3.centerX(), this.f), ds1.m(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        fe2Var = fe2Var2;
                        f6 = abs;
                        float measureText = cyb.z2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), bm.M(4.0f) + x, cyb.z2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(hmVar.L0 + bm.M(10.0f), hmVar.x() + bm.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, bm.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        cyb.B2.setAlpha(alpha);
                        cyb.C2.setAlpha(alpha2);
                        cyb.z2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    fe2 fe2Var3 = fe2Var;
                    fe2Var3.m = f6;
                    fe2Var3.l = C;
                    fe2Var3.n = staticLayout5;
                    fe2Var3.o = staticLayout4;
                }
                if (hmVar.G()) {
                    f8 = f;
                } else {
                    f8 = hmVar.i1;
                }
                if (f8 > 0.0f) {
                    if (hmVar.E() || hmVar.G()) {
                        int M = (int) (((hmVar.N0 / f3) + hmVar.L0) - bm.M(31.0f));
                        int M2 = (int) ((((hmVar.O0 / f3) + hmVar.M0) - bm.M(38.0f)) - ((f - f73.k.getInterpolation(f8)) * bm.M(16.0f)));
                        v37 v37Var = yd2Var.kc;
                        Drawable drawable2 = (Drawable) v37Var.c;
                        if (drawable2 == null) {
                            drawable2 = o40.e((Context) v37Var.b, 2131231641);
                            v37Var.c = drawable2;
                        }
                        rg0.r(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(bm.M(5.0f) + M, bm.M(5.0f) + M2, bm.M(52.0f), bm.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(hmVar.L0 + bm.M(6.0f), hmVar.x() + bm.M(8.0f));
            yd2Var2.h3.draw(canvas);
            if (yd2Var2.A3 != null) {
                canvas.translate(0.0f, bm.M(21.0f));
                yd2Var2.A3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
