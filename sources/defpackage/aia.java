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
public final class aia extends Drawable implements zy, as7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final em[] f;
    public final nqb h;
    public final RectF n;
    public final boolean r;
    public final um s;
    public boolean w;
    public boolean x;
    public o79 y;

    public aia(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new em[2];
        this.n = new RectF();
        this.s = new um(new zha(this, (byte) 1), 320L, k63.h, 0);
        this.r = true;
        int i = wtb.d6;
        paint.setColor(wtb.w0(null, i, false));
        paint2.setColor(wtb.w0(null, i, false));
        paint2.setShadowLayer(pl.M(2.33f), 0.0f, pl.M(2.0f), wtb.p1(0.18f, -16777216));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        imageReceiver.U(user, pc0Var, null);
        imageReceiver.q0(pl.M(16.0f));
        TLRPC.PhotoSize x = qe4.x(document.thumbs, 120, false, null, false);
        imageReceiver2.Z(er5.b(document), "120_120", er5.c(x, document), "120_120", nr3.d(document.thumbs, wtb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new nqb(mhc.r(user), 14.0f, null);
    }

    @Override
    public final void a(o79 o79Var) {
        this.y = o79Var;
        this.d.p0(o79Var);
        this.c.p0(o79Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        es7.f(ygc.t0).n(this, es7.C1);
        em[] emVarArr = this.f;
        em emVar = emVarArr[0];
        if (emVar != null) {
            emVar.o(this.y);
        }
        em emVar2 = emVarArr[1];
        if (emVar2 != null) {
            emVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        es7.f(ygc.t0).b(this, es7.C1);
        em[] emVarArr = this.f;
        em emVar = emVarArr[0];
        if (emVar != null) {
            emVar.b(this.y);
        }
        em emVar2 = emVarArr[1];
        if (emVar2 != null) {
            emVar2.b(this.y);
        }
    }

    public final void d() {
        em emVar;
        TLRPC.TL_messages_stickerSet n0 = iw6.d0(ygc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 != null && !n0.documents.isEmpty()) {
            TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            em[] emVarArr = this.f;
            em emVar2 = emVarArr[i];
            if (emVar2 != null) {
                emVar2.o(this.y);
            }
            emVarArr[this.e] = em.l(ygc.t0, 9, document);
            emVarArr[this.e].setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.Fi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (emVar = emVarArr[this.e]) != null) {
                emVar.b(this.y);
            }
            pl.f3(new zha(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B0 && this.w && this.x) {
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
        em emVar;
        em emVar2;
        int i2;
        Rect bounds = getBounds();
        int w0 = wtb.w0(null, wtb.d6, false);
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
        float M = (pl.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = pl.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(rectF.left, rectF.top, pl.M(32.0f), pl.M(32.0f));
        imageReceiver.h(canvas, null);
        this.h.c(pl.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, wtb.w0(null, wtb.G6, false), canvas);
        if (z) {
            float M3 = rectF.right - pl.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), pl.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M3 - pl.M(16.0f), rectF.centerY() - pl.M(16.0f), pl.M(32.0f), pl.M(32.0f));
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - pl.M(30.66f)), (int) (rectF.centerY() - pl.M(12.0f)));
        int i3 = (e > 1.0f ? 1 : (e == 1.0f ? 0 : -1));
        int i4 = -1;
        em[] emVarArr = this.f;
        if (i3 < 0 && (emVar2 = emVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * pl.M(9.0f) * e);
            float f5 = 1.0f - e;
            f2 = 1.0f;
            float f6 = (f5 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f6, f6, pl.M(12.0f), pl.M(12.0f));
            emVar2.setBounds(0, 0, pl.M(24.0f), pl.M(24.0f));
            emVar2.setAlpha((int) (f5 * 255.0f));
            emVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (e > 0.0f && (emVar = emVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - e) * pl.M(9.0f) * i4);
            float f7 = (0.4f * e) + 0.6f;
            canvas.scale(f7, f7, pl.M(f3), pl.M(f3));
            emVar.setBounds(0, 0, pl.M(f), pl.M(f));
            emVar.setAlpha((int) (e * f4));
            emVar.draw(canvas);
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

    public aia(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new em[2];
        this.n = new RectF();
        this.s = new um(new zha(this, (byte) 1), 320L, k63.h, 0);
        this.r = false;
        int i = wtb.d6;
        paint.setColor(wtb.w0(null, i, false));
        paint2.setColor(wtb.w0(null, i, false));
        paint2.setShadowLayer(pl.M(2.33f), 0.0f, pl.M(2.0f), wtb.p1(0.18f, -16777216));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.q(user);
        imageReceiver.U(user, pc0Var, null);
        imageReceiver.q0(pl.M(16.0f));
        d();
        this.h = new nqb(mhc.r(user), 14.0f, null);
    }
}
