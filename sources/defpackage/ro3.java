package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class ro3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public ro3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                e18 e18Var = (e18) view;
                float min = Math.min(19.0f, (float) Math.floor(e18Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = e18Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(e18Var.f, min);
                e18Var.F = ofFloat;
                ofFloat.setDuration(250L);
                e18Var.F.addUpdateListener(new gz1(e18Var, x, y, (byte) 6));
                e18Var.F.start();
                return true;
            case 3:
                m3c m3cVar = (m3c) view;
                int i = m3cVar.d6;
                if (m3cVar.Ce != 2 || uz6.e0(i).T() == null) {
                    return false;
                }
                boolean T5 = m3cVar.getMessageObject().T5(vf9.b(uz6.e0(i).T()), false);
                m3cVar.L3(m3cVar.getMessageObject(), null, false, false, false, false);
                m3cVar.requestLayout();
                rf9.b(false);
                if (T5) {
                    p3c p3cVar = m3cVar.De;
                    rf9.d(p3cVar.y, null, p3cVar.r[1], null, motionEvent.getX(), motionEvent.getY(), vf9.b(uz6.e0(i).T()), m3cVar.d6, 0);
                    rf9.f();
                }
                m3cVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
                return true;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                so3 so3Var = (so3) view;
                so3Var.n = true;
                so3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((e18) view).E.forceFinished(true);
                break;
            default:
                return super.onDown(motionEvent);
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 2:
                e18 e18Var = (e18) this.b;
                e18Var.P = 0;
                e18Var.O = 0;
                e18Var.E.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                e18Var.postInvalidateOnAnimation();
                return true;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ex4 ex4Var = ((so3) view).a;
                ex4Var.d -= f * 0.5f;
                ex4Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((e18) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                so3 so3Var = (so3) view;
                ex4 ex4Var = so3Var.a;
                if (Math.abs(ex4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, so3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    so3Var.a();
                    float f = ex4Var.d;
                    float f2 = ex4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    so3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    so3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    so3Var.d.addUpdateListener(new um(this, f, x, f2, y, (byte) 3));
                    so3Var.d.addListener(new zi2(this, (byte) 13));
                    so3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                o87 o87Var = ((n87) view).e;
                if (!o87Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (o87Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= o87Var.f.getRight() || o87Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= o87Var.f.getBottom())) {
                    o87Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
