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
public final class ul8 implements my2 {
    public final String a;
    public final ydf b;
    public final bw6 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean h;
    public final PhotoViewer n;

    public ul8(PhotoViewer photoViewer, String str, ydf ydfVar, bw6 bw6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = ydfVar;
        this.c = bw6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override
    public final boolean A0() {
        if (this.n.L7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void B(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.u0(), this.c.c, null, photoViewer.L7);
    }

    @Override
    public final boolean C1() {
        if (this.n.H7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean G() {
        return true;
    }

    @Override
    public final void H1(CharSequence charSequence, String str, ox1 ox1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.u0(), this.c.c, ox1Var, null);
    }

    @Override
    public final boolean J0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final String Z0(boolean z) {
        return null;
    }

    @Override
    public final long a() {
        return this.n.G5;
    }

    @Override
    public final boolean a2(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final void c() {
        oy2 e = oy2.e();
        ImageReceiver imageReceiver = e.A;
        bw6 bw6Var = this.c;
        if (bw6Var.c != null) {
            try {
                new File(bw6Var.c).delete();
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            bw6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.g0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.g(canvas);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = zt5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        pg4.I(photoViewer.X);
        bw6Var.c = pg4.M(W, null, true, true).toString();
    }

    @Override
    public final void c2(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.u0(), this.c.c, null, null);
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final TLRPC.TL_messageMediaPoll g() {
        return null;
    }

    @Override
    public final boolean i(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void i0(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.H7, photoViewer.u0(), this.c.c, null, null);
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final Boolean j2(TLRPC.Document document) {
        return null;
    }

    @Override
    public final h16 l1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean m0() {
        fn8 fn8Var;
        bxb bxbVar;
        PhotoViewer photoViewer = this.n;
        yv1 yv1Var = photoViewer.n4;
        if ((yv1Var == null || (bxbVar = yv1Var.e) == null || qe2.t(bxbVar)) && (fn8Var = photoViewer.d) != null) {
            if (!fn8Var.Q() || photoViewer.n4 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean m2() {
        return true;
    }

    @Override
    public final TLRPC.PollAnswer o() {
        return null;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t0(String str) {
        PhotoViewer photoViewer = this.n;
        fn8 fn8Var = photoViewer.d;
        if (fn8Var != null) {
            boolean Q = fn8Var.Q();
            bw6 bw6Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.K7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.u0(), bw6Var.c, null, null);
                return;
            }
            photoViewer.K7 = true;
            c();
            bw6Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            ex7.f(t9f.w0).m(ex7.y3, Boolean.TRUE);
        }
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final dc7 z0() {
        return null;
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void U1() {
    }

    @Override
    public final void C(TLRPC.Document document) {
    }

    @Override
    public final void E0(TLRPC.Document document) {
    }

    @Override
    public final void I(TLRPC.Document document) {
    }

    @Override
    public final void X0(TLRPC.Document document) {
    }

    @Override
    public final void f0(TLRPC.Document document) {
    }

    @Override
    public final void h1(TLRPC.Document document) {
    }

    @Override
    public final void q1(hha hhaVar) {
    }

    @Override
    public final void w1(Object obj, Object obj2) {
    }

    @Override
    public final void y(oac oacVar, boolean z) {
    }

    @Override
    public final void p0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
