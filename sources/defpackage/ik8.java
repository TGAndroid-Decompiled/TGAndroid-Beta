package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ik8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ik8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        oq4 oq4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
            oq4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        oq4 oq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
            jaf jafVar = oq4Var.J;
            jafVar.c(false);
            jafVar.b(z2);
            jafVar.d(true);
            zc zcVar = oq4Var.r;
            if (zcVar != null) {
                zcVar.invalidate();
            }
            gq4 gq4Var = oq4Var.p;
            if (gq4Var != null) {
                gq4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        oq4 oq4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        xm8 xm8Var = photoViewer.Z8;
        if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
            oq4Var.J.e(0L);
            if (z) {
                oq4Var.M = f;
                zc zcVar = oq4Var.r;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                gq4 gq4Var = oq4Var.p;
                if (gq4Var != null) {
                    gq4Var.invalidate();
                }
            }
        }
    }
}
