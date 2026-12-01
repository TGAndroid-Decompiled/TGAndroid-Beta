package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class pc2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public pc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        xn4 xn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                yc2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                yc2Var.bc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                aj8 aj8Var = photoViewer.V8;
                if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
                    xn4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        xn4 xn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                vjc vjcVar = yc2Var.bc;
                vjcVar.n = new red(this);
                vjcVar.c(false);
                yc2Var.bc.b(!z);
                yc2Var.bc.d(true);
                yc2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                aj8 aj8Var = photoViewer.V8;
                if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
                    vjc vjcVar2 = xn4Var.I;
                    vjcVar2.c(false);
                    vjcVar2.b(z2);
                    vjcVar2.d(true);
                    vn4 vn4Var = xn4Var.q;
                    if (vn4Var != null) {
                        vn4Var.invalidate();
                    }
                    on4 on4Var = xn4Var.o;
                    if (on4Var != null) {
                        on4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        xn4 xn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                yc2Var.bc.e(Math.abs(j));
                if (z) {
                    yc2Var.Q5.b0 = f;
                    yc2Var.W3();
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
                aj8 aj8Var = photoViewer.V8;
                if (aj8Var != null && (xn4Var = aj8Var.e) != null) {
                    xn4Var.I.e(0L);
                    if (z) {
                        xn4Var.L = f;
                        vn4 vn4Var = xn4Var.q;
                        if (vn4Var != null) {
                            vn4Var.invalidate();
                        }
                        on4 on4Var = xn4Var.o;
                        if (on4Var != null) {
                            on4Var.invalidate();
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
