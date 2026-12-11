package defpackage;

import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import org.telegram.messenger.video.OldVideoPlayerRewinder;
import org.telegram.ui.PhotoViewer;
public final class kd2 extends OldVideoPlayerRewinder {
    public final byte a;
    public final Object b;

    public kd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onRewindCanceled() {
        ep4 ep4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                td2 td2Var = (td2) obj;
                td2Var.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                td2Var.dc.d(false);
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.h1(obtain);
                photoViewer.A1.d(false);
                dm8 dm8Var = photoViewer.W8;
                if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
                    ep4Var.I.d(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewindStart(boolean z) {
        ep4 ep4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                td2 td2Var = (td2) obj;
                zmc zmcVar = td2Var.dc;
                zmcVar.n = new xhd(this);
                zmcVar.c(false);
                td2Var.dc.b(!z);
                td2Var.dc.d(true);
                td2Var.invalidate();
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.A1.c(false);
                boolean z2 = !z;
                photoViewer.A1.b(z2);
                photoViewer.A1.d(true);
                photoViewer.f0.invalidate();
                dm8 dm8Var = photoViewer.W8;
                if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
                    zmc zmcVar2 = ep4Var.I;
                    zmcVar2.c(false);
                    zmcVar2.b(z2);
                    zmcVar2.d(true);
                    cp4 cp4Var = ep4Var.q;
                    if (cp4Var != null) {
                        cp4Var.invalidate();
                    }
                    wo4 wo4Var = ep4Var.o;
                    if (wo4Var != null) {
                        wo4Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateRewindProgressUi(long j, float f, boolean z) {
        ep4 ep4Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                td2 td2Var = (td2) obj;
                td2Var.dc.e(Math.abs(j));
                if (z) {
                    td2Var.S5.b0 = f;
                    td2Var.Y3();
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
                dm8 dm8Var = photoViewer.W8;
                if (dm8Var != null && (ep4Var = dm8Var.e) != null) {
                    ep4Var.I.e(0L);
                    if (z) {
                        ep4Var.L = f;
                        cp4 cp4Var = ep4Var.q;
                        if (cp4Var != null) {
                            cp4Var.invalidate();
                        }
                        wo4 wo4Var = ep4Var.o;
                        if (wo4Var != null) {
                            wo4Var.invalidate();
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
