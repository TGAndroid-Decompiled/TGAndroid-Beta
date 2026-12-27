package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class bt8 extends rb6 {
    public boolean X1;
    public final PhotoViewer Y1;

    public bt8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, l17 l17Var, qq8 qq8Var, krd krdVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, l17Var, qq8Var, krdVar);
        this.Y1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.Y1;
        es8 es8Var = photoViewer.c8;
        if (es8Var == null) {
            return 0L;
        }
        return es8Var.getRightProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.Y1;
        es8 es8Var = photoViewer.c8;
        if (es8Var == null) {
            return 0L;
        }
        return es8Var.getLeftProgress() * ((float) photoViewer.A0());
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
        rle rleVar = this.Y1.J2;
        if (rleVar != null) {
            return rleVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        ka6 ka6Var = this.Y1.O1;
        if (ka6Var != null) {
            return ka6Var.l;
        }
        return 0;
    }

    @Override
    public final void l0(boolean z) {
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
