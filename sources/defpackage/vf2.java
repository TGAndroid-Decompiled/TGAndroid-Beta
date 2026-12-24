package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class vf2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public vf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        su4 su4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eg2 eg2Var = (eg2) obj;
                eg2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                eg2Var.nc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                lv8 lv8Var = photoViewer.Z8;
                if (lv8Var != null && (su4Var = lv8Var.e) != null) {
                    su4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        su4 su4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eg2 eg2Var = (eg2) obj;
                t0d t0dVar = eg2Var.nc;
                t0dVar.n = new qb5(this);
                t0dVar.c(false);
                eg2Var.nc.b(!z);
                eg2Var.nc.d(true);
                eg2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                lv8 lv8Var = photoViewer.Z8;
                if (lv8Var != null && (su4Var = lv8Var.e) != null) {
                    t0d t0dVar2 = su4Var.J;
                    t0dVar2.c(false);
                    t0dVar2.b(z2);
                    t0dVar2.d(true);
                    dd ddVar = su4Var.r;
                    if (ddVar != null) {
                        ddVar.invalidate();
                    }
                    lu4 lu4Var = su4Var.p;
                    if (lu4Var != null) {
                        lu4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        su4 su4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eg2 eg2Var = (eg2) obj;
                eg2Var.nc.e(Math.abs(j));
                if (z) {
                    eg2Var.W5.b0 = f;
                    eg2Var.n4();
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
                lv8 lv8Var = photoViewer.Z8;
                if (lv8Var != null && (su4Var = lv8Var.e) != null) {
                    su4Var.J.e(0L);
                    if (z) {
                        su4Var.M = f;
                        dd ddVar = su4Var.r;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                        lu4 lu4Var = su4Var.p;
                        if (lu4Var != null) {
                            lu4Var.invalidate();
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
