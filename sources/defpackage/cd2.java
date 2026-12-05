package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class cd2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public cd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        zo4 zo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                ld2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ld2Var.ec.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                zk8 zk8Var = photoViewer.V8;
                if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
                    zo4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        zo4 zo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                hmc hmcVar = ld2Var.ec;
                hmcVar.n = new ghd(this);
                hmcVar.c(false);
                ld2Var.ec.b(!z);
                ld2Var.ec.d(true);
                ld2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                zk8 zk8Var = photoViewer.V8;
                if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
                    hmc hmcVar2 = zo4Var.I;
                    hmcVar2.c(false);
                    hmcVar2.b(z2);
                    hmcVar2.d(true);
                    xo4 xo4Var = zo4Var.q;
                    if (xo4Var != null) {
                        xo4Var.invalidate();
                    }
                    ro4 ro4Var = zo4Var.o;
                    if (ro4Var != null) {
                        ro4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        zo4 zo4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld2 ld2Var = (ld2) obj;
                ld2Var.ec.e(Math.abs(j));
                if (z) {
                    ld2Var.T5.b0 = f;
                    ld2Var.X3();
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
                zk8 zk8Var = photoViewer.V8;
                if (zk8Var != null && (zo4Var = zk8Var.e) != null) {
                    zo4Var.I.e(0L);
                    if (z) {
                        zo4Var.L = f;
                        xo4 xo4Var = zo4Var.q;
                        if (xo4Var != null) {
                            xo4Var.invalidate();
                        }
                        ro4 ro4Var = zo4Var.o;
                        if (ro4Var != null) {
                            ro4Var.invalidate();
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
