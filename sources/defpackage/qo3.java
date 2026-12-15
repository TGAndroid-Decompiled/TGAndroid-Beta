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
                c1c c1cVar = (c1c) this.b;
                int i = c1cVar.d6;
                boolean z = false;
                if (c1cVar.me == 2 && sy6.d0(i).S() != null) {
                    boolean L5 = c1cVar.getMessageObject().L5(ae9.b(sy6.d0(i).S()), false);
                    c1cVar.B3(c1cVar.getMessageObject(), null, false, false, false, false);
                    c1cVar.requestLayout();
                    wd9.b(false);
                    z = true;
                    if (L5) {
                        f1c f1cVar = c1cVar.ne;
                        wd9.d(f1cVar.y, null, f1cVar.r[1], null, motionEvent.getX(), motionEvent.getY(), ae9.b(sy6.d0(i).S()), c1cVar.d6, 0);
                        wd9.f();
                    }
                    c1cVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                zw4 zw4Var = ((ro3) this.b).a;
                zw4Var.d -= f * 0.5f;
                zw4Var.i -= f2 * 0.05f;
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
                zw4 zw4Var = ro3Var.a;
                if (Math.abs(zw4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ro3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ro3Var.a();
                    float f = zw4Var.d;
                    float f2 = zw4Var.i;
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
                l77 l77Var = ((k77) view).e;
                if (!l77Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (l77Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= l77Var.f.getRight() || l77Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= l77Var.f.getBottom())) {
                    l77Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
