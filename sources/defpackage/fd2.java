package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class fd2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public fd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        oq4 oq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                od2 od2Var = (od2) obj;
                od2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                od2Var.nc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.i1(obtain);
                photoViewer.D1.d(false);
                xm8 xm8Var = photoViewer.Z8;
                if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
                    oq4Var.J.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        oq4 oq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                od2 od2Var = (od2) obj;
                jaf jafVar = od2Var.nc;
                jafVar.n = new u6g(this);
                jafVar.c(false);
                od2Var.nc.b(!z);
                od2Var.nc.d(true);
                od2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.D1.c(false);
                boolean z2 = !z;
                photoViewer.D1.b(z2);
                photoViewer.D1.d(true);
                photoViewer.i0.invalidate();
                xm8 xm8Var = photoViewer.Z8;
                if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
                    jaf jafVar2 = oq4Var.J;
                    jafVar2.c(false);
                    jafVar2.b(z2);
                    jafVar2.d(true);
                    zc zcVar = oq4Var.r;
                    if (zcVar != null) {
                        zcVar.invalidate();
                    }
                    gq4 gq4Var = oq4Var.p;
                    if (gq4Var != null) {
                        gq4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        oq4 oq4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                od2 od2Var = (od2) obj;
                od2Var.nc.e(Math.abs(j));
                if (z) {
                    od2Var.W5.b0 = f;
                    od2Var.o4();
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
                xm8 xm8Var = photoViewer.Z8;
                if (xm8Var != null && (oq4Var = xm8Var.e) != null) {
                    oq4Var.J.e(0L);
                    if (z) {
                        oq4Var.M = f;
                        zc zcVar = oq4Var.r;
                        if (zcVar != null) {
                            zcVar.invalidate();
                        }
                        gq4 gq4Var = oq4Var.p;
                        if (gq4Var != null) {
                            gq4Var.invalidate();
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
