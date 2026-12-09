package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class vj8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public vj8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        gp4 gp4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        nm8 nm8Var = photoViewer.W8;
        if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
            gp4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        gp4 gp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        nm8 nm8Var = photoViewer.W8;
        if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
            knc kncVar = gp4Var.I;
            kncVar.c(false);
            kncVar.b(z2);
            kncVar.d(true);
            ep4 ep4Var = gp4Var.q;
            if (ep4Var != null) {
                ep4Var.invalidate();
            }
            yo4 yo4Var = gp4Var.o;
            if (yo4Var != null) {
                yo4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        gp4 gp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        nm8 nm8Var = photoViewer.W8;
        if (nm8Var != null && (gp4Var = nm8Var.e) != null) {
            gp4Var.I.e(0L);
            if (z) {
                gp4Var.L = f;
                ep4 ep4Var = gp4Var.q;
                if (ep4Var != null) {
                    ep4Var.invalidate();
                }
                yo4 yo4Var = gp4Var.o;
                if (yo4Var != null) {
                    yo4Var.invalidate();
                }
            }
        }
    }
}
