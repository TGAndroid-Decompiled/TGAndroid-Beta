package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class dp3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public dp3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                m18 m18Var = (m18) view;
                float min = Math.min(19.0f, (float) Math.floor(m18Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = m18Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(m18Var.f, min);
                m18Var.I = ofFloat;
                ofFloat.setDuration(250L);
                m18Var.I.addUpdateListener(new jz1(m18Var, x, y, (byte) 6));
                m18Var.I.start();
                return true;
            case 3:
                qoe qoeVar = (qoe) view;
                int i = qoeVar.g6;
                if (qoeVar.bf != 2 || zz6.e0(i).T() == null) {
                    return false;
                }
                boolean X5 = qoeVar.getMessageObject().X5(af9.c(zz6.e0(i).T()), false);
                qoeVar.P3(qoeVar.getMessageObject(), null, false, false, false, false);
                qoeVar.requestLayout();
                we9.b(false);
                if (X5) {
                    toe toeVar = qoeVar.cf;
                    we9.d(toeVar.y, null, toeVar.r[1], null, motionEvent.getX(), motionEvent.getY(), af9.c(zz6.e0(i).T()), qoeVar.g6, 0);
                    we9.f();
                }
                qoeVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 10));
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
                ep3 ep3Var = (ep3) view;
                ep3Var.n = true;
                ep3Var.a();
                return true;
            case 1:
                break;
            case 2:
                ((m18) view).H.forceFinished(true);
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
                m18 m18Var = (m18) this.b;
                m18Var.S = 0;
                m18Var.R = 0;
                m18Var.H.fling(0, 0, (int) (-f), (int) (-f2), Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                m18Var.postInvalidateOnAnimation();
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
                by4 by4Var = ((ep3) view).a;
                by4Var.d -= f * 0.5f;
                by4Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((m18) view).c(f, f2);
                return true;
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                ep3 ep3Var = (ep3) view;
                by4 by4Var = ep3Var.a;
                if (Math.abs(by4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, ep3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    ep3Var.a();
                    float f = by4Var.d;
                    float f2 = by4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ep3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    ep3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    ep3Var.d.addUpdateListener(new gn(this, f, x, f2, y, (byte) 2));
                    ep3Var.d.addListener(new dh2(this, (byte) 15));
                    ep3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                p87 p87Var = ((o87) view).e;
                if (!p87Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (p87Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= p87Var.f.getRight() || p87Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= p87Var.f.getBottom())) {
                    p87Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
