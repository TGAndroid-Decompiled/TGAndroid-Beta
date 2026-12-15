package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ut9 extends ht9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public ut9(zt9 zt9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(zt9Var, rect, i, z);
        boolean z2;
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = zt9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean M4 = xa7.M4(s);
        this.y0 = M4;
        int i5 = 0;
        if (!M4 && !xa7.u3(s, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.x0 = z2;
        int i6 = 100;
        if (s != null) {
            this.v0 = uf4.x(s.thumbs, 320, false, null, true);
            this.w0 = uf4.S(s.thumbs);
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
        Point point = bm.q;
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
            boolean z = doa.a;
            return we6.e(1024);
        }
        boolean z2 = doa.a;
        return we6.e(2048);
    }

    @Override
    public final void k0(boolean z) {
        qt5 qt5Var;
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        qt5 qt5Var2 = null;
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        if (tL_photoStrippedSize != null) {
            qt5Var = qt5.c(tL_photoStrippedSize, document);
        } else {
            qt5Var = null;
        }
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            qt5Var2 = qt5.c(photoSize, document);
        }
        qt5 qt5Var3 = qt5Var2;
        qt5 b = qt5.b(document);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = b;
        zt9 zt9Var = this.a;
        if (z && this.x0 && (j0() || this.o0)) {
            imageReceiver.u0 = true;
            imageReceiver.M(1);
            imageReceiver.Y(qt5.b(document), "g", qt5Var3, null, qt5Var, "b1", null, document.size, "mp4", zt9Var.b, 1);
            return;
        }
        imageReceiver.Y(null, null, qt5Var3, null, qt5Var, "b1", null, document.size, "mp4", zt9Var.b, 1);
    }

    @Override
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            if (this.x0) {
                if (!j0() || !it3.q(this.a.a).c(4, document.size)) {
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
            zt9 zt9Var = this.a;
            uf4.H(zt9Var.a);
            File K = uf4.K(document);
            uf4.H(zt9Var.a);
            File L = uf4.L(document, null, true, true);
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
        return uf4.s(null, this.u0);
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
