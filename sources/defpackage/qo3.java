package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class qo3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public qo3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                a1c a1cVar = (a1c) this.b;
                int i = a1cVar.d6;
                boolean z = false;
                if (a1cVar.me == 2 && qy6.d0(i).S() != null) {
                    boolean L5 = a1cVar.getMessageObject().L5(yd9.b(qy6.d0(i).S()), false);
                    a1cVar.B3(a1cVar.getMessageObject(), null, false, false, false, false);
                    a1cVar.requestLayout();
                    ud9.b(false);
                    z = true;
                    if (L5) {
                        d1c d1cVar = a1cVar.ne;
                        ud9.d(d1cVar.y, null, d1cVar.r[1], null, motionEvent.getX(), motionEvent.getY(), yd9.b(qy6.d0(i).S()), a1cVar.d6, 0);
                        ud9.f();
                    }
                    a1cVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                ro3 ro3Var = (ro3) this.b;
                ro3Var.n = true;
                ro3Var.a();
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
                xw4 xw4Var = ((ro3) this.b).a;
                xw4Var.d -= f * 0.5f;
                xw4Var.i -= f2 * 0.05f;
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
                ro3 ro3Var = (ro3) view;
                xw4 xw4Var = ro3Var.a;
                if (Math.abs(xw4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ro3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ro3Var.a();
                    float f = xw4Var.d;
                    float f2 = xw4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ro3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    ro3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    ro3Var.d.addUpdateListener(new um(this, f, x, f2, y, (byte) 3));
                    ro3Var.d.addListener(new zi2(this, (byte) 13));
                    ro3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                j77 j77Var = ((i77) view).e;
                if (!j77Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (j77Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= j77Var.f.getRight() || j77Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= j77Var.f.getBottom())) {
                    j77Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
