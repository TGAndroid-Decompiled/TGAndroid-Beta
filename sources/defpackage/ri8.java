package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class ri8 extends d36 {
    public boolean m2;
    public final PhotoViewer n2;

    public ri8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, os6 os6Var, hg8 hg8Var, hvb hvbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, os6Var, hg8Var, hvbVar);
        this.n2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.n2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.n2;
        vh8 vh8Var = photoViewer.Y7;
        if (vh8Var == null) {
            return 0L;
        }
        return vh8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.n2;
        vh8 vh8Var = photoViewer.Y7;
        if (vh8Var == null) {
            return 0L;
        }
        return vh8Var.getLeftProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.n2;
        if (photoViewer.s1 && photoViewer.d5 != null && (i = photoViewer.d2) != 1 && i != 11) {
            return new File(photoViewer.d5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        bnc bncVar = this.n2.G2;
        if (bncVar != null) {
            return bncVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        x16 x16Var = this.n2.L1;
        if (x16Var != null) {
            return x16Var.l;
        }
        return 0;
    }

    @Override
    public final void s0(boolean z) {
        PhotoViewer photoViewer = this.n2;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.G2.f0();
            } else if (!photoViewer.T0()) {
                photoViewer.G2.g0();
            }
        }
    }
}
