package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class oh8 extends j26 {
    public boolean X1;
    public final PhotoViewer Y1;

    public oh8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, wr6 wr6Var, ef8 ef8Var, wue wueVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, wr6Var, ef8Var, wueVar);
        this.Y1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.Y1;
        sg8 sg8Var = photoViewer.g8;
        if (sg8Var == null) {
            return 0L;
        }
        return sg8Var.getRightProgress() * ((float) photoViewer.y0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.Y1;
        sg8 sg8Var = photoViewer.g8;
        if (sg8Var == null) {
            return 0L;
        }
        return sg8Var.getLeftProgress() * ((float) photoViewer.y0());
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
        bof bofVar = this.Y1.J2;
        if (bofVar != null) {
            return bofVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        d16 d16Var = this.Y1.O1;
        if (d16Var != null) {
            return d16Var.l;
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
            } else if (!photoViewer.T0()) {
                photoViewer.J2.g0();
            }
        }
    }
}
