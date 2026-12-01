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
        wn4 wn4Var;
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
                yi8 yi8Var = photoViewer.V8;
                if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
                    wn4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        wn4 wn4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc2 yc2Var = (yc2) obj;
                sjc sjcVar = yc2Var.bc;
                sjcVar.n = new oed(this);
                sjcVar.c(false);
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
                yi8 yi8Var = photoViewer.V8;
                if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
                    sjc sjcVar2 = wn4Var.I;
                    sjcVar2.c(false);
                    sjcVar2.b(z2);
                    sjcVar2.d(true);
                    un4 un4Var = wn4Var.q;
                    if (un4Var != null) {
                        un4Var.invalidate();
                    }
                    nn4 nn4Var = wn4Var.o;
                    if (nn4Var != null) {
                        nn4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        wn4 wn4Var;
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
                yi8 yi8Var = photoViewer.V8;
                if (yi8Var != null && (wn4Var = yi8Var.e) != null) {
                    wn4Var.I.e(0L);
                    if (z) {
                        wn4Var.L = f;
                        un4 un4Var = wn4Var.q;
                        if (un4Var != null) {
                            un4Var.invalidate();
                        }
                        nn4 nn4Var = wn4Var.o;
                        if (nn4Var != null) {
                            nn4Var.invalidate();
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
