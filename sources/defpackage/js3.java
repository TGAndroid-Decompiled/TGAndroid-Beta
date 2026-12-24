package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class js3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public js3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                q78 q78Var = (q78) view;
                float min = Math.min(19.0f, (float) Math.floor(q78Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = q78Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(q78Var.f, min);
                q78Var.I = ofFloat;
                ofFloat.setDuration(250L);
                q78Var.I.addUpdateListener(new k12(q78Var, x, y, (byte) 6));
                q78Var.I.start();
                return true;
            case 3:
                jbc jbcVar = (jbc) view;
                int i = jbcVar.g6;
                if (jbcVar.Ne != 2 || x57.e0(i).T() == null) {
                    return false;
                }
                boolean V5 = jbcVar.getMessageObject().V5(pm9.b(x57.e0(i).T()), false);
                jbcVar.M3(jbcVar.getMessageObject(), null, false, false, false, false);
                jbcVar.requestLayout();
                lm9.b(false);
                if (V5) {
                    mbc mbcVar = jbcVar.Oe;
                    lm9.d(mbcVar.y, null, mbcVar.r[1], null, motionEvent.getX(), motionEvent.getY(), pm9.b(x57.e0(i).T()), jbcVar.g6, 0);
                    lm9.f();
                }
                jbcVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                ks3 ks3Var = (ks3) view;
                ks3Var.n = true;
                ks3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((q78) view).H.forceFinished(true);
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
                q78 q78Var = (q78) this.b;
                q78Var.S = 0;
                q78Var.R = 0;
                q78Var.H.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                q78Var.postInvalidateOnAnimation();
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
                g25 g25Var = ((ks3) view).a;
                g25Var.d -= f * 0.5f;
                g25Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((q78) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ks3 ks3Var = (ks3) view;
                g25 g25Var = ks3Var.a;
                if (Math.abs(g25Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ks3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ks3Var.a();
                    float f = g25Var.d;
                    float f2 = g25Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ks3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    ks3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    ks3Var.d.addUpdateListener(new vn(this, f, x, f2, y, (byte) 2));
                    ks3Var.d.addListener(new zi2(this, (byte) 16));
                    ks3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                pe7 pe7Var = ((oe7) view).e;
                if (!pe7Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (pe7Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= pe7Var.f.getRight() || pe7Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= pe7Var.f.getBottom())) {
                    pe7Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
