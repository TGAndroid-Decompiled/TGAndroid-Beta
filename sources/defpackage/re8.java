package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class re8 extends t06 {
    public boolean i2;
    public final PhotoViewer j2;

    public re8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, dq6 dq6Var, hc8 hc8Var, wqb wqbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, dq6Var, hc8Var, wqbVar);
        this.j2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.j2;
        vd8 vd8Var = photoViewer.Y7;
        if (vd8Var == null) {
            return 0L;
        }
        return vd8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.j2;
        vd8 vd8Var = photoViewer.Y7;
        if (vd8Var == null) {
            return 0L;
        }
        return vd8Var.getLeftProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.j2;
        if (photoViewer.s1 && photoViewer.d5 != null && (i = photoViewer.d2) != 1 && i != 11) {
            return new File(photoViewer.d5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        mic micVar = this.j2.G2;
        if (micVar != null) {
            return micVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        nz5 nz5Var = this.j2.L1;
        if (nz5Var != null) {
            return nz5Var.l;
        }
        return 0;
    }

    @Override
    public final void q0(boolean z) {
        PhotoViewer photoViewer = this.j2;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.m();
            if (z) {
                photoViewer.G2.f0();
            } else if (!photoViewer.T0()) {
                photoViewer.G2.g0();
            }
        }
    }
}
