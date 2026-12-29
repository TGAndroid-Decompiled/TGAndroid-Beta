package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class jm8 extends u56 {
    public boolean X1;
    public final PhotoViewer Y1;

    public jm8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, tv6 tv6Var, zj8 zj8Var, ule uleVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, tv6Var, zj8Var, uleVar);
        this.Y1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.Y1.i0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.Y1;
        nl8 nl8Var = photoViewer.g8;
        if (nl8Var == null) {
            return 0L;
        }
        return nl8Var.getRightProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.Y1;
        nl8 nl8Var = photoViewer.g8;
        if (nl8Var == null) {
            return 0L;
        }
        return nl8Var.getLeftProgress() * ((float) photoViewer.A0());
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
        yff yffVar = this.Y1.J2;
        if (yffVar != null) {
            return yffVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        o46 o46Var = this.Y1.O1;
        if (o46Var != null) {
            return o46Var.l;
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
