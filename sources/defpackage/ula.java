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
import org.telegram.tgnet.TLRPC;
public final class ula extends Drawable implements jz, nv7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final qm[] f;
    public final tub h;
    public final RectF n;
    public final boolean r;
    public final gn s;
    public boolean w;
    public boolean x;
    public gb9 y;

    public ula(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new qm[2];
        this.n = new RectF();
        this.s = new gn(new tla(this, (byte) 1), 320L, f73.h, 0);
        this.r = true;
        int i = cyb.X5;
        paint.setColor(cyb.v0(null, i, false));
        paint2.setColor(cyb.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), cyb.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
        imageReceiver.q0(bm.M(16.0f));
        TLRPC.PhotoSize x = wf4.x(document.thumbs, 120, false, null, false);
        imageReceiver2.Z(st5.b(document), "120_120", st5.c(x, document), "120_120", ks3.d(document.thumbs, cyb.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new tub(rlc.r(user), 14.0f, null);
    }

    @Override
    public final void a(gb9 gb9Var) {
        this.y = gb9Var;
        this.d.p0(gb9Var);
        this.c.p0(gb9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        rv7.f(dlc.t0).n(this, rv7.E1);
        qm[] qmVarArr = this.f;
        qm qmVar = qmVarArr[0];
        if (qmVar != null) {
            qmVar.o(this.y);
        }
        qm qmVar2 = qmVarArr[1];
        if (qmVar2 != null) {
            qmVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        rv7.f(dlc.t0).b(this, rv7.E1);
        qm[] qmVarArr = this.f;
        qm qmVar = qmVarArr[0];
        if (qmVar != null) {
            qmVar.b(this.y);
        }
        qm qmVar2 = qmVarArr[1];
        if (qmVar2 != null) {
            qmVar2.b(this.y);
        }
    }

    public final void d() {
        qm qmVar;
        TLRPC.TL_messages_stickerSet n0 = py6.d0(dlc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            qm[] qmVarArr = this.f;
            qm qmVar2 = qmVarArr[i];
            if (qmVar2 != null) {
                qmVar2.o(this.y);
            }
            qmVarArr[this.e] = qm.l(dlc.t0, 9, document);
            qmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (qmVar = qmVarArr[this.e]) != null) {
                qmVar.b(this.y);
            }
            bm.g3(new tla(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.D0 && this.w && this.x) {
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
        qm qmVar;
        qm qmVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = cyb.v0(null, cyb.X5, false);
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
        float M = (bm.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = bm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(rectF.left, rectF.top, bm.M(32.0f), bm.M(32.0f));
        imageReceiver.h(canvas, null);
        this.h.c(bm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, cyb.v0(null, cyb.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - bm.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), bm.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M3 - bm.M(16.0f), rectF.centerY() - bm.M(16.0f), bm.M(32.0f), bm.M(32.0f));
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - bm.M(30.66f)), (int) (rectF.centerY() - bm.M(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        qm[] qmVarArr = this.f;
        if (i3 < 0 && (qmVar2 = qmVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * bm.M(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, bm.M(12.0f), bm.M(12.0f));
            qmVar2.setBounds(0, 0, bm.M(24.0f), bm.M(24.0f));
            qmVar2.setAlpha((int) (f5 * 255.0f));
            qmVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (qmVar = qmVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * bm.M(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, bm.M(f3), bm.M(f3));
            qmVar.setBounds(0, 0, bm.M(f), bm.M(f));
            qmVar.setAlpha((int) (e * f4));
            qmVar.draw(canvas);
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

    public ula(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new qm[2];
        this.n = new RectF();
        this.s = new gn(new tla(this, (byte) 1), 320L, f73.h, 0);
        this.r = false;
        int i = cyb.X5;
        paint.setColor(cyb.v0(null, i, false));
        paint2.setColor(cyb.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), cyb.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
        imageReceiver.q0(bm.M(16.0f));
        d();
        this.h = new tub(rlc.r(user), 14.0f, null);
    }
}
