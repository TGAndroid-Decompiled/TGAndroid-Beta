package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class kh8 extends u26 {
    public boolean m2;
    public final PhotoViewer n2;

    public kh8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, es6 es6Var, ze8 ze8Var, stb stbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, es6Var, ze8Var, stbVar);
        this.n2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.n2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.n2;
        og8 og8Var = photoViewer.Y7;
        if (og8Var == null) {
            return 0L;
        }
        return og8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.n2;
        og8 og8Var = photoViewer.Y7;
        if (og8Var == null) {
            return 0L;
        }
        return og8Var.getLeftProgress() * ((float) photoViewer.z0());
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
        mlc mlcVar = this.n2.G2;
        if (mlcVar != null) {
            return mlcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        o16 o16Var = this.n2.L1;
        if (o16Var != null) {
            return o16Var.l;
        }
        return 0;
    }

    @Override
    public final void s0(boolean z) {
        PhotoViewer photoViewer = this.n2;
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
