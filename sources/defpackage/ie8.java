package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ie8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ie8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        an4 an4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var != null && (an4Var = xg8Var.e) != null) {
            an4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        an4 an4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var != null && (an4Var = xg8Var.e) != null) {
            thc thcVar = an4Var.I;
            thcVar.c(false);
            thcVar.b(z2);
            thcVar.d(true);
            zc zcVar = an4Var.q;
            if (zcVar != null) {
                zcVar.invalidate();
            }
            tm4 tm4Var = an4Var.o;
            if (tm4Var != null) {
                tm4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        an4 an4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        xg8 xg8Var = photoViewer.V8;
        if (xg8Var != null && (an4Var = xg8Var.e) != null) {
            an4Var.I.e(0L);
            if (z) {
                an4Var.L = f;
                zc zcVar = an4Var.q;
                if (zcVar != null) {
                    zcVar.invalidate();
                }
                tm4 tm4Var = an4Var.o;
                if (tm4Var != null) {
                    tm4Var.invalidate();
                }
            }
        }
    }
}
