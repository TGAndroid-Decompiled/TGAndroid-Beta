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
public final class qd2 {
    public final md2 a;
    public int b;
    public zk2 c;
    public String d;
    public b4d e;
    public Drawable f;
    public int g = -1;

    public qd2(md2 md2Var) {
        this.a = md2Var;
    }

    public final void a(Canvas canvas) {
        md2 md2Var = this.a;
        vl vlVar = md2Var.U0;
        p17 p17Var = md2Var.ic;
        Drawable drawable = (Drawable) p17Var.d;
        if (drawable == null) {
            drawable = a10.e((Context) p17Var.b, 2131231653);
            p17Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) dq1.z(vlVar.N0, intrinsicWidth, 2.0f, vlVar.L0);
        int interpolation = (int) ((((vlVar.O0 / 2.0f) - intrinsicHeight) + vlVar.M0) - ((1.0f - k63.k.getInterpolation(vlVar.i1)) * pl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, vlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (vlVar.i1 < 1.0f) {
            md2Var.invalidate();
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
        md2 md2Var;
        ImageReceiver imageReceiver;
        td2 td2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        md2 md2Var2 = this.a;
        int i3 = md2Var2.d6;
        ImageReceiver imageReceiver2 = md2Var2.I7;
        td2 td2Var2 = md2Var2.yb;
        RectF rectF2 = md2Var2.f4;
        vl vlVar = md2Var2.U0;
        if (md2Var2.h3 != null) {
            if (md2Var2.T5.P3()) {
                wtb.H2.setColor(wtb.v0(wtb.Wc, md2Var2.gc));
                TextPaint textPaint = wtb.I2;
                if (md2Var2.A2()) {
                    i2 = wtb.Cc;
                } else {
                    i2 = wtb.Bc;
                }
                textPaint.setColor(wtb.v0(i2, md2Var2.gc));
            } else {
                wtb.H2.setColor(wtb.v0(wtb.Vc, md2Var2.gc));
                TextPaint textPaint2 = wtb.I2;
                if (md2Var2.A2()) {
                    i = wtb.Ae;
                } else {
                    i = wtb.ze;
                }
                textPaint2.setColor(wtb.v0(i, md2Var2.gc));
            }
            if (u87.o1(md2Var2.T5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (vlVar.x() + pl.M(30.0f));
                if (md2Var2.k3 && !td2Var2.j) {
                    td2Var2.l = null;
                    td2Var2.n = null;
                    td2Var2.o = null;
                    md2Var = md2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    md2Var2.W9 = true;
                    StaticLayout staticLayout = md2Var2.h3;
                    StaticLayout staticLayout2 = md2Var2.A3;
                    f = 1.0f;
                    boolean z = false;
                    if (td2Var2.j) {
                        float f9 = td2Var2.m;
                        String str = td2Var2.l;
                        staticLayout = td2Var2.n;
                        StaticLayout staticLayout3 = td2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - td2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (u87.o1(md2Var2.T5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = qf6.C(Math.abs(u87.o1(md2Var2.T5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - md2Var2.T5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - md2Var2.T5.k.date) / u87.o1(md2Var2.T5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(vlVar.w() - pl.M(43.0f), x - pl.M(15.0f), vlVar.w() - pl.M(13.0f), pl.M(15.0f) + x);
                    if (md2Var2.T5.P3()) {
                        Paint paint = wtb.l2;
                        int i4 = wtb.Mb;
                        paint.setColor(wtb.v0(i4, md2Var2.gc));
                        wtb.F2.setColor(wtb.v0(i4, md2Var2.gc));
                    } else {
                        Paint paint2 = wtb.l2;
                        int i5 = wtb.ud;
                        paint2.setColor(wtb.v0(i5, md2Var2.gc));
                        wtb.F2.setColor(wtb.v0(i5, md2Var2.gc));
                    }
                    int alpha = wtb.H2.getAlpha();
                    int alpha2 = wtb.I2.getAlpha();
                    int alpha3 = wtb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        wtb.H2.setAlpha((int) (alpha * f10));
                        wtb.I2.setAlpha((int) (alpha2 * f10));
                        wtb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-pl.M(50.0f)) * td2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    wtb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), pl.M(15.0f), wtb.l2);
                    wtb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    md2Var = md2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, wtb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = md2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (wtb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = wtb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        td2Var = td2Var2;
                        f6 = abs;
                        this.f.setBounds(dq1.A(2, (int) rectF3.centerX(), this.f), dq1.y(2, (int) rectF3.centerY(), this.f), dq1.w(2, (int) rectF3.centerX(), this.f), dq1.j(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        td2Var = td2Var2;
                        f6 = abs;
                        float measureText = wtb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), pl.M(4.0f) + x, wtb.F2);
                        canvas.restore();
                    }
                    if (staticLayout5 != null && staticLayout4 != null) {
                        canvas.save();
                        canvas.translate(vlVar.L0 + pl.M(10.0f), vlVar.x() + pl.M(10.0f));
                        staticLayout5.draw(canvas);
                        canvas.translate(0.0f, pl.M(23.0f));
                        staticLayout4.draw(canvas);
                        canvas.restore();
                    }
                    if (i6 != 0) {
                        wtb.H2.setAlpha(alpha);
                        wtb.I2.setAlpha(alpha2);
                        wtb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    td2 td2Var3 = td2Var;
                    td2Var3.m = f6;
                    td2Var3.l = C;
                    td2Var3.n = staticLayout5;
                    td2Var3.o = staticLayout4;
                }
                if (vlVar.G()) {
                    f8 = f;
                } else {
                    f8 = vlVar.i1;
                }
                if (f8 > 0.0f) {
                    if (vlVar.E() || vlVar.G()) {
                        int M = (int) (((vlVar.N0 / f3) + vlVar.L0) - pl.M(31.0f));
                        int M2 = (int) ((((vlVar.O0 / f3) + vlVar.M0) - pl.M(38.0f)) - ((f - k63.k.getInterpolation(f8)) * pl.M(16.0f)));
                        p17 p17Var = md2Var.ic;
                        Drawable drawable2 = (Drawable) p17Var.c;
                        if (drawable2 == null) {
                            drawable2 = a10.e((Context) p17Var.b, 2131231641);
                            p17Var.c = drawable2;
                        }
                        hg0.s(M, M2, drawable2);
                        float f11 = f8 * 5.0f;
                        drawable2.setAlpha((int) (Math.min(f, f11) * f2));
                        drawable2.draw(canvas);
                        ImageReceiver imageReceiver3 = imageReceiver;
                        imageReceiver3.i0(pl.M(5.0f) + M, pl.M(5.0f) + M2, pl.M(52.0f), pl.M(52.0f));
                        imageReceiver3.setAlpha(Math.min(1.0f, f11));
                        imageReceiver3.h(canvas, null);
                        return;
                    }
                    return;
                }
                return;
            }
            canvas.save();
            canvas.translate(vlVar.L0 + pl.M(6.0f), vlVar.x() + pl.M(8.0f));
            md2Var2.h3.draw(canvas);
            if (md2Var2.A3 != null) {
                canvas.translate(0.0f, pl.M(21.0f));
                md2Var2.A3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
