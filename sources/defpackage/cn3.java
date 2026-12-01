package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class cn3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public cn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                wvb wvbVar = (wvb) this.b;
                int i = wvbVar.a6;
                boolean z = false;
                if (wvbVar.Pd == 2 && nv6.d0(i).S() != null) {
                    boolean G5 = wvbVar.getMessageObject().G5(o99.b(nv6.d0(i).S()), false);
                    wvbVar.z3(wvbVar.getMessageObject(), null, false, false, false, false);
                    wvbVar.requestLayout();
                    k99.b(false);
                    z = true;
                    if (G5) {
                        xvb xvbVar = wvbVar.Qd;
                        k99.d(xvbVar.x, null, xvbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), o99.b(nv6.d0(i).S()), wvbVar.a6, 0);
                        k99.f();
                    }
                    wvbVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 11));
                }
                return z;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                dn3 dn3Var = (dn3) this.b;
                dn3Var.n = true;
                dn3Var.a();
                return true;
            case 1:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                wu4 wu4Var = ((dn3) this.b).a;
                wu4Var.d -= f * 0.5f;
                wu4Var.i -= f2 * 0.05f;
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                dn3 dn3Var = (dn3) view;
                wu4 wu4Var = dn3Var.a;
                if (Math.abs(wu4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, dn3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    dn3Var.a();
                    float f = wu4Var.d;
                    float f2 = wu4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dn3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    dn3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    dn3Var.d.addUpdateListener(new zl(this, f, x, f2, y, (byte) 3));
                    dn3Var.d.addListener(new rh2(this, (byte) 13));
                    dn3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                h47 h47Var = ((g47) view).e;
                if (!h47Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (h47Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= h47Var.f.getRight() || h47Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= h47Var.f.getBottom())) {
                    h47Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
