package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class c2a extends b2a {
    public final TL_iv.pageBlockPhoto w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public c2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(t2aVar, rect, i, z);
        int i2;
        int i3;
        this.w0 = pageblockphoto;
        TLRPC.Photo u = t2aVar.u(pageblockphoto.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = ok4.y(u.sizes, cn.b1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = ok4.T(u.sizes);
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
        Point point = cn.q;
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
        xz5 xz5Var;
        TLRPC.Photo photo = this.x0;
        if (photo != null && (photoSize = this.y0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
            if (tL_photoStrippedSize != null) {
                xz5Var = xz5.i(tL_photoStrippedSize, photo);
            } else {
                xz5Var = null;
            }
            xz5 xz5Var2 = xz5Var;
            xz5 i = xz5.i(photoSize, photo);
            ImageReceiver imageReceiver = this.d0;
            imageReceiver.R = i;
            t2a t2aVar = this.a;
            if (z) {
                imageReceiver.X(null, null, xz5.i(photoSize, photo), null, xz5Var2, "b1", null, photoSize.size, null, t2aVar.b, 1);
            } else {
                imageReceiver.X(null, null, null, null, xz5Var2, "b1", null, photoSize.size, null, t2aVar.b, 1);
            }
        }
    }

    @Override
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            t2a t2aVar = this.a;
            ok4.I(t2aVar.a);
            File M = ok4.M(photoSize, null, true, true);
            ok4.I(t2aVar.a);
            File M2 = ok4.M(photoSize, null, false, true);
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
        return ok4.t(null, this.y0);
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
