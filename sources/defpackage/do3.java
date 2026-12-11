package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class do3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public do3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                bzb bzbVar = (bzb) this.b;
                int i = bzbVar.c6;
                boolean z = false;
                if (bzbVar.be == 2 && rx6.d0(i).S() != null) {
                    boolean J5 = bzbVar.getMessageObject().J5(sc9.b(rx6.d0(i).S()), false);
                    bzbVar.A3(bzbVar.getMessageObject(), null, false, false, false, false);
                    bzbVar.requestLayout();
                    oc9.b(false);
                    z = true;
                    if (J5) {
                        czb czbVar = bzbVar.ce;
                        oc9.d(czbVar.x, null, czbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), sc9.b(rx6.d0(i).S()), bzbVar.c6, 0);
                        oc9.f();
                    }
                    bzbVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 10));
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
                eo3 eo3Var = (eo3) this.b;
                eo3Var.n = true;
                eo3Var.a();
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
                hw4 hw4Var = ((eo3) this.b).a;
                hw4Var.d -= f * 0.5f;
                hw4Var.i -= f2 * 0.05f;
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
                eo3 eo3Var = (eo3) view;
                hw4 hw4Var = eo3Var.a;
                if (Math.abs(hw4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, eo3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    eo3Var.a();
                    float f = hw4Var.d;
                    float f2 = hw4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    eo3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    eo3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    eo3Var.d.addUpdateListener(new tm(this, f, x, f2, y, (byte) 3));
                    eo3Var.d.addListener(new ni2(this, (byte) 13));
                    eo3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                k67 k67Var = ((j67) view).e;
                if (!k67Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (k67Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= k67Var.f.getRight() || k67Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= k67Var.f.getBottom())) {
                    k67Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
