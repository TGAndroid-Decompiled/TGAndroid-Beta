package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class kk8 implements gz2 {
    public final String a;
    public final zoc b;
    public final uu6 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean h;
    public final PhotoViewer n;

    public kk8(PhotoViewer photoViewer, String str, zoc zocVar, uu6 uu6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = zocVar;
        this.c = uu6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final t06 G(ViewGroup viewGroup) {
        return null;
    }

    public final void H() {
        iz2 e = iz2.e();
        ImageReceiver imageReceiver = e.A;
        uu6 uu6Var = this.c;
        if (uu6Var.c != null) {
            try {
                new File(uu6Var.c).delete();
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            uu6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.i0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.h(canvas, null);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = st5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        xf4.H(photoViewer.U);
        uu6Var.c = xf4.L(W, null, true, true).toString();
    }

    @Override
    public final boolean L() {
        if (this.n.A7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void R(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean T() {
        return true;
    }

    @Override
    public final long a() {
        return this.n.D5;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ux1Var, null);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(int i) {
        return false;
    }

    @Override
    public final void m(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.E7);
    }

    @Override
    public final boolean o() {
        return true;
    }

    @Override
    public final void t(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.A7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override
    public final boolean u() {
        yl8 yl8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        gw1 gw1Var = photoViewer.k4;
        if ((gw1Var == null || (chat = gw1Var.e) == null || bf2.t(chat)) && (yl8Var = photoViewer.d) != null) {
            if (!yl8Var.Q() || photoViewer.k4 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        yl8 yl8Var = photoViewer.d;
        if (yl8Var != null) {
            boolean Q = yl8Var.Q();
            uu6 uu6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.D7 = true;
                H();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), uu6Var.c, null, null);
                return;
            }
            photoViewer.D7 = true;
            H();
            uu6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            sv7.f(glc.t0).m(sv7.v3, Boolean.TRUE);
        }
    }

    @Override
    public final bb7 x() {
        return null;
    }

    @Override
    public final boolean y() {
        if (this.n.E7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E(TLRPC.Document document) {
    }

    @Override
    public final void J(kga kgaVar) {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void n(TLRPC.Document document) {
    }

    @Override
    public final void p(TLRPC.Document document) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s(TLRPC.Document document) {
    }

    @Override
    public final void z(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
