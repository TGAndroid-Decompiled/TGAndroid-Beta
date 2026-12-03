package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class bh8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public bh8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        ro4 ro4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (ro4Var = sj8Var.e) != null) {
            ro4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        ro4 ro4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (ro4Var = sj8Var.e) != null) {
            tkc tkcVar = ro4Var.I;
            tkcVar.c(false);
            tkcVar.b(z2);
            tkcVar.d(true);
            po4 po4Var = ro4Var.q;
            if (po4Var != null) {
                po4Var.invalidate();
            }
            jo4 jo4Var = ro4Var.o;
            if (jo4Var != null) {
                jo4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ro4 ro4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (ro4Var = sj8Var.e) != null) {
            ro4Var.I.e(0L);
            if (z) {
                ro4Var.L = f;
                po4 po4Var = ro4Var.q;
                if (po4Var != null) {
                    po4Var.invalidate();
                }
                jo4 jo4Var = ro4Var.o;
                if (jo4Var != null) {
                    jo4Var.invalidate();
                }
            }
        }
    }
}
