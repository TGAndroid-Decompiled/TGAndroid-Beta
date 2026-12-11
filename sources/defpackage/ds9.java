package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ds9 extends cs9 {
    public final TL_iv.pageBlockPhoto t0;
    public final TLRPC.Photo u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;

    public ds9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(us9Var, rect, i, z);
        int i2;
        int i3;
        this.t0 = pageblockphoto;
        TLRPC.Photo u = us9Var.u(pageblockphoto.photo_id);
        this.u0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = gf4.x(u.sizes, am.a1(false), false, null, false);
            this.v0 = photoSize;
            this.w0 = gf4.S(u.sizes);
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
        Point point = am.q;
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
        vs5 vs5Var;
        TLRPC.Photo photo = this.u0;
        if (photo != null && (photoSize = this.v0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
            if (tL_photoStrippedSize != null) {
                vs5Var = vs5.i(tL_photoStrippedSize, photo);
            } else {
                vs5Var = null;
            }
            vs5 vs5Var2 = vs5Var;
            vs5 i = vs5.i(photoSize, photo);
            ImageReceiver imageReceiver = this.a0;
            imageReceiver.O = i;
            us9 us9Var = this.a;
            if (z) {
                imageReceiver.Y(null, null, vs5.i(photoSize, photo), null, vs5Var2, "b1", null, photoSize.size, null, us9Var.b, 1);
            } else {
                imageReceiver.Y(null, null, null, null, vs5Var2, "b1", null, photoSize.size, null, us9Var.b, 1);
            }
        }
    }

    @Override
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            us9 us9Var = this.a;
            gf4.H(us9Var.a);
            File L = gf4.L(photoSize, null, true, true);
            gf4.H(us9Var.a);
            File L2 = gf4.L(photoSize, null, false, true);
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
        return gf4.s(null, this.v0);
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
