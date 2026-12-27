package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class gma extends poe {
    public boolean A0;
    public final lma B0;
    public final lma C0;

    public gma(lma lmaVar, Context context) {
        super(context);
        this.C0 = lmaVar;
        this.B0 = lmaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.C0.getCurrentTopOffset();
        if (y < currentTopOffset && motionEvent.getAction() == 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lma lmaVar = this.C0;
        currentTopOffset = lmaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = lmaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - lmaVar.d) > an.M(1.0f)) {
                return false;
            }
            return A(motionEvent);
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        lma lmaVar = this.C0;
        currentTopOffset = lmaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = lmaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - lmaVar.d) > an.M(1.0f)) {
                return false;
            }
            return B(motionEvent);
        }
        return false;
    }
}
