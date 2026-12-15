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
                r0c r0cVar = (r0c) this.b;
                int i = r0cVar.d6;
                boolean z = false;
                if (r0cVar.me == 2 && my6.d0(i).S() != null) {
                    boolean L5 = r0cVar.getMessageObject().L5(ud9.b(my6.d0(i).S()), false);
                    r0cVar.A3(r0cVar.getMessageObject(), null, false, false, false, false);
                    r0cVar.requestLayout();
                    qd9.b(false);
                    z = true;
                    if (L5) {
                        u0c u0cVar = r0cVar.ne;
                        qd9.d(u0cVar.y, null, u0cVar.r[1], null, motionEvent.getX(), motionEvent.getY(), ud9.b(my6.d0(i).S()), r0cVar.d6, 0);
                        qd9.f();
                    }
                    r0cVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                uw4 uw4Var = ((ro3) this.b).a;
                uw4Var.d -= f * 0.5f;
                uw4Var.i -= f2 * 0.05f;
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
                uw4 uw4Var = ro3Var.a;
                if (Math.abs(uw4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ro3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ro3Var.a();
                    float f = uw4Var.d;
                    float f2 = uw4Var.i;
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
                f77 f77Var = ((e77) view).e;
                if (!f77Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (f77Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= f77Var.f.getRight() || f77Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= f77Var.f.getBottom())) {
                    f77Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
