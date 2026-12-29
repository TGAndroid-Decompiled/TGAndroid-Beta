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
public final class oma extends Drawable implements zz, ax7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final cn[] f;
    public final mie h;
    public final RectF n;
    public final boolean r;
    public final sn s;
    public boolean w;
    public boolean x;
    public lc9 y;

    public oma(k2d k2dVar, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new cn[2];
        this.n = new RectF();
        this.s = new sn(new nma(this, (byte) 1), 320L, i63.h, 0);
        this.r = true;
        int i = yle.X5;
        paint.setColor(yle.v0(null, i, false));
        paint2.setColor(yle.v0(null, i, false));
        paint2.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(2.0f), yle.q1(0.18f, -16777216));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        imageReceiver.S(k2dVar, sd0Var, null);
        imageReceiver.o0(nm.M(16.0f));
        TLRPC.PhotoSize y = pg4.y(document.thumbs, 120, false, null, false);
        imageReceiver2.X(au5.b(document), "120_120", au5.c(y, document), "120_120", bt3.d(document.thumbs, yle.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new mie(faf.r(k2dVar), 14.0f, null);
    }

    @Override
    public final void a(lc9 lc9Var) {
        this.y = lc9Var;
        this.d.n0(lc9Var);
        this.c.n0(lc9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        ex7.f(t9f.w0).n(this, ex7.E1);
        cn[] cnVarArr = this.f;
        cn cnVar = cnVarArr[0];
        if (cnVar != null) {
            cnVar.o(this.y);
        }
        cn cnVar2 = cnVarArr[1];
        if (cnVar2 != null) {
            cnVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        ex7.f(t9f.w0).b(this, ex7.E1);
        cn[] cnVarArr = this.f;
        cn cnVar = cnVarArr[0];
        if (cnVar != null) {
            cnVar.b(this.y);
        }
        cn cnVar2 = cnVarArr[1];
        if (cnVar2 != null) {
            cnVar2.b(this.y);
        }
    }

    public final void d() {
        cn cnVar;
        TLRPC.TL_messages_stickerSet o0 = zz6.e0(t9f.w0).o0(new TLObject(), false);
        if (o0 != null && !o0.documents.isEmpty()) {
            TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            cn[] cnVarArr = this.f;
            cn cnVar2 = cnVarArr[i];
            if (cnVar2 != null) {
                cnVar2.o(this.y);
            }
            cnVarArr[this.e] = cn.l(t9f.w0, 9, document);
            cnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (cnVar = cnVarArr[this.e]) != null) {
                cnVar.b(this.y);
            }
            nm.i3(new nma(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.D0 && this.w && this.x) {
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
        cn cnVar;
        cn cnVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = yle.v0(null, yle.X5, false);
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
        float M = (nm.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = nm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(rectF.left, rectF.top, nm.M(32.0f), nm.M(32.0f));
        imageReceiver.g(canvas);
        this.h.c(nm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, yle.v0(null, yle.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - nm.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), nm.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.g0(M3 - nm.M(16.0f), rectF.centerY() - nm.M(16.0f), nm.M(32.0f), nm.M(32.0f));
            imageReceiver2.g(canvas);
            return;
        }
        float f5 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - nm.M(30.66f)), (int) (rectF.centerY() - nm.M(12.0f)));
        int i3 = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        int i4 = -1;
        cn[] cnVarArr = this.f;
        if (i3 < 0 && (cnVar2 = cnVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * nm.M(9.0f) * f5);
            float f6 = 1.0f - f5;
            f2 = 1.0f;
            float f7 = (f6 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f7, f7, nm.M(12.0f), nm.M(12.0f));
            cnVar2.setBounds(0, 0, nm.M(24.0f), nm.M(24.0f));
            cnVar2.setAlpha((int) (f6 * 255.0f));
            cnVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (f5 > 0.0f && (cnVar = cnVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - f5) * nm.M(9.0f) * i4);
            float f8 = (0.4f * f5) + 0.6f;
            canvas.scale(f8, f8, nm.M(f3), nm.M(f3));
            cnVar.setBounds(0, 0, nm.M(f), nm.M(f));
            cnVar.setAlpha((int) (f5 * f4));
            cnVar.draw(canvas);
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

    public oma(k2d k2dVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new cn[2];
        this.n = new RectF();
        this.s = new sn(new nma(this, (byte) 1), 320L, i63.h, 0);
        this.r = false;
        int i = yle.X5;
        paint.setColor(yle.v0(null, i, false));
        paint2.setColor(yle.v0(null, i, false));
        paint2.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(2.0f), yle.q1(0.18f, -16777216));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(k2dVar);
        imageReceiver.S(k2dVar, sd0Var, null);
        imageReceiver.o0(nm.M(16.0f));
        d();
        this.h = new mie(faf.r(k2dVar), 14.0f, null);
    }
}
