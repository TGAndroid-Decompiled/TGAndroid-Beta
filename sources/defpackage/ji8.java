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
public final class ji8 implements ry2 {
    public final String a;
    public final lmc b;
    public final ct6 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean h;
    public final PhotoViewer n;

    public ji8(PhotoViewer photoViewer, String str, lmc lmcVar, ct6 ct6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = lmcVar;
        this.c = ct6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    public final void C() {
        ty2 e = ty2.e();
        ImageReceiver imageReceiver = e.A;
        ct6 ct6Var = this.c;
        if (ct6Var.c != null) {
            try {
                new File(ct6Var.c).delete();
            } catch (Exception e2) {
                if4.g(e2, true);
            }
            ct6Var.c = null;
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
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = rr5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        df4.H(photoViewer.U);
        ct6Var.c = df4.L(W, null, true, true).toString();
    }

    @Override
    public final String D(boolean z) {
        return null;
    }

    @Override
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, yy1Var, null);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean M() {
        if (this.n.z7 != null) {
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
        photoViewer.C7 = true;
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
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override
    public final boolean t() {
        wj8 wj8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        gw1 gw1Var = photoViewer.k4;
        if ((gw1Var == null || (chat = gw1Var.e) == null || se2.t(chat)) && (wj8Var = photoViewer.d) != null) {
            if (!wj8Var.Q() || photoViewer.k4 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void v(String str) {
        PhotoViewer photoViewer = this.n;
        wj8 wj8Var = photoViewer.d;
        if (wj8Var != null) {
            boolean Q = wj8Var.Q();
            ct6 ct6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                C();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), ct6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            C();
            ct6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            yt7.f(uic.t0).m(yt7.v3, Boolean.TRUE);
        }
    }

    @Override
    public final k97 w() {
        return null;
    }

    @Override
    public final boolean x() {
        if (this.n.D7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void B(TLRPC.Document document) {
    }

    @Override
    public final void G(TLRPC.Document document) {
    }

    @Override
    public final void J(oea oeaVar) {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void P() {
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
    public final void y(TLRPC.Document document) {
    }

    @Override
    public final void K(Object obj, Object obj2) {
    }

    @Override
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
