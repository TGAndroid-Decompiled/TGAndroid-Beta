package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class sr8 extends ra6 {
    public boolean W1;
    public final PhotoViewer X1;

    public sr8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, h07 h07Var, hp8 hp8Var, f6c f6cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, h07Var, hp8Var, f6cVar);
        this.X1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.X1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.X1;
        vq8 vq8Var = photoViewer.c8;
        if (vq8Var == null) {
            return 0L;
        }
        return vq8Var.getRightProgress() * ((float) photoViewer.y0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.X1;
        vq8 vq8Var = photoViewer.c8;
        if (vq8Var == null) {
            return 0L;
        }
        return vq8Var.getLeftProgress() * ((float) photoViewer.y0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.X1;
        if (photoViewer.v1 && photoViewer.g5 != null && (i = photoViewer.g2) != 1 && i != 11) {
            return new File(photoViewer.g5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        b0d b0dVar = this.X1.J2;
        if (b0dVar != null) {
            return b0dVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        k96 k96Var = this.X1.O1;
        if (k96Var != null) {
            return k96Var.l;
        }
        return 0;
    }

    @Override
    public final void k0(boolean z) {
        PhotoViewer photoViewer = this.X1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.m();
            if (z) {
                photoViewer.J2.f0();
            } else if (!photoViewer.T0()) {
                photoViewer.J2.g0();
            }
        }
    }
}
