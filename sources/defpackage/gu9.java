package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class gu9 extends fu9 {
    public final TL_iv.pageBlockPhoto w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public gu9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(xu9Var, rect, i, z);
        int i2;
        int i3;
        this.w0 = pageblockphoto;
        TLRPC.Photo u = xu9Var.u(pageblockphoto.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = pg4.y(u.sizes, nm.b1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = pg4.T(u.sizes);
        } else {
            this.y0 = null;
            this.z0 = null;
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
        Point point = nm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.h0 = i4;
        this.i0 = max;
        n0();
    }

    @Override
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        au5 au5Var;
        TLRPC.Photo photo = this.x0;
        if (photo != null && (photoSize = this.y0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
            if (tL_photoStrippedSize != null) {
                au5Var = au5.i(tL_photoStrippedSize, photo);
            } else {
                au5Var = null;
            }
            au5 au5Var2 = au5Var;
            au5 i = au5.i(photoSize, photo);
            ImageReceiver imageReceiver = this.d0;
            imageReceiver.R = i;
            xu9 xu9Var = this.a;
            if (z) {
                imageReceiver.W(null, null, au5.i(photoSize, photo), null, au5Var2, "b1", null, photoSize.size, null, xu9Var.b, 1);
            } else {
                imageReceiver.W(null, null, null, null, au5Var2, "b1", null, photoSize.size, null, xu9Var.b, 1);
            }
        }
    }

    @Override
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            xu9 xu9Var = this.a;
            pg4.I(xu9Var.a);
            File M = pg4.M(photoSize, null, true, true);
            pg4.I(xu9Var.a);
            File M2 = pg4.M(photoSize, null, false, true);
            if (!M.exists() && (M2 == null || !M2.exists())) {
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
        return pg4.t(null, this.y0);
    }

    @Override
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.w0;
        if (pageblockphoto != null && pageblockphoto.spoiler) {
            return true;
        }
        return false;
    }
}
