package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class pd2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public pd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                yd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                yd2Var.gc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                gn8 gn8Var = photoViewer.W8;
                if (gn8Var != null && (tp4Var = gn8Var.e) != null) {
                    tp4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                apc apcVar = yd2Var.gc;
                apcVar.n = new yv9(this, (byte) 23);
                apcVar.c(false);
                yd2Var.gc.b(!z);
                yd2Var.gc.d(true);
                yd2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                gn8 gn8Var = photoViewer.W8;
                if (gn8Var != null && (tp4Var = gn8Var.e) != null) {
                    apc apcVar2 = tp4Var.I;
                    apcVar2.c(false);
                    apcVar2.b(z2);
                    apcVar2.d(true);
                    ls1 ls1Var = tp4Var.q;
                    if (ls1Var != null) {
                        ls1Var.invalidate();
                    }
                    mp4 mp4Var = tp4Var.o;
                    if (mp4Var != null) {
                        mp4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        tp4 tp4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd2 yd2Var = (yd2) obj;
                yd2Var.gc.e(Math.abs(j));
                if (z) {
                    yd2Var.T5.b0 = f;
                    yd2Var.b4();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.e(Math.abs(j));
                if (z) {
                    photoViewer.q3.h(false, f);
                    photoViewer.r3.invalidate();
                }
                gn8 gn8Var = photoViewer.W8;
                if (gn8Var != null && (tp4Var = gn8Var.e) != null) {
                    tp4Var.I.e(0L);
                    if (z) {
                        tp4Var.L = f;
                        ls1 ls1Var = tp4Var.q;
                        if (ls1Var != null) {
                            ls1Var.invalidate();
                        }
                        mp4 mp4Var = tp4Var.o;
                        if (mp4Var != null) {
                            mp4Var.invalidate();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
