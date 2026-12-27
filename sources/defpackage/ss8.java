package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ss8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ss8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        mu4 mu4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.D1.d(false);
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
            mu4Var.J.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        mu4 mu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.c(false);
        boolean z2 = !z;
        photoViewer.D1.b(z2);
        photoViewer.D1.d(true);
        photoViewer.i0.invalidate();
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
            yje yjeVar = mu4Var.J;
            yjeVar.c(false);
            yjeVar.b(z2);
            yjeVar.d(true);
            dd ddVar = mu4Var.r;
            if (ddVar != null) {
                ddVar.invalidate();
            }
            eu4 eu4Var = mu4Var.p;
            if (eu4Var != null) {
                eu4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        mu4 mu4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.D1.e(Math.abs(j));
        if (z) {
            photoViewer.t3.h(false, f);
            photoViewer.u3.invalidate();
        }
        hv8 hv8Var = photoViewer.Z8;
        if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
            mu4Var.J.e(0L);
            if (z) {
                mu4Var.M = f;
                dd ddVar = mu4Var.r;
                if (ddVar != null) {
                    ddVar.invalidate();
                }
                eu4 eu4Var = mu4Var.p;
                if (eu4Var != null) {
                    eu4Var.invalidate();
                }
            }
        }
    }
}
