package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class qg8 extends y16 {
    public boolean i2;
    public final PhotoViewer j2;

    public qg8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, jr6 jr6Var, fe8 fe8Var, vsb vsbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, jr6Var, fe8Var, vsbVar);
        this.j2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.j2;
        uf8 uf8Var = photoViewer.Y7;
        if (uf8Var == null) {
            return 0L;
        }
        return uf8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.j2;
        uf8 uf8Var = photoViewer.Y7;
        if (uf8Var == null) {
            return 0L;
        }
        return uf8Var.getLeftProgress() * ((float) photoViewer.z0());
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
        lkc lkcVar = this.j2.G2;
        if (lkcVar != null) {
            return lkcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        s06 s06Var = this.j2.L1;
        if (s06Var != null) {
            return s06Var.l;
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
