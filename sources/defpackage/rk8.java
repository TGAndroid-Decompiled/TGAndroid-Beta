package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class rk8 extends t56 {
    public boolean X1;
    public final PhotoViewer Y1;

    public rk8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, nu6 nu6Var, hi8 hi8Var, wie wieVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, nu6Var, hi8Var, wieVar);
        this.Y1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.Y1;
        vj8 vj8Var = photoViewer.c8;
        if (vj8Var == null) {
            return 0L;
        }
        return vj8Var.getRightProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.Y1;
        vj8 vj8Var = photoViewer.c8;
        if (vj8Var == null) {
            return 0L;
        }
        return vj8Var.getLeftProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.v1 && photoViewer.g5 != null && (i = photoViewer.g2) != 1 && i != 11) {
            return new File(photoViewer.g5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        ccf ccfVar = this.Y1.J2;
        if (ccfVar != null) {
            return ccfVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        n46 n46Var = this.Y1.O1;
        if (n46Var != null) {
            return n46Var.l;
        }
        return 0;
    }

    @Override
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.J2.f0();
            } else if (!photoViewer.U0()) {
                photoViewer.J2.g0();
            }
        }
    }
}
