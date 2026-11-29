package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class fn3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public fn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                utb utbVar = (utb) this.b;
                int i = utbVar.a6;
                boolean z = false;
                if (utbVar.Pd == 2 && iu6.d0(i).S() != null) {
                    boolean G5 = utbVar.getMessageObject().G5(l79.b(iu6.d0(i).S()), false);
                    utbVar.z3(utbVar.getMessageObject(), null, false, false, false, false);
                    utbVar.requestLayout();
                    h79.b(false);
                    z = true;
                    if (G5) {
                        vtb vtbVar = utbVar.Qd;
                        h79.d(vtbVar.x, null, vtbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), l79.b(iu6.d0(i).S()), utbVar.a6, 0);
                        h79.f();
                    }
                    utbVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 11));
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
                gn3 gn3Var = (gn3) this.b;
                gn3Var.n = true;
                gn3Var.a();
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
                au4 au4Var = ((gn3) this.b).a;
                au4Var.d -= f * 0.5f;
                au4Var.i -= f2 * 0.05f;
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
                gn3 gn3Var = (gn3) view;
                au4 au4Var = gn3Var.a;
                if (Math.abs(au4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, gn3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    gn3Var.a();
                    float f = au4Var.d;
                    float f2 = au4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gn3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    gn3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    gn3Var.d.addUpdateListener(new an(this, f, x, f2, y, (byte) 3));
                    gn3Var.d.addListener(new wh2(this, (byte) 13));
                    gn3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                b37 b37Var = ((a37) view).e;
                if (!b37Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (b37Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= b37Var.f.getRight() || b37Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= b37Var.f.getBottom())) {
                    b37Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
