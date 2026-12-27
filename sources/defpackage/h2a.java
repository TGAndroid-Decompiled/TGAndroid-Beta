package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class h2a extends u1a {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public h2a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(m2aVar, rect, i, z);
        boolean z2;
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = m2aVar.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean W4 = vh7.W4(s);
        this.B0 = W4;
        int i5 = 0;
        if (!W4 && !vh7.E3(s, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.A0 = z2;
        int i6 = 100;
        if (s != null) {
            this.y0 = hk4.y(s.thumbs, 320, false, null, true);
            this.z0 = hk4.T(s.thumbs);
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
        Point point = an.q;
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
            boolean z = pxa.a;
            return il6.e(1024);
        }
        boolean z2 = pxa.a;
        return il6.e(2048);
    }

    @Override
    public final void k0(boolean z) {
        oz5 oz5Var;
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        oz5 oz5Var2 = null;
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        if (tL_photoStrippedSize != null) {
            oz5Var = oz5.c(tL_photoStrippedSize, document);
        } else {
            oz5Var = null;
        }
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            oz5Var2 = oz5.c(photoSize, document);
        }
        oz5 oz5Var3 = oz5Var2;
        oz5 b = oz5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        m2a m2aVar = this.a;
        if (z && this.A0 && (j0() || this.r0)) {
            imageReceiver.x0 = true;
            imageReceiver.L(1);
            imageReceiver.X(oz5.b(document), "g", oz5Var3, null, oz5Var, "b1", null, document.size, "mp4", m2aVar.b, 1);
            return;
        }
        imageReceiver.X(null, null, oz5Var3, null, oz5Var, "b1", null, document.size, "mp4", m2aVar.b, 1);
    }

    @Override
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            if (this.A0) {
                if (!j0() || !cx3.q(this.a.a).c(4, document.size)) {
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
            m2a m2aVar = this.a;
            hk4.I(m2aVar.a);
            File L = hk4.L(document);
            hk4.I(m2aVar.a);
            File M = hk4.M(document, null, true, true);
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
        return hk4.t(null, this.x0);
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
