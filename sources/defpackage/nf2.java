package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class nf2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public nf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                wf2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                wf2Var.nc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    mu4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                yje yjeVar = wf2Var.nc;
                yjeVar.n = new xv6(this);
                yjeVar.c(false);
                wf2Var.nc.b(!z);
                wf2Var.nc.d(true);
                wf2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    yje yjeVar2 = mu4Var.J;
                    yjeVar2.c(false);
                    yjeVar2.b(z2);
                    yjeVar2.d(true);
                    dd ddVar = mu4Var.r;
                    if (ddVar != null) {
                        ddVar.invalidate();
                    }
                    eu4 eu4Var = mu4Var.p;
                    if (eu4Var != null) {
                        eu4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        mu4 mu4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wf2 wf2Var = (wf2) obj;
                wf2Var.nc.e(Math.abs(j));
                if (z) {
                    wf2Var.W5.b0 = f;
                    wf2Var.o4();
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
                hv8 hv8Var = photoViewer.Z8;
                if (hv8Var != null && (mu4Var = hv8Var.e) != null) {
                    mu4Var.J.e(0L);
                    if (z) {
                        mu4Var.M = f;
                        dd ddVar = mu4Var.r;
                        if (ddVar != null) {
                            ddVar.invalidate();
                        }
                        eu4 eu4Var = mu4Var.p;
                        if (eu4Var != null) {
                            eu4Var.invalidate();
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
