package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class sk8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public sk8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        up4 up4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var != null && (up4Var = jn8Var.e) != null) {
            up4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        up4 up4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var != null && (up4Var = jn8Var.e) != null) {
            epc epcVar = up4Var.I;
            epcVar.c(false);
            epcVar.b(z2);
            epcVar.d(true);
            ls1 ls1Var = up4Var.q;
            if (ls1Var != null) {
                ls1Var.invalidate();
            }
            np4 np4Var = up4Var.o;
            if (np4Var != null) {
                np4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        up4 up4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        jn8 jn8Var = photoViewer.W8;
        if (jn8Var != null && (up4Var = jn8Var.e) != null) {
            up4Var.I.e(0L);
            if (z) {
                up4Var.L = f;
                ls1 ls1Var = up4Var.q;
                if (ls1Var != null) {
                    ls1Var.invalidate();
                }
                np4 np4Var = up4Var.o;
                if (np4Var != null) {
                    np4Var.invalidate();
                }
            }
        }
    }
}
