package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class am8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public am8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        pq4 pq4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        po8 po8Var = photoViewer.d9;
        if (po8Var != null && (pq4Var = po8Var.e) != null) {
            pq4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        pq4 pq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        po8 po8Var = photoViewer.d9;
        if (po8Var != null && (pq4Var = po8Var.e) != null) {
            fef fefVar = pq4Var.J;
            fefVar.c(false);
            fefVar.b(z2);
            fefVar.d(true);
            zc zcVar = pq4Var.r;
            if (zcVar != null) {
                zcVar.invalidate();
            }
            hq4 hq4Var = pq4Var.p;
            if (hq4Var != null) {
                hq4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        pq4 pq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        po8 po8Var = photoViewer.d9;
        if (po8Var != null && (pq4Var = po8Var.e) != null) {
            pq4Var.J.e(0L);
            if (z) {
                pq4Var.M = f;
                zc zcVar = pq4Var.r;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                hq4 hq4Var = pq4Var.p;
                if (hq4Var != null) {
                    hq4Var.invalidate();
                }
            }
        }
    }
}
