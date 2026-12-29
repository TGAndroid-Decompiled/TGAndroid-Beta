package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.Arrays;
public final class flb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final rlb d;

    public flb(rlb rlbVar, Activity activity) {
        super(activity);
        this.d = rlbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !nm.n0) {
            RenderNode renderNode = this.c;
            if (renderNode == null) {
                renderNode = new RenderNode("StoryRecorder.PreviewView");
                this.c = renderNode;
            }
            renderNode.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = this.c.beginRecording();
            z = true;
        } else {
            z = false;
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        if (z && i >= 31) {
            this.c.endRecording();
            tn0 tn0Var = this.d.v0;
            if (tn0Var != null) {
                tn0Var.g(this, this.c);
            }
            canvas.drawRenderNode(this.c);
        }
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.I;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int M = nm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - nm.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - nm.M(40.0f), i6 - nm.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        rlb rlbVar = this.d;
        ui8 ui8Var = rlbVar.J1;
        if (ui8Var != null) {
            ag9 ag9Var = ui8Var.e;
            ag9Var.a = 0.0f;
            ag9Var.b = 0.0f;
            ag9Var.c = ui8Var.getMeasuredWidth();
            ag9Var.d = rlbVar.J1.getMeasuredHeight();
        }
        si8 si8Var = rlbVar.I1;
        if (si8Var != null) {
            owa owaVar = si8Var.d;
            owaVar.a = si8Var.getMeasuredWidth();
            owaVar.b = rlbVar.I1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        olb olbVar = this.d.z2;
        if (olbVar != null) {
            olbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
