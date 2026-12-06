package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class bo3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public bo3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                lyb lybVar = (lyb) this.b;
                int i = lybVar.c6;
                boolean z = false;
                if (lybVar.Qd == 2 && yw6.d0(i).S() != null) {
                    boolean I5 = lybVar.getMessageObject().I5(wb9.b(yw6.d0(i).S()), false);
                    lybVar.w3(lybVar.getMessageObject(), null, false, false, false, false);
                    lybVar.requestLayout();
                    sb9.b(false);
                    z = true;
                    if (I5) {
                        myb mybVar = lybVar.Rd;
                        sb9.d(mybVar.x, null, mybVar.n[1], null, motionEvent.getX(), motionEvent.getY(), wb9.b(yw6.d0(i).S()), lybVar.c6, 0);
                        sb9.f();
                    }
                    lybVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 11));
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
                co3 co3Var = (co3) this.b;
                co3Var.n = true;
                co3Var.a();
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
                ew4 ew4Var = ((co3) this.b).a;
                ew4Var.d -= f * 0.5f;
                ew4Var.i -= f2 * 0.05f;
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
                co3 co3Var = (co3) view;
                ew4 ew4Var = co3Var.a;
                if (Math.abs(ew4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, co3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    co3Var.a();
                    float f = ew4Var.d;
                    float f2 = ew4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    co3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    co3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    co3Var.d.addUpdateListener(new nm(this, f, x, f2, y, (byte) 3));
                    co3Var.d.addListener(new ji2(this, (byte) 13));
                    co3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                s57 s57Var = ((r57) view).e;
                if (!s57Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (s57Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= s57Var.f.getRight() || s57Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= s57Var.f.getBottom())) {
                    s57Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
