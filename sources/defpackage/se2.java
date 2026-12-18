package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class se2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public se2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        nt4 nt4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bf2 bf2Var = (bf2) obj;
                bf2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bf2Var.nc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.h1(obtain);
                photoViewer.D1.d(false);
                zt8 zt8Var = photoViewer.Z8;
                if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
                    nt4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        nt4 nt4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bf2 bf2Var = (bf2) obj;
                iyc iycVar = bf2Var.nc;
                iycVar.n = new ha5(this);
                iycVar.c(false);
                bf2Var.nc.b(!z);
                bf2Var.nc.d(true);
                bf2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                zt8 zt8Var = photoViewer.Z8;
                if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
                    iyc iycVar2 = nt4Var.J;
                    iycVar2.c(false);
                    iycVar2.b(z2);
                    iycVar2.d(true);
                    dt1 dt1Var = nt4Var.r;
                    if (dt1Var != null) {
                        dt1Var.invalidate();
                    }
                    ft4 ft4Var = nt4Var.p;
                    if (ft4Var != null) {
                        ft4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        nt4 nt4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bf2 bf2Var = (bf2) obj;
                bf2Var.nc.e(Math.abs(j));
                if (z) {
                    bf2Var.W5.b0 = f;
                    bf2Var.d4();
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.e(Math.abs(j));
                if (z) {
                    photoViewer.t3.h(false, f);
                    photoViewer.u3.invalidate();
                }
                zt8 zt8Var = photoViewer.Z8;
                if (zt8Var != null && (nt4Var = zt8Var.e) != null) {
                    nt4Var.J.e(0L);
                    if (z) {
                        nt4Var.M = f;
                        dt1 dt1Var = nt4Var.r;
                        if (dt1Var != null) {
                            dt1Var.invalidate();
                        }
                        ft4 ft4Var = nt4Var.p;
                        if (ft4Var != null) {
                            ft4Var.invalidate();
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
