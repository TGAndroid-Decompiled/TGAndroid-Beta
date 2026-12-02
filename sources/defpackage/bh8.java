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
        qo4 qo4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
            qo4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        qo4 qo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
            tkc tkcVar = qo4Var.I;
            tkcVar.c(false);
            tkcVar.b(z2);
            tkcVar.d(true);
            oo4 oo4Var = qo4Var.q;
            if (oo4Var != null) {
                oo4Var.invalidate();
            }
            io4 io4Var = qo4Var.o;
            if (io4Var != null) {
                io4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        qo4 qo4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        sj8 sj8Var = photoViewer.V8;
        if (sj8Var != null && (qo4Var = sj8Var.e) != null) {
            qo4Var.I.e(0L);
            if (z) {
                qo4Var.L = f;
                oo4 oo4Var = qo4Var.q;
                if (oo4Var != null) {
                    oo4Var.invalidate();
                }
                io4 io4Var = qo4Var.o;
                if (io4Var != null) {
                    io4Var.invalidate();
                }
            }
        }
    }
}
