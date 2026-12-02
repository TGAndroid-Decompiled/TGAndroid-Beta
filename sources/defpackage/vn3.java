package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class vn3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public vn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                pwb pwbVar = (pwb) this.b;
                int i = pwbVar.d6;
                boolean z = false;
                if (pwbVar.Sd == 2 && hw6.d0(i).S() != null) {
                    boolean H5 = pwbVar.getMessageObject().H5(fa9.b(hw6.d0(i).S()), false);
                    pwbVar.z3(pwbVar.getMessageObject(), null, false, false, false, false);
                    pwbVar.requestLayout();
                    ba9.b(false);
                    z = true;
                    if (H5) {
                        qwb qwbVar = pwbVar.Td;
                        ba9.d(qwbVar.x, null, qwbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), fa9.b(hw6.d0(i).S()), pwbVar.d6, 0);
                        ba9.f();
                    }
                    pwbVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 11));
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
                wn3 wn3Var = (wn3) this.b;
                wn3Var.n = true;
                wn3Var.a();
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
                qv4 qv4Var = ((wn3) this.b).a;
                qv4Var.d -= f * 0.5f;
                qv4Var.i -= f2 * 0.05f;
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
                wn3 wn3Var = (wn3) view;
                qv4 qv4Var = wn3Var.a;
                if (Math.abs(qv4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, wn3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    wn3Var.a();
                    float f = qv4Var.d;
                    float f2 = qv4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wn3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    wn3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    wn3Var.d.addUpdateListener(new hm(this, f, x, f2, y, (byte) 3));
                    wn3Var.d.addListener(new ei2(this, (byte) 13));
                    wn3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                b57 b57Var = ((a57) view).e;
                if (!b57Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (b57Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= b57Var.f.getRight() || b57Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= b57Var.f.getBottom())) {
                    b57Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
