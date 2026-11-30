package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.video.VideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class gf8 extends VideoPlayerRewinder {
    public final PhotoViewer a;

    public gf8(PhotoViewer photoViewer, VideoFramesRewinder videoFramesRewinder) {
        super(videoFramesRewinder);
        this.a = photoViewer;
    }

    @Override
    public final void onRewindCanceled() {
        zm4 zm4Var;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        photoViewer.h1(obtain);
        photoViewer.A1.d(false);
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
            zm4Var.I.d(false);
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        zm4 zm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.c(false);
        boolean z2 = !z;
        photoViewer.A1.b(z2);
        photoViewer.A1.d(true);
        photoViewer.f0.invalidate();
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
            qic qicVar = zm4Var.I;
            qicVar.c(false);
            qicVar.b(z2);
            qicVar.d(true);
            xm4 xm4Var = zm4Var.q;
            if (xm4Var != null) {
                xm4Var.invalidate();
            }
            rm4 rm4Var = zm4Var.o;
            if (rm4Var != null) {
                rm4Var.invalidate();
            }
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zm4 zm4Var;
        PhotoViewer photoViewer = this.a;
        photoViewer.A1.e(Math.abs(j));
        if (z) {
            photoViewer.q3.h(false, f);
            photoViewer.r3.invalidate();
        }
        wh8 wh8Var = photoViewer.V8;
        if (wh8Var != null && (zm4Var = wh8Var.e) != null) {
            zm4Var.I.e(0L);
            if (z) {
                zm4Var.L = f;
                xm4 xm4Var = zm4Var.q;
                if (xm4Var != null) {
                    xm4Var.invalidate();
                }
                rm4 rm4Var = zm4Var.o;
                if (rm4Var != null) {
                    rm4Var.invalidate();
                }
            }
        }
    }
}
