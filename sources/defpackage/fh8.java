package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class fh8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public fh8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        do4 do4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        vj8 vj8Var = photoViewer.d9;
        if (vj8Var != null && (do4Var = vj8Var.e) != null) {
            do4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        do4 do4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        vj8 vj8Var = photoViewer.d9;
        if (vj8Var != null && (do4Var = vj8Var.e) != null) {
            imf imfVar = do4Var.J;
            imfVar.c(false);
            imfVar.b(z2);
            imfVar.d(true);
            bd bdVar = do4Var.r;
            if (bdVar != null) {
                bdVar.invalidate();
            }
            vn4 vn4Var = do4Var.p;
            if (vn4Var != null) {
                vn4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        do4 do4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        vj8 vj8Var = photoViewer.d9;
        if (vj8Var != null && (do4Var = vj8Var.e) != null) {
            do4Var.J.e(0L);
            if (z) {
                do4Var.M = f;
                bd bdVar = do4Var.r;
                if (bdVar != null) {
                    bdVar.invalidate();
                }
                vn4 vn4Var = do4Var.p;
                if (vn4Var != null) {
                    vn4Var.invalidate();
                }
            }
        }
    }
}
