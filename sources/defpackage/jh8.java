package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class jh8 extends s26 {
    public boolean m2;
    public final PhotoViewer n2;

    public jh8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, cs6 cs6Var, ye8 ye8Var, rtb rtbVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, cs6Var, ye8Var, rtbVar);
        this.n2 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.n2.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.n2;
        ng8 ng8Var = photoViewer.Y7;
        if (ng8Var == null) {
            return 0L;
        }
        return ng8Var.getRightProgress() * ((float) photoViewer.z0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.n2;
        ng8 ng8Var = photoViewer.Y7;
        if (ng8Var == null) {
            return 0L;
        }
        return ng8Var.getLeftProgress() * ((float) photoViewer.z0());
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
        llc llcVar = this.n2.G2;
        if (llcVar != null) {
            return llcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        m16 m16Var = this.n2.L1;
        if (m16Var != null) {
            return m16Var.l;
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
