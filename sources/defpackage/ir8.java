package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ir8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ir8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        nt4 nt4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.D1.d(false);
        zt8 zt8Var = photoViewer.Z8;
        if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
            nt4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        nt4 nt4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        zt8 zt8Var = photoViewer.Z8;
        if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
            iyc iycVar = nt4Var.J;
            iycVar.c(false);
            iycVar.b(z2);
            iycVar.d(true);
            dt1 dt1Var = nt4Var.r;
            if (dt1Var != null) {
                dt1Var.invalidate();
            }
            ft4 ft4Var = nt4Var.p;
            if (ft4Var != null) {
                ft4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        nt4 nt4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        zt8 zt8Var = photoViewer.Z8;
        if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
            nt4Var.J.e(0L);
            if (z) {
                nt4Var.M = f;
                dt1 dt1Var = nt4Var.r;
                if (dt1Var != null) {
                    dt1Var.invalidate();
                }
                ft4 ft4Var = nt4Var.p;
                if (ft4Var != null) {
                    ft4Var.invalidate();
                }
            }
        }
    }
}
