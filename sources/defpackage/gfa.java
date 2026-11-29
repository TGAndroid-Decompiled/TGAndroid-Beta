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
public final class gfa extends Drawable implements zy, kp7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final wm[] f;
    public final qnb h;
    public final RectF n;
    public final boolean r;
    public final mn s;
    public boolean w;
    public boolean x;
    public t49 y;

    public gfa(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new wm[2];
        this.n = new RectF();
        this.s = new mn(new ffa(this, (byte) 1), 320L, r53.h, 0);
        this.r = true;
        int i = brb.d6;
        paint.setColor(brb.w0(null, i, false));
        paint2.setColor(brb.w0(null, i, false));
        paint2.setShadowLayer(hm.L(2.33f), 0.0f, hm.L(2.0f), brb.p1(0.18f, -16777216));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        imageReceiver.U(user, rc0Var, null);
        imageReceiver.q0(hm.L(16.0f));
        TLRPC.PhotoSize w = ad4.w(document.thumbs, 120, false, null, false);
        imageReceiver2.Z(ep5.b(document), "120_120", ep5.c(w, document), "120_120", sq3.d(document.thumbs, brb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new qnb(nec.r(user), 14.0f, null);
    }

    @Override
    public final void a(t49 t49Var) {
        this.y = t49Var;
        this.d.p0(t49Var);
        this.c.p0(t49Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        op7.f(aec.t0).n(this, op7.C1);
        wm[] wmVarArr = this.f;
        wm wmVar = wmVarArr[0];
        if (wmVar != null) {
            wmVar.o(this.y);
        }
        wm wmVar2 = wmVarArr[1];
        if (wmVar2 != null) {
            wmVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        op7.f(aec.t0).b(this, op7.C1);
        wm[] wmVarArr = this.f;
        wm wmVar = wmVarArr[0];
        if (wmVar != null) {
            wmVar.b(this.y);
        }
        wm wmVar2 = wmVarArr[1];
        if (wmVar2 != null) {
            wmVar2.b(this.y);
        }
    }

    public final void d() {
        wm wmVar;
        TLRPC.TL_messages_stickerSet n0 = iu6.d0(aec.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            wm[] wmVarArr = this.f;
            wm wmVar2 = wmVarArr[i];
            if (wmVar2 != null) {
                wmVar2.o(this.y);
            }
            wmVarArr[this.e] = wm.l(aec.t0, 9, document);
            wmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.Fi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (wmVar = wmVarArr[this.e]) != null) {
                wmVar.b(this.y);
            }
            hm.d3(new ffa(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.B0 && this.w && this.x) {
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
        wm wmVar;
        wm wmVar2;
        int i2;
        Rect bounds = getBounds();
        int w0 = brb.w0(null, brb.d6, false);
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
        float L = (hm.L((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float L2 = hm.L(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - L, bounds.centerY() - L2, bounds.centerX() + L, bounds.centerY() + L2);
        canvas.drawRoundRect(rectF, L2, L2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(rectF.left, rectF.top, hm.L(32.0f), hm.L(32.0f));
        imageReceiver.h(canvas, null);
        this.h.c(hm.L(36.0f) + rectF.left, rectF.centerY(), 1.0f, brb.w0(null, brb.G6, false), canvas);
        if (z) {
            float L3 = rectF.right - hm.L(22.66f);
            canvas.drawCircle(L3, rectF.centerY(), hm.L(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(L3 - hm.L(16.0f), rectF.centerY() - hm.L(16.0f), hm.L(32.0f), hm.L(32.0f));
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - hm.L(30.66f)), (int) (rectF.centerY() - hm.L(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        wm[] wmVarArr = this.f;
        if (i3 < 0 && (wmVar2 = wmVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * hm.L(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, hm.L(12.0f), hm.L(12.0f));
            wmVar2.setBounds(0, 0, hm.L(24.0f), hm.L(24.0f));
            wmVar2.setAlpha((int) (f5 * 255.0f));
            wmVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (wmVar = wmVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * hm.L(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, hm.L(f3), hm.L(f3));
            wmVar.setBounds(0, 0, hm.L(f), hm.L(f));
            wmVar.setAlpha((int) (e * f4));
            wmVar.draw(canvas);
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

    public gfa(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new wm[2];
        this.n = new RectF();
        this.s = new mn(new ffa(this, (byte) 1), 320L, r53.h, 0);
        this.r = false;
        int i = brb.d6;
        paint.setColor(brb.w0(null, i, false));
        paint2.setColor(brb.w0(null, i, false));
        paint2.setShadowLayer(hm.L(2.33f), 0.0f, hm.L(2.0f), brb.p1(0.18f, -16777216));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        imageReceiver.U(user, rc0Var, null);
        imageReceiver.q0(hm.L(16.0f));
        d();
        this.h = new qnb(nec.r(user), 14.0f, null);
    }
}
