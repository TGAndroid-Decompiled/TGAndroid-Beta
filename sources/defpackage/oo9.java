package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class oo9 extends no9 {
    public final jlc w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public oo9(fp9 fp9Var, Rect rect, int i, jlc jlcVar, boolean z) {
        super(fp9Var, rect, i, z);
        int i2;
        int i3;
        this.w0 = jlcVar;
        TLRPC.Photo u = fp9Var.u(jlcVar.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = le4.y(u.sizes, pm.b1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = le4.T(u.sizes);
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
        Point point = pm.q;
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
        tq5 tq5Var;
        TLRPC.Photo photo = this.x0;
        if (photo != null && (photoSize = this.y0) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
            if (tL_photoStrippedSize != null) {
                tq5Var = tq5.j(tL_photoStrippedSize, photo);
            } else {
                tq5Var = null;
            }
            tq5 tq5Var2 = tq5Var;
            tq5 j = tq5.j(photoSize, photo);
            ImageReceiver imageReceiver = this.d0;
            imageReceiver.R = j;
            fp9 fp9Var = this.a;
            if (z) {
                imageReceiver.W(null, null, tq5.j(photoSize, photo), null, tq5Var2, "b1", null, photoSize.size, null, fp9Var.b, 1);
            } else {
                imageReceiver.W(null, null, null, null, tq5Var2, "b1", null, photoSize.size, null, fp9Var.b, 1);
            }
        }
    }

    @Override
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            fp9 fp9Var = this.a;
            le4.I(fp9Var.a);
            File M = le4.M(photoSize, null, true, true);
            le4.I(fp9Var.a);
            File M2 = le4.M(photoSize, null, false, true);
            if (!M.exists() && (M2 == null || !M2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final wjc o0() {
        return this.w0;
    }

    @Override
    public final String p0() {
        return le4.t(null, this.y0);
    }

    @Override
    public final boolean s0() {
        jlc jlcVar = this.w0;
        if (jlcVar != null && jlcVar.spoiler) {
            return true;
        }
        return false;
    }
}
