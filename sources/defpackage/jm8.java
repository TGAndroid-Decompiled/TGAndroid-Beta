package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class jm8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public jm8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        tp4 tp4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.i1(obtain);
        photoViewer.A1.d(false);
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
            tp4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        tp4 tp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
            jsc jscVar = tp4Var.I;
            jscVar.c(false);
            jscVar.b(z2);
            jscVar.d(true);
            es1 es1Var = tp4Var.q;
            if (es1Var != null) {
                es1Var.invalidate();
            }
            lp4 lp4Var = tp4Var.o;
            if (lp4Var != null) {
                lp4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        tp4 tp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        zo8 zo8Var = photoViewer.W8;
        if (zo8Var != null && (tp4Var = zo8Var.e) != null) {
            tp4Var.I.e(0L);
            if (z) {
                tp4Var.L = f;
                es1 es1Var = tp4Var.q;
                if (es1Var != null) {
                    es1Var.invalidate();
                }
                lp4 lp4Var = tp4Var.o;
                if (lp4Var != null) {
                    lp4Var.invalidate();
                }
            }
        }
    }
}
