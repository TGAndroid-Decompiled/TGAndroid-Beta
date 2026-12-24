package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class oma extends j5d {
    public boolean A0;
    public final tma B0;
    public final tma C0;

    public oma(tma tmaVar, Context context) {
        super(context);
        this.C0 = tmaVar;
        this.B0 = tmaVar;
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
        tma tmaVar = this.C0;
        currentTopOffset = tmaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = tmaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - tmaVar.d) > cn.M(1.0f)) {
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
        tma tmaVar = this.C0;
        currentTopOffset = tmaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = tmaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - tmaVar.d) > cn.M(1.0f)) {
                return false;
            }
            return B(motionEvent);
        }
        return false;
    }
}
