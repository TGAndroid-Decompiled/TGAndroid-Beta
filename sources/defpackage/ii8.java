package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ii8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ii8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        zo4 zo4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
            zo4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        zo4 zo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
            hmc hmcVar = zo4Var.I;
            hmcVar.c(false);
            hmcVar.b(z2);
            hmcVar.d(true);
            xo4 xo4Var = zo4Var.q;
            if (xo4Var != null) {
                xo4Var.invalidate();
            }
            ro4 ro4Var = zo4Var.o;
            if (ro4Var != null) {
                ro4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zo4 zo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        zk8 zk8Var = photoViewer.V8;
        if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
            zo4Var.I.e(0L);
            if (z) {
                zo4Var.L = f;
                xo4 xo4Var = zo4Var.q;
                if (xo4Var != null) {
                    xo4Var.invalidate();
                }
                ro4 ro4Var = zo4Var.o;
                if (ro4Var != null) {
                    ro4Var.invalidate();
                }
            }
        }
    }
}
