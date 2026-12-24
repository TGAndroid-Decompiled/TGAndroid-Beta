package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class sm8 extends y56 {
    public boolean U1;
    public final PhotoViewer V1;

    public sm8(PhotoViewer photoViewer, Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, ov6 ov6Var, gk8 gk8Var, k0c k0cVar) {
        super(context, activity, i, bitmap, bitmap2, i2, arrayList, ov6Var, gk8Var, k0cVar);
        this.V1 = photoViewer;
    }

    @Override
    public final FrameLayout getCaptionsBulletinContainer() {
        return this.V1.f0;
    }

    @Override
    public final long getCaptionsTrimEnd() {
        PhotoViewer photoViewer = this.V1;
        vl8 vl8Var = photoViewer.Z7;
        if (vl8Var == null) {
            return 0L;
        }
        return vl8Var.getRightProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final long getCaptionsTrimStart() {
        PhotoViewer photoViewer = this.V1;
        vl8 vl8Var = photoViewer.Z7;
        if (vl8Var == null) {
            return 0L;
        }
        return vl8Var.getLeftProgress() * ((float) photoViewer.A0());
    }

    @Override
    public final File getCaptionsVideoFile() {
        int i;
        PhotoViewer photoViewer = this.V1;
        if (photoViewer.s1 && photoViewer.d5 != null && (i = photoViewer.d2) != 1 && i != 11) {
            return new File(photoViewer.d5);
        }
        return null;
    }

    @Override
    public final long getCaptionsVideoPosition() {
        ctc ctcVar = this.V1.G2;
        if (ctcVar != null) {
            return ctcVar.S();
        }
        return 0L;
    }

    @Override
    public final int getPKeyboardHeight() {
        r46 r46Var = this.V1.L1;
        if (r46Var != null) {
            return r46Var.l;
        }
        return 0;
    }

    @Override
    public final void l0(boolean z) {
        PhotoViewer photoViewer = this.V1;
        if (photoViewer.G2 != null) {
            photoViewer.H2 = false;
            photoViewer.n();
            if (z) {
                photoViewer.G2.f0();
            } else if (!photoViewer.U0()) {
                photoViewer.G2.g0();
            }
        }
    }
}
