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
public final class oj8 implements wy2 {
    public final String a;
    public final gnc b;
    public final hu6 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean h;
    public final PhotoViewer n;

    public oj8(PhotoViewer photoViewer, String str, gnc gncVar, hu6 hu6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = gncVar;
        this.c = hu6Var;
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

    public final void C() {
        yy2 e = yy2.e();
        ImageReceiver imageReceiver = e.A;
        hu6 hu6Var = this.c;
        if (hu6Var.c != null) {
            try {
                new File(hu6Var.c).delete();
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
            hu6Var.c = null;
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
        TLRPC.PhotoSize W = vs5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        hf4.H(photoViewer.U);
        hu6Var.c = hf4.L(W, null, true, true).toString();
    }

    @Override
    public final String E(boolean z) {
        return null;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final wz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        if (this.n.A7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override
    public final boolean U() {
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
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(int i) {
        return false;
    }

    @Override
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.E7);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.A7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override
    public final boolean t() {
        dl8 dl8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        kw1 kw1Var = photoViewer.k4;
        if ((kw1Var == null || (chat = kw1Var.e) == null || we2.t(chat)) && (dl8Var = photoViewer.d) != null) {
            if (!dl8Var.Q() || photoViewer.k4 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void v(String str) {
        PhotoViewer photoViewer = this.n;
        dl8 dl8Var = photoViewer.d;
        if (dl8Var != null) {
            boolean Q = dl8Var.Q();
            hu6 hu6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.D7 = true;
                C();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), hu6Var.c, null, null);
                return;
            }
            photoViewer.D7 = true;
            C();
            hu6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            dv7.f(njc.t0).m(dv7.v3, Boolean.TRUE);
        }
    }

    @Override
    public final void w(CharSequence charSequence, String str, xx1 xx1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, xx1Var, null);
    }

    @Override
    public final pa7 x() {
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
    public final void D(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void J(jfa jfaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void o(TLRPC.Document document) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r(TLRPC.Document document) {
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
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
