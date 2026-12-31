package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dga extends Drawable implements vz, ss7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final en[] f;
    public final ore h;
    public final RectF n;
    public final boolean r;
    public final un s;
    public boolean w;
    public boolean x;
    public d79 y;

    public dga(s8d s8dVar, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new en[2];
        this.n = new RectF();
        this.s = new un(new cga(this, (byte) 1), 320L, t43.h, 0);
        this.r = true;
        int i = ave.X5;
        paint.setColor(ave.v0(null, i, false));
        paint2.setColor(ave.v0(null, i, false));
        paint2.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(2.0f), ave.q1(0.18f, -16777216));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        imageReceiver.S(s8dVar, nd0Var, null);
        imageReceiver.o0(pm.M(16.0f));
        TLRPC.PhotoSize y = le4.y(document.thumbs, 120, false, null, false);
        imageReceiver2.X(tq5.c(document), "120_120", tq5.d(y, document), "120_120", lr3.d(document.thumbs, ave.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new ore(iif.r(s8dVar), 14.0f, null);
    }

    @Override
    public final void a(d79 d79Var) {
        this.y = d79Var;
        this.d.n0(d79Var);
        this.c.n0(d79Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        ws7.f(zhf.w0).n(this, ws7.E1);
        en[] enVarArr = this.f;
        en enVar = enVarArr[0];
        if (enVar != null) {
            enVar.o(this.y);
        }
        en enVar2 = enVarArr[1];
        if (enVar2 != null) {
            enVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        ws7.f(zhf.w0).b(this, ws7.E1);
        en[] enVarArr = this.f;
        en enVar = enVarArr[0];
        if (enVar != null) {
            enVar.b(this.y);
        }
        en enVar2 = enVarArr[1];
        if (enVar2 != null) {
            enVar2.b(this.y);
        }
    }

    public final void d() {
        en enVar;
        dpd o0 = cw6.e0(zhf.w0).o0(new TLObject(), false);
        if (o0 != null && !o0.documents.isEmpty()) {
            TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            en[] enVarArr = this.f;
            en enVar2 = enVarArr[i];
            if (enVar2 != null) {
                enVar2.o(this.y);
            }
            enVarArr[this.e] = en.l(zhf.w0, 9, document);
            enVarArr[this.e].setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (enVar = enVarArr[this.e]) != null) {
                enVar.b(this.y);
            }
            pm.i3(new cga(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.D0 && this.w && this.x) {
            this.w = false;
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        en enVar;
        en enVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = ave.v0(null, ave.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        if (z) {
            i = 48;
        } else {
            i = 28;
        }
        float M = (pm.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = pm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(rectF.left, rectF.top, pm.M(32.0f), pm.M(32.0f));
        imageReceiver.g(canvas);
        this.h.c(pm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, ave.v0(null, ave.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - pm.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), pm.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.g0(M3 - pm.M(16.0f), rectF.centerY() - pm.M(16.0f), pm.M(32.0f), pm.M(32.0f));
            imageReceiver2.g(canvas);
            return;
        }
        float f5 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - pm.M(30.66f)), (int) (rectF.centerY() - pm.M(12.0f)));
        int i3 = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        int i4 = -1;
        en[] enVarArr = this.f;
        if (i3 < 0 && (enVar2 = enVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * pm.M(9.0f) * f5);
            float f6 = 1.0f - f5;
            f2 = 1.0f;
            float f7 = (f6 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f7, f7, pm.M(12.0f), pm.M(12.0f));
            enVar2.setBounds(0, 0, pm.M(24.0f), pm.M(24.0f));
            enVar2.setAlpha((int) (f6 * 255.0f));
            enVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (f5 > 0.0f && (enVar = enVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - f5) * pm.M(9.0f) * i4);
            float f8 = (0.4f * f5) + 0.6f;
            canvas.scale(f8, f8, pm.M(f3), pm.M(f3));
            enVar.setBounds(0, 0, pm.M(f), pm.M(f));
            enVar.setAlpha((int) (f5 * f4));
            enVar.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public dga(s8d s8dVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new en[2];
        this.n = new RectF();
        this.s = new un(new cga(this, (byte) 1), 320L, t43.h, 0);
        this.r = false;
        int i = ave.X5;
        paint.setColor(ave.v0(null, i, false));
        paint2.setColor(ave.v0(null, i, false));
        paint2.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(2.0f), ave.q1(0.18f, -16777216));
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        imageReceiver.S(s8dVar, nd0Var, null);
        imageReceiver.o0(pm.M(16.0f));
        d();
        this.h = new ore(iif.r(s8dVar), 14.0f, null);
    }
}
