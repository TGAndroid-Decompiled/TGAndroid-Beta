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
public final class lva extends Drawable implements q00, f38 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final rn[] f;
    public final z4c h;
    public final RectF n;
    public final boolean r;
    public final io s;
    public boolean w;
    public boolean x;
    public yj9 y;

    public lva(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new rn[2];
        this.n = new RectF();
        this.s = new io(new kva(this, (byte) 1), 320L, m93.h, 0);
        this.r = true;
        int i = l8c.X5;
        paint.setColor(l8c.v0(null, i, false));
        paint2.setColor(l8c.v0(null, i, false));
        paint2.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(2.0f), l8c.q1(0.18f, -16777216));
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
        imageReceiver.p0(cn.M(16.0f));
        TLRPC.PhotoSize y = ok4.y(document.thumbs, 120, false, null, false);
        imageReceiver2.Y(xz5.b(document), "120_120", xz5.c(y, document), "120_120", hw3.d(document.thumbs, l8c.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new z4c(uwc.r(user), 14.0f, null);
    }

    @Override
    public final void a(yj9 yj9Var) {
        this.y = yj9Var;
        this.d.o0(yj9Var);
        this.c.o0(yj9Var);
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        j38.f(hwc.w0).n(this, j38.E1);
        rn[] rnVarArr = this.f;
        rn rnVar = rnVarArr[0];
        if (rnVar != null) {
            rnVar.o(this.y);
        }
        rn rnVar2 = rnVarArr[1];
        if (rnVar2 != null) {
            rnVar2.o(this.y);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        j38.f(hwc.w0).b(this, j38.E1);
        rn[] rnVarArr = this.f;
        rn rnVar = rnVarArr[0];
        if (rnVar != null) {
            rnVar.b(this.y);
        }
        rn rnVar2 = rnVarArr[1];
        if (rnVar2 != null) {
            rnVar2.b(this.y);
        }
    }

    public final void d() {
        rn rnVar;
        TLRPC.TL_messages_stickerSet o0 = x57.e0(hwc.w0).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (o0 != null && !o0.documents.isEmpty()) {
            TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
            int i = 1 - this.e;
            this.e = i;
            rn[] rnVarArr = this.f;
            rn rnVar2 = rnVarArr[i];
            if (rnVar2 != null) {
                rnVar2.o(this.y);
            }
            rnVarArr[this.e] = rn.l(hwc.w0, 9, document);
            rnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.xi, false), PorterDuff.Mode.SRC_IN));
            if (this.x && (rnVar = rnVarArr[this.e]) != null) {
                rnVar.b(this.y);
            }
            cn.h3(new kva(this, (byte) 0), 2500L);
            return;
        }
        this.w = true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.D0 && this.w && this.x) {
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
        rn rnVar;
        rn rnVar2;
        int i2;
        Rect bounds = getBounds();
        int v0 = l8c.v0(null, l8c.X5, false);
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
        float M = (cn.M((i + 38) + 6.66f) + this.h.c) / 2.0f;
        float M2 = cn.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - M, bounds.centerY() - M2, bounds.centerX() + M, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(rectF.left, rectF.top, cn.M(32.0f), cn.M(32.0f));
        imageReceiver.g(canvas);
        this.h.c(cn.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, l8c.v0(null, l8c.A6, false), canvas);
        if (z) {
            float M3 = rectF.right - cn.M(22.66f);
            canvas.drawCircle(M3, rectF.centerY(), cn.M(24.0f), paint2);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.h0(M3 - cn.M(16.0f), rectF.centerY() - cn.M(16.0f), cn.M(32.0f), cn.M(32.0f));
            imageReceiver2.g(canvas);
            return;
        }
        float f5 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - cn.M(30.66f)), (int) (rectF.centerY() - cn.M(12.0f)));
        int i3 = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        int i4 = -1;
        rn[] rnVarArr = this.f;
        if (i3 < 0 && (rnVar2 = rnVarArr[0]) != null) {
            canvas.save();
            f = 24.0f;
            if (this.e == 0) {
                i2 = -1;
            } else {
                i2 = 1;
            }
            canvas.translate(0.0f, i2 * cn.M(9.0f) * f5);
            float f6 = 1.0f - f5;
            f2 = 1.0f;
            float f7 = (f6 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f7, f7, cn.M(12.0f), cn.M(12.0f));
            rnVar2.setBounds(0, 0, cn.M(24.0f), cn.M(24.0f));
            rnVar2.setAlpha((int) (f6 * 255.0f));
            rnVar2.draw(canvas);
            canvas.restore();
        } else {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        }
        if (f5 > 0.0f && (rnVar = rnVarArr[1]) != null) {
            canvas.save();
            if (this.e != 1) {
                i4 = 1;
            }
            canvas.translate(0.0f, (f2 - f5) * cn.M(9.0f) * i4);
            float f8 = (0.4f * f5) + 0.6f;
            canvas.scale(f8, f8, cn.M(f3), cn.M(f3));
            rnVar.setBounds(0, 0, cn.M(f), cn.M(f));
            rnVar.setAlpha((int) (f5 * f4));
            rnVar.draw(canvas);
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

    public lva(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new rn[2];
        this.n = new RectF();
        this.s = new io(new kva(this, (byte) 1), 320L, m93.h, 0);
        this.r = false;
        int i = l8c.X5;
        paint.setColor(l8c.v0(null, i, false));
        paint2.setColor(l8c.v0(null, i, false));
        paint2.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(2.0f), l8c.q1(0.18f, -16777216));
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
        imageReceiver.p0(cn.M(16.0f));
        d();
        this.h = new z4c(uwc.r(user), 14.0f, null);
    }
}
