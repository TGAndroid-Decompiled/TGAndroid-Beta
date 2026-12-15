package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class mk8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public mk8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        rp4 rp4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        dn8 dn8Var = photoViewer.W8;
        if (dn8Var != null && (rp4Var = dn8Var.e) != null) {
            rp4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        rp4 rp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        dn8 dn8Var = photoViewer.W8;
        if (dn8Var != null && (rp4Var = dn8Var.e) != null) {
            toc tocVar = rp4Var.I;
            tocVar.c(false);
            tocVar.b(z2);
            tocVar.d(true);
            ls1 ls1Var = rp4Var.q;
            if (ls1Var != null) {
                ls1Var.invalidate();
            }
            kp4 kp4Var = rp4Var.o;
            if (kp4Var != null) {
                kp4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        rp4 rp4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        dn8 dn8Var = photoViewer.W8;
        if (dn8Var != null && (rp4Var = dn8Var.e) != null) {
            rp4Var.I.e(0L);
            if (z) {
                rp4Var.L = f;
                ls1 ls1Var = rp4Var.q;
                if (ls1Var != null) {
                    ls1Var.invalidate();
                }
                kp4 kp4Var = rp4Var.o;
                if (kp4Var != null) {
                    kp4Var.invalidate();
                }
            }
        }
    }
}
