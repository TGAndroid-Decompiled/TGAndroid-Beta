package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class o2a extends b2a {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public o2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(t2aVar, rect, i, z);
        boolean z2;
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = t2aVar.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean W4 = fi7.W4(s);
        this.B0 = W4;
        int i5 = 0;
        if (!W4 && !fi7.E3(s, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.A0 = z2;
        int i6 = 100;
        if (s != null) {
            this.y0 = ok4.y(s.thumbs, 320, false, null, true);
            this.z0 = ok4.T(s.thumbs);
            while (true) {
                if (i5 < this.x0.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = this.x0.attributes.get(i5);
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
                TLRPC.PhotoSize photoSize = this.y0;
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
            this.y0 = null;
            this.z0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = cn.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override
    public final boolean j0() {
        if (this.B0) {
            boolean z = yxa.a;
            return ol6.e(1024);
        }
        boolean z2 = yxa.a;
        return ol6.e(2048);
    }

    @Override
    public final void k0(boolean z) {
        xz5 xz5Var;
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        xz5 xz5Var2 = null;
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        if (tL_photoStrippedSize != null) {
            xz5Var = xz5.c(tL_photoStrippedSize, document);
        } else {
            xz5Var = null;
        }
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            xz5Var2 = xz5.c(photoSize, document);
        }
        xz5 xz5Var3 = xz5Var2;
        xz5 b = xz5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        t2a t2aVar = this.a;
        if (z && this.A0 && (j0() || this.r0)) {
            imageReceiver.x0 = true;
            imageReceiver.L(1);
            imageReceiver.X(xz5.b(document), "g", xz5Var3, null, xz5Var, "b1", null, document.size, "mp4", t2aVar.b, 1);
            return;
        }
        imageReceiver.X(null, null, xz5Var3, null, xz5Var, "b1", null, document.size, "mp4", t2aVar.b, 1);
    }

    @Override
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            if (this.A0) {
                if (!j0() || !ix3.q(this.a.a).c(4, document.size)) {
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
        TLRPC.Document document = this.x0;
        if (document != null) {
            t2a t2aVar = this.a;
            ok4.I(t2aVar.a);
            File L = ok4.L(document);
            ok4.I(t2aVar.a);
            File M = ok4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override
    public final String p0() {
        return ok4.t(null, this.x0);
    }

    @Override
    public final boolean q0() {
        return this.A0;
    }

    @Override
    public final boolean r0() {
        return this.B0;
    }

    @Override
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.w0;
        if (pageblockvideo != null && pageblockvideo.spoiler) {
            return true;
        }
        return false;
    }
}
