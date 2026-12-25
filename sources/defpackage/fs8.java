package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class fs8 extends wb6 {
    public boolean X1;
    public final PhotoViewer Y1;

    public fs8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, d17 d17Var, vp8 vp8Var, z6c z6cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, d17Var, vp8Var, z6cVar);
        this.Y1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.Y1;
        jr8 jr8Var = photoViewer.c8;
        if (jr8Var == null) {
            return 0L;
        }
        return jr8Var.getRightProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.Y1;
        jr8 jr8Var = photoViewer.c8;
        if (jr8Var == null) {
            return 0L;
        }
        return jr8Var.getLeftProgress() * ((float) photoViewer.A0());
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
        a1d a1dVar = this.Y1.J2;
        if (a1dVar != null) {
            return a1dVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        pa6 pa6Var = this.Y1.O1;
        if (pa6Var != null) {
            return pa6Var.l;
        }
        return 0;
    }

    @Override
    public final void l0(boolean z) {
        PhotoViewer photoViewer = this.Y1;
        if (photoViewer.J2 != null) {
            photoViewer.K2 = false;
            photoViewer.o();
            if (z) {
                photoViewer.J2.f0();
            } else if (!photoViewer.U0()) {
                photoViewer.J2.g0();
            }
        }
    }
}
