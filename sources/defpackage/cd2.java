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
public final class cd2 {
    public final yc2 a;
    public int b;
    public lk2 c;
    public String d;
    public b3d e;
    public Drawable f;
    public int g = -1;

    public cd2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final void a(Canvas canvas) {
        yc2 yc2Var = this.a;
        ml mlVar = yc2Var.U0;
        v07 v07Var = yc2Var.fc;
        Drawable drawable = (Drawable) v07Var.d;
        if (drawable == null) {
            drawable = m00.e((Context) v07Var.b, 2131231653);
            v07Var.d = drawable;
        }
        int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
        int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.8f);
        int z = (int) pp1.z(mlVar.N0, intrinsicWidth, 2.0f, mlVar.L0);
        int interpolation = (int) ((((mlVar.O0 / 2.0f) - intrinsicHeight) + mlVar.M0) - ((1.0f - q53.k.getInterpolation(mlVar.i1)) * gl.M(16.0f)));
        drawable.setAlpha((int) (Math.min(1.0f, mlVar.i1 * 5.0f) * 255.0f));
        drawable.setBounds(z, interpolation, intrinsicWidth + z, intrinsicHeight + interpolation);
        drawable.draw(canvas);
        if (mlVar.i1 < 1.0f) {
            yc2Var.invalidate();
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
        yc2 yc2Var;
        ImageReceiver imageReceiver;
        fd2 fd2Var;
        float f6;
        float f7;
        float f8;
        int i2;
        yc2 yc2Var2 = this.a;
        int i3 = yc2Var2.a6;
        ImageReceiver imageReceiver2 = yc2Var2.F7;
        fd2 fd2Var2 = yc2Var2.vb;
        RectF rectF2 = yc2Var2.c4;
        ml mlVar = yc2Var2.U0;
        if (yc2Var2.e3 != null) {
            if (yc2Var2.Q5.O3()) {
                ctb.H2.setColor(ctb.v0(ctb.Wc, yc2Var2.dc));
                TextPaint textPaint = ctb.I2;
                if (yc2Var2.A2()) {
                    i2 = ctb.Cc;
                } else {
                    i2 = ctb.Bc;
                }
                textPaint.setColor(ctb.v0(i2, yc2Var2.dc));
            } else {
                ctb.H2.setColor(ctb.v0(ctb.Vc, yc2Var2.dc));
                TextPaint textPaint2 = ctb.I2;
                if (yc2Var2.A2()) {
                    i = ctb.Ae;
                } else {
                    i = ctb.ze;
                }
                textPaint2.setColor(ctb.v0(i, yc2Var2.dc));
            }
            if (a87.n1(yc2Var2.Q5.k) instanceof TLRPC.TL_messageMediaGeoLive) {
                int x = (int) (mlVar.x() + gl.M(30.0f));
                if (yc2Var2.h3 && !fd2Var2.j) {
                    fd2Var2.l = null;
                    fd2Var2.n = null;
                    fd2Var2.o = null;
                    yc2Var = yc2Var2;
                    imageReceiver = imageReceiver2;
                    f3 = 2.0f;
                    f = 1.0f;
                    f2 = 255.0f;
                } else {
                    yc2Var2.T9 = true;
                    StaticLayout staticLayout = yc2Var2.e3;
                    StaticLayout staticLayout2 = yc2Var2.x3;
                    f = 1.0f;
                    boolean z = false;
                    if (fd2Var2.j) {
                        float f9 = fd2Var2.m;
                        String str = fd2Var2.l;
                        staticLayout = fd2Var2.n;
                        StaticLayout staticLayout3 = fd2Var2.o;
                        f2 = 255.0f;
                        abs = f9;
                        f4 = 1.0f - fd2Var2.L1;
                        C = str;
                        staticLayout2 = staticLayout3;
                        f3 = 2.0f;
                    } else {
                        f2 = 255.0f;
                        if (a87.n1(yc2Var2.Q5.k).period == Integer.MAX_VALUE) {
                            C = "";
                            f4 = 1.0f;
                            abs = 1.0f;
                            f3 = 2.0f;
                            z = true;
                        } else {
                            f3 = 2.0f;
                            C = ve6.C(Math.abs(a87.n1(yc2Var2.Q5.k).period - (ConnectionsManager.getInstance(i3).getCurrentTime() - yc2Var2.Q5.k.date)));
                            abs = 1.0f - (Math.abs(ConnectionsManager.getInstance(i3).getCurrentTime() - yc2Var2.Q5.k.date) / a87.n1(yc2Var2.Q5.k).period);
                            f4 = 1.0f;
                        }
                    }
                    float f10 = f4;
                    rectF2.set(mlVar.w() - gl.M(43.0f), x - gl.M(15.0f), mlVar.w() - gl.M(13.0f), gl.M(15.0f) + x);
                    if (yc2Var2.Q5.O3()) {
                        Paint paint = ctb.l2;
                        int i4 = ctb.Mb;
                        paint.setColor(ctb.v0(i4, yc2Var2.dc));
                        ctb.F2.setColor(ctb.v0(i4, yc2Var2.dc));
                    } else {
                        Paint paint2 = ctb.l2;
                        int i5 = ctb.ud;
                        paint2.setColor(ctb.v0(i5, yc2Var2.dc));
                        ctb.F2.setColor(ctb.v0(i5, yc2Var2.dc));
                    }
                    int alpha = ctb.H2.getAlpha();
                    int alpha2 = ctb.I2.getAlpha();
                    int alpha3 = ctb.F2.getAlpha();
                    int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
                    if (i6 != 0) {
                        f5 = 50.0f;
                        rectF = rectF2;
                        ctb.H2.setAlpha((int) (alpha * f10));
                        ctb.I2.setAlpha((int) (alpha2 * f10));
                        ctb.F2.setAlpha((int) (alpha3 * f10));
                        canvas.save();
                        canvas.translate(0.0f, (-gl.M(50.0f)) * fd2Var2.L1);
                    } else {
                        rectF = rectF2;
                        f5 = 50.0f;
                    }
                    ctb.l2.setAlpha((int) (f10 * f5));
                    StaticLayout staticLayout4 = staticLayout2;
                    canvas.drawCircle(rectF.centerX(), rectF.centerY(), gl.M(15.0f), ctb.l2);
                    ctb.l2.setAlpha((int) (f10 * f2));
                    StaticLayout staticLayout5 = staticLayout;
                    yc2Var = yc2Var2;
                    imageReceiver = imageReceiver2;
                    RectF rectF3 = rectF;
                    canvas.drawArc(rectF3, -90.0f, abs * (-360.0f), false, ctb.l2);
                    if (z) {
                        if (this.f == null) {
                            this.f = yc2Var.getContext().getResources().getDrawable(2131231135).mutate();
                        }
                        if (ctb.F2.getColor() != this.g) {
                            Drawable drawable = this.f;
                            int color = ctb.F2.getColor();
                            this.g = color;
                            drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                        }
                        fd2Var = fd2Var2;
                        f6 = abs;
                        this.f.setBounds(pp1.A(2, (int) rectF3.centerX(), this.f), pp1.y(2, (int) rectF3.centerY(), this.f), pp1.w(2, (int) rectF3.centerX(), this.f), pp1.i(2, (int) rectF3.centerY(), this.f));
                        this.f.draw(canvas);
                    } else {
                        fd2Var = fd2Var2;
                        f6 = abs;
                        float measureText = ctb.F2.measureText(C);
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
                        canvas.drawText(C, rectF3.centerX() - (measureText / f3), gl.M(4.0f) + x, ctb.F2);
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
                        ctb.H2.setAlpha(alpha);
                        ctb.I2.setAlpha(alpha2);
                        ctb.F2.setAlpha(alpha3);
                        canvas.restore();
                    }
                    fd2 fd2Var3 = fd2Var;
                    fd2Var3.m = f6;
                    fd2Var3.l = C;
                    fd2Var3.n = staticLayout5;
                    fd2Var3.o = staticLayout4;
                }
                if (mlVar.G()) {
                    f8 = f;
                } else {
                    f8 = mlVar.i1;
                }
                if (f8 > 0.0f) {
                    if (mlVar.E() || mlVar.G()) {
                        int M = (int) (((mlVar.N0 / f3) + mlVar.L0) - gl.M(31.0f));
                        int M2 = (int) ((((mlVar.O0 / f3) + mlVar.M0) - gl.M(38.0f)) - ((f - q53.k.getInterpolation(f8)) * gl.M(16.0f)));
                        v07 v07Var = yc2Var.fc;
                        Drawable drawable2 = (Drawable) v07Var.c;
                        if (drawable2 == null) {
                            drawable2 = m00.e((Context) v07Var.b, 2131231641);
                            v07Var.c = drawable2;
                        }
                        tf0.s(M, M2, drawable2);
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
            yc2Var2.e3.draw(canvas);
            if (yc2Var2.x3 != null) {
                canvas.translate(0.0f, gl.M(21.0f));
                yc2Var2.x3.draw(canvas);
            }
            canvas.restore();
        }
    }
}
