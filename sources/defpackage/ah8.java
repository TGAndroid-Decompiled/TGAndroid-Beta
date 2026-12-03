package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class ah8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public ah8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        po4 po4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        rj8 rj8Var = photoViewer.V8;
        if (rj8Var != null && (po4Var = rj8Var.e) != null) {
            po4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        po4 po4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        rj8 rj8Var = photoViewer.V8;
        if (rj8Var != null && (po4Var = rj8Var.e) != null) {
            skc skcVar = po4Var.I;
            skcVar.c(false);
            skcVar.b(z2);
            skcVar.d(true);
            no4 no4Var = po4Var.q;
            if (no4Var != null) {
                no4Var.invalidate();
            }
            ho4 ho4Var = po4Var.o;
            if (ho4Var != null) {
                ho4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        po4 po4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        rj8 rj8Var = photoViewer.V8;
        if (rj8Var != null && (po4Var = rj8Var.e) != null) {
            po4Var.I.e(0L);
            if (z) {
                po4Var.L = f;
                no4 no4Var = po4Var.q;
                if (no4Var != null) {
                    no4Var.invalidate();
                }
                ho4 ho4Var = po4Var.o;
                if (ho4Var != null) {
                    ho4Var.invalidate();
                }
            }
        }
    }
}
