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
public final class hka extends Drawable implements iz, nu7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final pm[] f;
    public final ysb h;
    public final RectF n;
    public final boolean r;
    public final fn s;
    public boolean w;
    public boolean x;
    public ca9 y;

    public hka(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new pm[2];
        this.n = new RectF();
        this.s = new fn(new gka(this, (byte) 1), 320L, r63.h, 0);
        this.r = true;
        int i = jwb.d6;
        paint.setColor(jwb.x0(null, i, false));
        paint2.setColor(jwb.x0(null, i, false));
        paint2.setShadowLayer(am.M(2.33f), 0.0f, am.M(2.0f), jwb.r1(0.18f, -16777216));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
        imageReceiver.q0(am.M(16.0f));
        TLRPC.PhotoSize x = gf4.x(document.thumbs, 120, false, null, false);
        imageReceiver2.Z(vs5.b(document), "120_120", vs5.c(x, document), "120_120", ur3.d(document.thumbs, jwb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new ysb(rjc.r(user), 14.0f, null);
    }

    @Override
    public final void a(ca9 ca9Var) {
        this.y = ca9Var;
        this.d.p0(ca9Var);
        this.c.p0(ca9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        ru7.f(djc.t0).n(this, ru7.E1);
        pm[] pmVarArr = this.f;
        pm pmVar = pmVarArr[0];
        if (pmVar != null) {
            pmVar.o(this.y);
        }
        pm pmVar2 = pmVarArr[1];
        if (pmVar2 != null) {
            pmVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        ru7.f(djc.t0).b(this, ru7.E1);
        pm[] pmVarArr = this.f;
        pm pmVar = pmVarArr[0];
        if (pmVar != null) {
            pmVar.b(this.y);
        }
        pm pmVar2 = pmVarArr[1];
        if (pmVar2 != null) {
            pmVar2.b(this.y);
        }
    }

    public final void d() {
        pm pmVar;
        TLRPC.TL_messages_stickerSet n0 = rx6.d0(djc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            pm[] pmVarArr = this.f;
            pm pmVar2 = pmVarArr[i];
            if (pmVar2 != null) {
                pmVar2.o(this.y);
            }
            pmVarArr[this.e] = pm.l(djc.t0, 9, document);
            pmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.Di, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (pmVar = pmVarArr[this.e]) != null) {
                pmVar.b(this.y);
            }
            am.g3(new gka(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.D0 && this.w && this.x) {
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
        pm pmVar;
        pm pmVar2;
        int i2;
        Rect bounds = getBounds();
        int x0 = jwb.x0(null, jwb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != x0) {
            paint.setColor(x0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != x0) {
            paint2.setColor(x0);
        }
        boolean z = this.r;
        if (z) {
            i = 48;
        } else {
            i = 28;
        }
        float M = (am.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = am.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(rectF.left, rectF.top, am.M(32.0f), am.M(32.0f));
        imageReceiver.h(canvas, null);
        this.h.c(am.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, jwb.x0(null, jwb.G6, false), canvas);
        if (z) {
            float M3 = rectF.right - am.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), am.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M3 - am.M(16.0f), rectF.centerY() - am.M(16.0f), am.M(32.0f), am.M(32.0f));
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - am.M(30.66f)), (int) (rectF.centerY() - am.M(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        pm[] pmVarArr = this.f;
        if (i3 < 0 && (pmVar2 = pmVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * am.M(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, am.M(12.0f), am.M(12.0f));
            pmVar2.setBounds(0, 0, am.M(24.0f), am.M(24.0f));
            pmVar2.setAlpha((int) (f5 * 255.0f));
            pmVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (pmVar = pmVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * am.M(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, am.M(f3), am.M(f3));
            pmVar.setBounds(0, 0, am.M(f), am.M(f));
            pmVar.setAlpha((int) (e * f4));
            pmVar.draw(canvas);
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

    public hka(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new pm[2];
        this.n = new RectF();
        this.s = new fn(new gka(this, (byte) 1), 320L, r63.h, 0);
        this.r = false;
        int i = jwb.d6;
        paint.setColor(jwb.x0(null, i, false));
        paint2.setColor(jwb.x0(null, i, false));
        paint2.setShadowLayer(am.M(2.33f), 0.0f, am.M(2.0f), jwb.r1(0.18f, -16777216));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(user);
        imageReceiver.U(user, zc0Var, null);
        imageReceiver.q0(am.M(16.0f));
        d();
        this.h = new ysb(rjc.r(user), 14.0f, null);
    }
}
