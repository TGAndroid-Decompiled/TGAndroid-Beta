package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class im3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public im3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                htb htbVar = (htb) this.b;
                int i = htbVar.a6;
                boolean z = false;
                if (htbVar.Pd == 2 && ot6.d0(i).S() != null) {
                    boolean G5 = htbVar.getMessageObject().G5(e79.b(ot6.d0(i).S()), false);
                    htbVar.z3(htbVar.getMessageObject(), null, false, false, false, false);
                    htbVar.requestLayout();
                    a79.b(false);
                    z = true;
                    if (G5) {
                        itb itbVar = htbVar.Qd;
                        a79.d(itbVar.x, null, itbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), e79.b(ot6.d0(i).S()), htbVar.a6, 0);
                        a79.f();
                    }
                    htbVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 11));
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
                jm3 jm3Var = (jm3) this.b;
                jm3Var.n = true;
                jm3Var.a();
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
                vt4 vt4Var = ((jm3) this.b).a;
                vt4Var.d -= f * 0.5f;
                vt4Var.i -= f2 * 0.05f;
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
                jm3 jm3Var = (jm3) view;
                vt4 vt4Var = jm3Var.a;
                if (Math.abs(vt4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, jm3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    jm3Var.a();
                    float f = vt4Var.d;
                    float f2 = vt4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jm3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    jm3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    jm3Var.d.addUpdateListener(new zl(this, f, x, f2, y, (byte) 3));
                    jm3Var.d.addListener(new ln2(this, (byte) 11));
                    jm3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                h27 h27Var = ((g27) view).e;
                if (!h27Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (h27Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= h27Var.f.getRight() || h27Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= h27Var.f.getBottom())) {
                    h27Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
