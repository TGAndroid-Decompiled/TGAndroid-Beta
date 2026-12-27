package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class ds3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public ds3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                l78 l78Var = (l78) view;
                float min = Math.min(19.0f, (float) Math.floor(l78Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = l78Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(l78Var.f, min);
                l78Var.I = ofFloat;
                ofFloat.setDuration(250L);
                l78Var.I.addUpdateListener(new d12(l78Var, x, y, (byte) 6));
                l78Var.I.start();
                return true;
            case 3:
                lud ludVar = (lud) view;
                int i = ludVar.g6;
                if (ludVar.Ne != 2 || q57.e0(i).T() == null) {
                    return false;
                }
                boolean V5 = ludVar.getMessageObject().V5(jm9.b(q57.e0(i).T()), false);
                ludVar.N3(ludVar.getMessageObject(), null, false, false, false, false);
                ludVar.requestLayout();
                fm9.b(false);
                if (V5) {
                    oud oudVar = ludVar.Oe;
                    fm9.d(oudVar.y, null, oudVar.r[1], null, motionEvent.getX(), motionEvent.getY(), jm9.b(q57.e0(i).T()), ludVar.g6, 0);
                    fm9.f();
                }
                ludVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                es3 es3Var = (es3) view;
                es3Var.n = true;
                es3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((l78) view).H.forceFinished(true);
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
                l78 l78Var = (l78) this.b;
                l78Var.S = 0;
                l78Var.R = 0;
                l78Var.H.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                l78Var.postInvalidateOnAnimation();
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
                a25 a25Var = ((es3) view).a;
                a25Var.d -= f * 0.5f;
                a25Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((l78) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                es3 es3Var = (es3) view;
                a25 a25Var = es3Var.a;
                if (Math.abs(a25Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, es3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    es3Var.a();
                    float f = a25Var.d;
                    float f2 = a25Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    es3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    es3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    es3Var.d.addUpdateListener(new tn(this, f, x, f2, y, (byte) 2));
                    es3Var.d.addListener(new qi2(this, (byte) 16));
                    es3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                he7 he7Var = ((ge7) view).e;
                if (!he7Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (he7Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= he7Var.f.getRight() || he7Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= he7Var.f.getBottom())) {
                    he7Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
