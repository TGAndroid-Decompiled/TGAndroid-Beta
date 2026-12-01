package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class tg8 extends z16 {
    public boolean i2;
    public final PhotoViewer j2;

    public tg8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, kr6 kr6Var, ie8 ie8Var, ysb ysbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, kr6Var, ie8Var, ysbVar);
        this.j2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.j2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.j2;
        xf8 xf8Var = photoViewer.Y7;
        if (xf8Var == null) {
            return 0L;
        }
        return xf8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.j2;
        xf8 xf8Var = photoViewer.Y7;
        if (xf8Var == null) {
            return 0L;
        }
        return xf8Var.getLeftProgress() * ((float) photoViewer.z0());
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
        okc okcVar = this.j2.G2;
        if (okcVar != null) {
            return okcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        t06 t06Var = this.j2.L1;
        if (t06Var != null) {
            return t06Var.l;
        }
        return 0;
    }

    @Override
    public final void r0(boolean z) {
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
