package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ot9 extends nt9 {
    public final TL_iv.pageBlockPhoto t0;
    public final TLRPC.Photo u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;

    public ot9(gu9 gu9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(gu9Var, rect, i, z);
        int i2;
        int i3;
        this.t0 = pageblockphoto;
        TLRPC.Photo u = gu9Var.u(pageblockphoto.photo_id);
        this.u0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = xf4.x(u.sizes, bm.a1(false), false, null, false);
            this.v0 = photoSize;
            this.w0 = xf4.S(u.sizes);
        } else {
            this.v0 = null;
            this.w0 = null;
        }
        if (photoSize != null) {
            i2 = photoSize.w;
            i3 = photoSize.h;
        } else {
            i2 = 100;
            i3 = 100;
        }
        int i4 = this.c;
        int max = (int) ((i4 / Math.max(1, i2)) * i3);
        Point point = bm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.e0 = i4;
        this.f0 = max;
        n0();
    }

    @Override
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        vt5 vt5Var;
        TLRPC.Photo photo = this.u0;
        if (photo != null && (photoSize = this.v0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
            if (tL_photoStrippedSize != null) {
                vt5Var = vt5.i(tL_photoStrippedSize, photo);
            } else {
                vt5Var = null;
            }
            vt5 vt5Var2 = vt5Var;
            vt5 i = vt5.i(photoSize, photo);
            ImageReceiver imageReceiver = this.a0;
            imageReceiver.O = i;
            gu9 gu9Var = this.a;
            if (z) {
                imageReceiver.Y(null, null, vt5.i(photoSize, photo), null, vt5Var2, "b1", null, photoSize.size, null, gu9Var.b, 1);
            } else {
                imageReceiver.Y(null, null, null, null, vt5Var2, "b1", null, photoSize.size, null, gu9Var.b, 1);
            }
        }
    }

    @Override
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            gu9 gu9Var = this.a;
            xf4.H(gu9Var.a);
            File L = xf4.L(photoSize, null, true, true);
            xf4.H(gu9Var.a);
            File L2 = xf4.L(photoSize, null, false, true);
            if (!L.exists() && (L2 == null || !L2.exists())) {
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
        return xf4.s(null, this.v0);
    }

    @Override
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.t0;
        if (pageblockphoto != null && pageblockphoto.spoiler) {
            return true;
        }
        return false;
    }
}
