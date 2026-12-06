package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class hd2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public hd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        ap4 ap4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd2 qd2Var = (qd2) obj;
                qd2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                qd2Var.dc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                gl8 gl8Var = photoViewer.V8;
                if (gl8Var != null && (ap4Var = gl8Var.e) != null) {
                    ap4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        ap4 ap4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd2 qd2Var = (qd2) obj;
                omc omcVar = qd2Var.dc;
                omcVar.n = new in6(this);
                omcVar.c(false);
                qd2Var.dc.b(!z);
                qd2Var.dc.d(true);
                qd2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                gl8 gl8Var = photoViewer.V8;
                if (gl8Var != null && (ap4Var = gl8Var.e) != null) {
                    omc omcVar2 = ap4Var.I;
                    omcVar2.c(false);
                    omcVar2.b(z2);
                    omcVar2.d(true);
                    yo4 yo4Var = ap4Var.q;
                    if (yo4Var != null) {
                        yo4Var.invalidate();
                    }
                    so4 so4Var = ap4Var.o;
                    if (so4Var != null) {
                        so4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ap4 ap4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd2 qd2Var = (qd2) obj;
                qd2Var.dc.e(Math.abs(j));
                if (z) {
                    qd2Var.S5.b0 = f;
                    qd2Var.U3();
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
                gl8 gl8Var = photoViewer.V8;
                if (gl8Var != null && (ap4Var = gl8Var.e) != null) {
                    ap4Var.I.e(0L);
                    if (z) {
                        ap4Var.L = f;
                        yo4 yo4Var = ap4Var.q;
                        if (yo4Var != null) {
                            yo4Var.invalidate();
                        }
                        so4 so4Var = ap4Var.o;
                        if (so4Var != null) {
                            so4Var.invalidate();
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
