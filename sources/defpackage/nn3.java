package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class nn3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public nn3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                ex7 ex7Var = (ex7) view;
                float min = Math.min(19.0f, (float) Math.floor(ex7Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = ex7Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ex7Var.f, min);
                ex7Var.I = ofFloat;
                ofFloat.setDuration(250L);
                ex7Var.I.addUpdateListener(new hy1(ex7Var, x, y, (byte) 6));
                ex7Var.I.start();
                return true;
            case 3:
                mxe mxeVar = (mxe) view;
                int i = mxeVar.g6;
                if (mxeVar.bf != 2 || cw6.e0(i).T() == null) {
                    return false;
                }
                boolean X5 = mxeVar.getMessageObject().X5(p99.c(cw6.e0(i).T()), false);
                mxeVar.P3(mxeVar.getMessageObject(), null, false, false, false, false);
                mxeVar.requestLayout();
                l99.b(false);
                if (X5) {
                    pxe pxeVar = mxeVar.cf;
                    l99.d(pxeVar.y, null, pxeVar.r[1], null, motionEvent.getX(), motionEvent.getY(), p99.c(cw6.e0(i).T()), mxeVar.g6, 0);
                    l99.f();
                }
                mxeVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                on3 on3Var = (on3) view;
                on3Var.n = true;
                on3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((ex7) view).H.forceFinished(true);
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
                ex7 ex7Var = (ex7) this.b;
                ex7Var.S = 0;
                ex7Var.R = 0;
                ex7Var.H.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                ex7Var.postInvalidateOnAnimation();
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
                lv4 lv4Var = ((on3) view).a;
                lv4Var.d -= f * 0.5f;
                lv4Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((ex7) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                on3 on3Var = (on3) view;
                lv4 lv4Var = on3Var.a;
                if (Math.abs(lv4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, on3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    on3Var.a();
                    float f = lv4Var.d;
                    float f2 = lv4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    on3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    on3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    on3Var.d.addUpdateListener(new in(this, f, x, f2, y, (byte) 2));
                    on3Var.d.addListener(new qf2(this, (byte) 15));
                    on3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                r47 r47Var = ((q47) view).e;
                if (!r47Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (r47Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= r47Var.f.getRight() || r47Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= r47Var.f.getBottom())) {
                    r47Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
