package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class uf2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public uf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        qu4 qu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dg2 dg2Var = (dg2) obj;
                dg2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                dg2Var.nc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                lu8 lu8Var = photoViewer.Z8;
                if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
                    qu4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        qu4 qu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dg2 dg2Var = (dg2) obj;
                hzc hzcVar = dg2Var.nc;
                hzcVar.n = new ob5(this);
                hzcVar.c(false);
                dg2Var.nc.b(!z);
                dg2Var.nc.d(true);
                dg2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                lu8 lu8Var = photoViewer.Z8;
                if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
                    hzc hzcVar2 = qu4Var.J;
                    hzcVar2.c(false);
                    hzcVar2.b(z2);
                    hzcVar2.d(true);
                    dd ddVar = qu4Var.r;
                    if (ddVar != null) {
                        ddVar.invalidate();
                    }
                    ju4 ju4Var = qu4Var.p;
                    if (ju4Var != null) {
                        ju4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        qu4 qu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dg2 dg2Var = (dg2) obj;
                dg2Var.nc.e(Math.abs(j));
                if (z) {
                    dg2Var.W5.b0 = f;
                    dg2Var.n4();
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
                lu8 lu8Var = photoViewer.Z8;
                if (lu8Var != null && (qu4Var = lu8Var.e) != null) {
                    qu4Var.J.e(0L);
                    if (z) {
                        qu4Var.M = f;
                        dd ddVar = qu4Var.r;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                        ju4 ju4Var = qu4Var.p;
                        if (ju4Var != null) {
                            ju4Var.invalidate();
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
