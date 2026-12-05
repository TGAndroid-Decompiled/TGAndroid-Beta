package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class qr9 extends dr9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public qr9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(vr9Var, rect, i, z);
        boolean z2;
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = vr9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean K4 = e97.K4(s);
        this.y0 = K4;
        int i5 = 0;
        if (!K4 && !e97.t3(s, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.x0 = z2;
        int i6 = 100;
        if (s != null) {
            this.v0 = ze4.x(s.thumbs, 320, false, null, true);
            this.w0 = ze4.S(s.thumbs);
            while (true) {
                if (i5 < this.u0.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.u0.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                        i3 = documentAttribute.w;
                        i2 = documentAttribute.h;
                        break;
                    }
                    i5++;
                } else {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
            }
            if (i3 > 0 && i2 > 0) {
                i6 = i3;
            } else {
                TLRPC.PhotoSize photoSize = this.v0;
                if (photoSize != null) {
                    int i7 = photoSize.w;
                    i6 = photoSize.h;
                    i4 = i7;
                } else {
                    i4 = 100;
                }
                int i8 = i6;
                i6 = i4;
                i2 = i8;
            }
        } else {
            this.v0 = null;
            this.w0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = pl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.e0 = i9;
        this.f0 = max;
        n0();
    }

    @Override
    public final boolean j0() {
        if (this.y0) {
            boolean z = tla.a;
            return rc6.e(1024);
        }
        boolean z2 = tla.a;
        return rc6.e(2048);
    }

    @Override
    public final void k0(boolean z) {
        lr5 lr5Var;
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        lr5 lr5Var2 = null;
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        if (tL_photoStrippedSize != null) {
            lr5Var = lr5.c(tL_photoStrippedSize, document);
        } else {
            lr5Var = null;
        }
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            lr5Var2 = lr5.c(photoSize, document);
        }
        lr5 lr5Var3 = lr5Var2;
        lr5 b = lr5.b(document);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = b;
        vr9 vr9Var = this.a;
        if (z && this.x0 && (j0() || this.o0)) {
            imageReceiver.u0 = true;
            imageReceiver.M(1);
            imageReceiver.Y(lr5.b(document), "g", lr5Var3, null, lr5Var, "b1", null, document.size, "mp4", vr9Var.b, 1);
            return;
        }
        imageReceiver.Y(null, null, lr5Var3, null, lr5Var, "b1", null, document.size, "mp4", vr9Var.b, 1);
    }

    @Override
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            if (this.x0) {
                if (!j0() || !os3.q(this.a.a).c(4, document.size)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean m0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            vr9 vr9Var = this.a;
            ze4.H(vr9Var.a);
            File K = ze4.K(document);
            ze4.H(vr9Var.a);
            File L = ze4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override
    public final String p0() {
        return ze4.s(null, this.u0);
    }

    @Override
    public final boolean q0() {
        return this.x0;
    }

    @Override
    public final boolean r0() {
        return this.y0;
    }

    @Override
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.t0;
        if (pageblockvideo != null && pageblockvideo.spoiler) {
            return true;
        }
        return false;
    }
}
