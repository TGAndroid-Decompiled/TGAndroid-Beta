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
public final class vta extends Drawable implements oz, r18 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final rm[] f;
    public final y2c h;
    public final RectF n;
    public final boolean r;
    public final hn s;
    public boolean w;
    public boolean x;
    public ei9 y;

    public vta(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new rm[2];
        this.n = new RectF();
        this.s = new hn(new uta(this, (byte) 1), 320L, i83.h, 0);
        this.r = true;
        int i = j6c.X5;
        paint.setColor(j6c.v0(null, i, false));
        paint2.setColor(j6c.v0(null, i, false));
        paint2.setShadowLayer(cm.M(2.33f), 0.0f, cm.M(2.0f), j6c.p1(0.18f, -16777216));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        imageReceiver.T(user, ld0Var, null);
        imageReceiver.p0(cm.M(16.0f));
        TLRPC.PhotoSize x = kj4.x(document.thumbs, 120, false, null, false);
        imageReceiver2.Y(qy5.b(document), "120_120", qy5.c(x, document), "120_120", av3.d(document.thumbs, j6c.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new y2c(muc.r(user), 14.0f, null);
    }

    @Override
    public final void a(ei9 ei9Var) {
        this.y = ei9Var;
        this.d.o0(ei9Var);
        this.c.o0(ei9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        v18.f(ztc.w0).n(this, v18.E1);
        rm[] rmVarArr = this.f;
        rm rmVar = rmVarArr[0];
        if (rmVar != null) {
            rmVar.o(this.y);
        }
        rm rmVar2 = rmVarArr[1];
        if (rmVar2 != null) {
            rmVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        v18.f(ztc.w0).b(this, v18.E1);
        rm[] rmVarArr = this.f;
        rm rmVar = rmVarArr[0];
        if (rmVar != null) {
            rmVar.b(this.y);
        }
        rm rmVar2 = rmVarArr[1];
        if (rmVar2 != null) {
            rmVar2.b(this.y);
        }
    }

    public final void d() {
        rm rmVar;
        TLRPC.TL_messages_stickerSet n0 = l47.d0(ztc.w0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            rm[] rmVarArr = this.f;
            rm rmVar2 = rmVarArr[i];
            if (rmVar2 != null) {
                rmVar2.o(this.y);
            }
            rmVarArr[this.e] = rm.l(ztc.w0, 9, document);
            rmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (rmVar = rmVarArr[this.e]) != null) {
                rmVar.b(this.y);
            }
            cm.g3(new uta(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D0 && this.w && this.x) {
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
        rm rmVar;
        rm rmVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = j6c.v0(null, j6c.X5, false);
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
        float M = (cm.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = cm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(rectF.left, rectF.top, cm.M(32.0f), cm.M(32.0f));
        imageReceiver.g(canvas);
        this.h.c(cm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, j6c.v0(null, j6c.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - cm.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), cm.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.h0(M3 - cm.M(16.0f), rectF.centerY() - cm.M(16.0f), cm.M(32.0f), cm.M(32.0f));
            imageReceiver2.g(canvas);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - cm.M(30.66f)), (int) (rectF.centerY() - cm.M(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        rm[] rmVarArr = this.f;
        if (i3 < 0 && (rmVar2 = rmVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * cm.M(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, cm.M(12.0f), cm.M(12.0f));
            rmVar2.setBounds(0, 0, cm.M(24.0f), cm.M(24.0f));
            rmVar2.setAlpha((int) (f5 * 255.0f));
            rmVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (rmVar = rmVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * cm.M(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, cm.M(f3), cm.M(f3));
            rmVar.setBounds(0, 0, cm.M(f), cm.M(f));
            rmVar.setAlpha((int) (e * f4));
            rmVar.draw(canvas);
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

    public vta(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new rm[2];
        this.n = new RectF();
        this.s = new hn(new uta(this, (byte) 1), 320L, i83.h, 0);
        this.r = false;
        int i = j6c.X5;
        paint.setColor(j6c.v0(null, i, false));
        paint2.setColor(j6c.v0(null, i, false));
        paint2.setShadowLayer(cm.M(2.33f), 0.0f, cm.M(2.0f), j6c.p1(0.18f, -16777216));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        imageReceiver.T(user, ld0Var, null);
        imageReceiver.p0(cm.M(16.0f));
        d();
        this.h = new y2c(muc.r(user), 14.0f, null);
    }
}
