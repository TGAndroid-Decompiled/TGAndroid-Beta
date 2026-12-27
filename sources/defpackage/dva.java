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
public final class dva extends Drawable implements o00, a38 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final pn[] f;
    public final eod h;
    public final RectF n;
    public final boolean r;
    public final go s;
    public boolean w;
    public boolean x;
    public tj9 y;

    public dva(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new pn[2];
        this.n = new RectF();
        this.s = new go(new cva(this, (byte) 1), 320L, d93.h, 0);
        this.r = true;
        int i = ord.X5;
        paint.setColor(ord.v0(null, i, false));
        paint2.setColor(ord.v0(null, i, false));
        paint2.setShadowLayer(an.M(2.33f), 0.0f, an.M(2.0f), ord.q1(0.18f, -16777216));
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(16.0f));
        TLRPC.PhotoSize y = hk4.y(document.thumbs, 120, false, null, false);
        imageReceiver2.Y(oz5.b(document), "120_120", oz5.c(y, document), "120_120", bw3.d(document.thumbs, ord.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new eod(zfe.r(user), 14.0f, null);
    }

    @Override
    public final void a(tj9 tj9Var) {
        this.y = tj9Var;
        this.d.o0(tj9Var);
        this.c.o0(tj9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        e38.f(mfe.w0).n(this, e38.E1);
        pn[] pnVarArr = this.f;
        pn pnVar = pnVarArr[0];
        if (pnVar != null) {
            pnVar.o(this.y);
        }
        pn pnVar2 = pnVarArr[1];
        if (pnVar2 != null) {
            pnVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        e38.f(mfe.w0).b(this, e38.E1);
        pn[] pnVarArr = this.f;
        pn pnVar = pnVarArr[0];
        if (pnVar != null) {
            pnVar.b(this.y);
        }
        pn pnVar2 = pnVarArr[1];
        if (pnVar2 != null) {
            pnVar2.b(this.y);
        }
    }

    public final void d() {
        pn pnVar;
        TLRPC.TL_messages_stickerSet o0 = q57.e0(mfe.w0).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (o0 != null && !o0.documents.isEmpty()) {
            TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            pn[] pnVarArr = this.f;
            pn pnVar2 = pnVarArr[i];
            if (pnVar2 != null) {
                pnVar2.o(this.y);
            }
            pnVarArr[this.e] = pn.l(mfe.w0, 9, document);
            pnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (pnVar = pnVarArr[this.e]) != null) {
                pnVar.b(this.y);
            }
            an.i3(new cva(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.D0 && this.w && this.x) {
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
        pn pnVar;
        pn pnVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = ord.v0(null, ord.X5, false);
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
        float M = (an.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = an.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(rectF.left, rectF.top, an.M(32.0f), an.M(32.0f));
        imageReceiver.g(canvas);
        this.h.c(an.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, ord.v0(null, ord.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - an.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), an.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.h0(M3 - an.M(16.0f), rectF.centerY() - an.M(16.0f), an.M(32.0f), an.M(32.0f));
            imageReceiver2.g(canvas);
            return;
        }
        float f5 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - an.M(30.66f)), (int) (rectF.centerY() - an.M(12.0f)));
        int i3 = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        int i4 = -1;
        pn[] pnVarArr = this.f;
        if (i3 < 0 && (pnVar2 = pnVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * an.M(9.0f) * f5);
            float f6 = 1.0f - f5;
            f2 = 1.0f;
            float f7 = (f6 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f7, f7, an.M(12.0f), an.M(12.0f));
            pnVar2.setBounds(0, 0, an.M(24.0f), an.M(24.0f));
            pnVar2.setAlpha((int) (f6 * 255.0f));
            pnVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (f5 > 0.0f && (pnVar = pnVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - f5) * an.M(9.0f) * i4);
            float f8 = (0.4f * f5) + 0.6f;
            canvas.scale(f8, f8, an.M(f3), an.M(f3));
            pnVar.setBounds(0, 0, an.M(f), an.M(f));
            pnVar.setAlpha((int) (f5 * f4));
            pnVar.draw(canvas);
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

    public dva(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new pn[2];
        this.n = new RectF();
        this.s = new go(new cva(this, (byte) 1), 320L, d93.h, 0);
        this.r = false;
        int i = ord.X5;
        paint.setColor(ord.v0(null, i, false));
        paint2.setColor(ord.v0(null, i, false));
        paint2.setShadowLayer(an.M(2.33f), 0.0f, an.M(2.0f), ord.q1(0.18f, -16777216));
        je0 je0Var = new je0((krd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(16.0f));
        d();
        this.h = new eod(zfe.r(user), 14.0f, null);
    }
}
