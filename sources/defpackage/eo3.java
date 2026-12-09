package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class eo3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public eo3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                fzb fzbVar = (fzb) this.b;
                int i = fzbVar.c6;
                boolean z = false;
                if (fzbVar.Qd == 2 && dy6.d0(i).S() != null) {
                    boolean I5 = fzbVar.getMessageObject().I5(bd9.b(dy6.d0(i).S()), false);
                    fzbVar.w3(fzbVar.getMessageObject(), null, false, false, false, false);
                    fzbVar.requestLayout();
                    xc9.b(false);
                    z = true;
                    if (I5) {
                        gzb gzbVar = fzbVar.Rd;
                        xc9.d(gzbVar.x, null, gzbVar.n[1], null, motionEvent.getX(), motionEvent.getY(), bd9.b(dy6.d0(i).S()), fzbVar.c6, 0);
                        xc9.f();
                    }
                    fzbVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 11));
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
                fo3 fo3Var = (fo3) this.b;
                fo3Var.n = true;
                fo3Var.a();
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
                jw4 jw4Var = ((fo3) this.b).a;
                jw4Var.d -= f * 0.5f;
                jw4Var.i -= f2 * 0.05f;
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
                fo3 fo3Var = (fo3) view;
                jw4 jw4Var = fo3Var.a;
                if (Math.abs(jw4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, fo3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    fo3Var.a();
                    float f = jw4Var.d;
                    float f2 = jw4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fo3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    fo3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    fo3Var.d.addUpdateListener(new um(this, f, x, f2, y, (byte) 3));
                    fo3Var.d.addListener(new ni2(this, (byte) 13));
                    fo3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                w67 w67Var = ((v67) view).e;
                if (!w67Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (w67Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= w67Var.f.getRight() || w67Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= w67Var.f.getBottom())) {
                    w67Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
