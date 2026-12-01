package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class dn3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public dn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                uvb uvbVar = (uvb) this.b;
                int i = uvbVar.a6;
                boolean z = false;
                if (uvbVar.Pd == 2 && ov6.d0(i).S() != null) {
                    boolean G5 = uvbVar.getMessageObject().G5(m99.b(ov6.d0(i).S()), false);
                    uvbVar.z3(uvbVar.getMessageObject(), null, false, false, false, false);
                    uvbVar.requestLayout();
                    i99.b(false);
                    z = true;
                    if (G5) {
                        vvb vvbVar = uvbVar.Qd;
                        i99.d(vvbVar.x, null, vvbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), m99.b(ov6.d0(i).S()), uvbVar.a6, 0);
                        i99.f();
                    }
                    uvbVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 11));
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
                en3 en3Var = (en3) this.b;
                en3Var.n = true;
                en3Var.a();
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
                xu4 xu4Var = ((en3) this.b).a;
                xu4Var.d -= f * 0.5f;
                xu4Var.i -= f2 * 0.05f;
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
                en3 en3Var = (en3) view;
                xu4 xu4Var = en3Var.a;
                if (Math.abs(xu4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, en3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    en3Var.a();
                    float f = xu4Var.d;
                    float f2 = xu4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    en3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    en3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    en3Var.d.addUpdateListener(new zl(this, f, x, f2, y, (byte) 3));
                    en3Var.d.addListener(new rh2(this, (byte) 13));
                    en3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                i47 i47Var = ((h47) view).e;
                if (!i47Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (i47Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= i47Var.f.getRight() || i47Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= i47Var.f.getBottom())) {
                    i47Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
