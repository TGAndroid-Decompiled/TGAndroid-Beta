package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class hg8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public hg8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        wn4 wn4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        yi8 yi8Var = photoViewer.V8;
        if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
            wn4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        wn4 wn4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        yi8 yi8Var = photoViewer.V8;
        if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
            sjc sjcVar = wn4Var.I;
            sjcVar.c(false);
            sjcVar.b(z2);
            sjcVar.d(true);
            un4 un4Var = wn4Var.q;
            if (un4Var != null) {
                un4Var.invalidate();
            }
            nn4 nn4Var = wn4Var.o;
            if (nn4Var != null) {
                nn4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        wn4 wn4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        yi8 yi8Var = photoViewer.V8;
        if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
            wn4Var.I.e(0L);
            if (z) {
                wn4Var.L = f;
                un4 un4Var = wn4Var.q;
                if (un4Var != null) {
                    un4Var.invalidate();
                }
                nn4 nn4Var = wn4Var.o;
                if (nn4Var != null) {
                    nn4Var.invalidate();
                }
            }
        }
    }
}
