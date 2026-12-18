package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class fr3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public fr3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                b68 b68Var = (b68) view;
                float min = Math.min(19.0f, (float) Math.floor(b68Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = b68Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(b68Var.f, min);
                b68Var.I = ofFloat;
                ofFloat.setDuration(250L);
                b68Var.I.addUpdateListener(new m02(b68Var, x, y, (byte) 6));
                b68Var.I.start();
                return true;
            case 3:
                h9c h9cVar = (h9c) view;
                int i = h9cVar.g6;
                if (h9cVar.te != 2 || l47.d0(i).S() == null) {
                    return false;
                }
                boolean O5 = h9cVar.getMessageObject().O5(vk9.b(l47.d0(i).S()), false);
                h9cVar.D3(h9cVar.getMessageObject(), null, false, false, false, false);
                h9cVar.requestLayout();
                rk9.b(false);
                if (O5) {
                    k9c k9cVar = h9cVar.ue;
                    rk9.d(k9cVar.y, null, k9cVar.r[1], null, motionEvent.getX(), motionEvent.getY(), vk9.b(l47.d0(i).S()), h9cVar.g6, 0);
                    rk9.f();
                }
                h9cVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                gr3 gr3Var = (gr3) view;
                gr3Var.n = true;
                gr3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((b68) view).H.forceFinished(true);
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
                b68 b68Var = (b68) this.b;
                b68Var.S = 0;
                b68Var.R = 0;
                b68Var.H.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                b68Var.postInvalidateOnAnimation();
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
                b15 b15Var = ((gr3) view).a;
                b15Var.d -= f * 0.5f;
                b15Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((b68) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                gr3 gr3Var = (gr3) view;
                b15 b15Var = gr3Var.a;
                if (Math.abs(b15Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, gr3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    gr3Var.a();
                    float f = b15Var.d;
                    float f2 = b15Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gr3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    gr3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    gr3Var.d.addUpdateListener(new vm(this, f, x, f2, y, (byte) 2));
                    gr3Var.d.addListener(new bk2(this, (byte) 14));
                    gr3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                bd7 bd7Var = ((ad7) view).e;
                if (!bd7Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (bd7Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= bd7Var.f.getRight() || bd7Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= bd7Var.f.getBottom())) {
                    bd7Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
