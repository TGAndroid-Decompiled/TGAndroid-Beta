package defpackage;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
public final class hs3 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final View b;

    public hs3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                aac aacVar = (aac) this.b;
                int i = aacVar.g6;
                boolean z = false;
                if (aacVar.Ne == 2 && i57.e0(i).T() != null) {
                    boolean V5 = aacVar.getMessageObject().V5(pl9.b(i57.e0(i).T()), false);
                    aacVar.M3(aacVar.getMessageObject(), null, false, false, false, false);
                    aacVar.requestLayout();
                    ll9.b(false);
                    z = true;
                    if (V5) {
                        dac dacVar = aacVar.Oe;
                        ll9.d(dacVar.y, null, dacVar.r[1], null, motionEvent.getX(), motionEvent.getY(), pl9.b(i57.e0(i).T()), aacVar.g6, 0);
                        ll9.f();
                    }
                    aacVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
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
                is3 is3Var = (is3) this.b;
                is3Var.n = true;
                is3Var.a();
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
                e25 e25Var = ((is3) this.b).a;
                e25Var.d -= f * 0.5f;
                e25Var.i -= f2 * 0.05f;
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
                is3 is3Var = (is3) view;
                e25 e25Var = is3Var.a;
                if (Math.abs(e25Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, is3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    is3Var.a();
                    float f = e25Var.d;
                    float f2 = e25Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    is3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    is3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    is3Var.d.addUpdateListener(new vn(this, f, x, f2, y, (byte) 2));
                    is3Var.d.addListener(new xi2(this, (byte) 16));
                    is3Var.d.start();
                    return true;
                }
                return true;
            case 1:
                ae7 ae7Var = ((zd7) view).e;
                if (!ae7Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (ae7Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= ae7Var.f.getRight() || ae7Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= ae7Var.f.getBottom())) {
                    ae7Var.e(false);
                }
                return super.onSingleTapUp(motionEvent);
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
