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
                owb owbVar = (owb) this.b;
                int i = owbVar.d6;
                boolean z = false;
                if (owbVar.Sd == 2 && gw6.d0(i).S() != null) {
                    boolean H5 = owbVar.getMessageObject().H5(ea9.b(gw6.d0(i).S()), false);
                    owbVar.z3(owbVar.getMessageObject(), null, false, false, false, false);
                    owbVar.requestLayout();
                    aa9.b(false);
                    z = true;
                    if (H5) {
                        pwb pwbVar = owbVar.Td;
                        aa9.d(pwbVar.x, null, pwbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), ea9.b(gw6.d0(i).S()), owbVar.d6, 0);
                        aa9.f();
                    }
                    owbVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 11));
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
                pv4 pv4Var = ((wn3) this.b).a;
                pv4Var.d -= f * 0.5f;
                pv4Var.i -= f2 * 0.05f;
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
                pv4 pv4Var = wn3Var.a;
                if (Math.abs(pv4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, wn3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    wn3Var.a();
                    float f = pv4Var.d;
                    float f2 = pv4Var.i;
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
                a57 a57Var = ((z47) view).e;
                if (!a57Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (a57Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= a57Var.f.getRight() || a57Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= a57Var.f.getBottom())) {
                    a57Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
