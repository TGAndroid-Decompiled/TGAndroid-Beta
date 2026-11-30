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
public final class gga extends Drawable implements yx, hq7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final wl[] f;
    public final mob h;
    public final RectF n;
    public final boolean r;
    public final mm s;
    public boolean w;
    public boolean x;
    public s59 y;

    public gga(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new wl[2];
        this.n = new RectF();
        this.s = new mm(new fga(this, (byte) 1), 320L, v43.h, 0);
        this.r = true;
        int i = xrb.d6;
        paint.setColor(xrb.w0(null, i, false));
        paint2.setColor(xrb.w0(null, i, false));
        paint2.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(2.0f), xrb.p1(0.18f, -16777216));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
        imageReceiver.q0(hl.M(16.0f));
        TLRPC.PhotoSize x = zc4.x(document.thumbs, 120, false, null, false);
        imageReceiver2.Z(mp5.b(document), "120_120", mp5.c(x, document), "120_120", yp3.d(document.thumbs, xrb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new mob(jfc.r(user), 14.0f, null);
    }

    @Override
    public final void a(s59 s59Var) {
        this.y = s59Var;
        this.d.p0(s59Var);
        this.c.p0(s59Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        lq7.f(wec.t0).n(this, lq7.C1);
        wl[] wlVarArr = this.f;
        wl wlVar = wlVarArr[0];
        if (wlVar != null) {
            wlVar.o(this.y);
        }
        wl wlVar2 = wlVarArr[1];
        if (wlVar2 != null) {
            wlVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        lq7.f(wec.t0).b(this, lq7.C1);
        wl[] wlVarArr = this.f;
        wl wlVar = wlVarArr[0];
        if (wlVar != null) {
            wlVar.b(this.y);
        }
        wl wlVar2 = wlVarArr[1];
        if (wlVar2 != null) {
            wlVar2.b(this.y);
        }
    }

    public final void d() {
        wl wlVar;
        TLRPC.TL_messages_stickerSet n0 = qu6.d0(wec.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            wl[] wlVarArr = this.f;
            wl wlVar2 = wlVarArr[i];
            if (wlVar2 != null) {
                wlVar2.o(this.y);
            }
            wlVarArr[this.e] = wl.l(wec.t0, 9, document);
            wlVarArr[this.e].setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.Fi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (wlVar = wlVarArr[this.e]) != null) {
                wlVar.b(this.y);
            }
            hl.e3(new fga(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B0 && this.w && this.x) {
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
        wl wlVar;
        wl wlVar2;
        int i2;
        Rect bounds = getBounds();
        int w0 = xrb.w0(null, xrb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != w0) {
            paint2.setColor(w0);
        }
        boolean z = this.r;
        if (z) {
            i = 48;
        } else {
            i = 28;
        }
        float M = (hl.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = hl.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(rectF.left, rectF.top, hl.M(32.0f), hl.M(32.0f));
        imageReceiver.h(canvas, null);
        this.h.c(hl.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, xrb.w0(null, xrb.G6, false), canvas);
        if (z) {
            float M3 = rectF.right - hl.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), hl.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M3 - hl.M(16.0f), rectF.centerY() - hl.M(16.0f), hl.M(32.0f), hl.M(32.0f));
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - hl.M(30.66f)), (int) (rectF.centerY() - hl.M(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        wl[] wlVarArr = this.f;
        if (i3 < 0 && (wlVar2 = wlVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * hl.M(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, hl.M(12.0f), hl.M(12.0f));
            wlVar2.setBounds(0, 0, hl.M(24.0f), hl.M(24.0f));
            wlVar2.setAlpha((int) (f5 * 255.0f));
            wlVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (wlVar = wlVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * hl.M(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, hl.M(f3), hl.M(f3));
            wlVar.setBounds(0, 0, hl.M(f), hl.M(f));
            wlVar.setAlpha((int) (e * f4));
            wlVar.draw(canvas);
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

    public gga(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new wl[2];
        this.n = new RectF();
        this.s = new mm(new fga(this, (byte) 1), 320L, v43.h, 0);
        this.r = false;
        int i = xrb.d6;
        paint.setColor(xrb.w0(null, i, false));
        paint2.setColor(xrb.w0(null, i, false));
        paint2.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(2.0f), xrb.p1(0.18f, -16777216));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
        imageReceiver.q0(hl.M(16.0f));
        d();
        this.h = new mob(jfc.r(user), 14.0f, null);
    }
}
