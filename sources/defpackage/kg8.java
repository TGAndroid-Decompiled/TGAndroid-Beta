package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class kg8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public kg8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        xn4 xn4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        aj8 aj8Var = photoViewer.V8;
        if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
            xn4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        xn4 xn4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        aj8 aj8Var = photoViewer.V8;
        if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
            vjc vjcVar = xn4Var.I;
            vjcVar.c(false);
            vjcVar.b(z2);
            vjcVar.d(true);
            vn4 vn4Var = xn4Var.q;
            if (vn4Var != null) {
                vn4Var.invalidate();
            }
            on4 on4Var = xn4Var.o;
            if (on4Var != null) {
                on4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        xn4 xn4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        aj8 aj8Var = photoViewer.V8;
        if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
            xn4Var.I.e(0L);
            if (z) {
                xn4Var.L = f;
                vn4 vn4Var = xn4Var.q;
                if (vn4Var != null) {
                    vn4Var.invalidate();
                }
                on4 on4Var = xn4Var.o;
                if (on4Var != null) {
                    on4Var.invalidate();
                }
            }
        }
    }
}
