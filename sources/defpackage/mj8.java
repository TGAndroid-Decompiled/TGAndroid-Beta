package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class mj8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public mj8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        ep4 ep4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
            ep4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        ep4 ep4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
            zmc zmcVar = ep4Var.I;
            zmcVar.c(false);
            zmcVar.b(z2);
            zmcVar.d(true);
            cp4 cp4Var = ep4Var.q;
            if (cp4Var != null) {
                cp4Var.invalidate();
            }
            wo4 wo4Var = ep4Var.o;
            if (wo4Var != null) {
                wo4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ep4 ep4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        dm8 dm8Var = photoViewer.W8;
        if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
            ep4Var.I.e(0L);
            if (z) {
                ep4Var.L = f;
                cp4 cp4Var = ep4Var.q;
                if (cp4Var != null) {
                    cp4Var.invalidate();
                }
                wo4 wo4Var = ep4Var.o;
                if (wo4Var != null) {
                    wo4Var.invalidate();
                }
            }
        }
    }
}
