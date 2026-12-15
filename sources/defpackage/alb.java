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
public final class alb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final nlb d;

    public alb(nlb nlbVar, Activity activity) {
        super(activity);
        this.d = nlbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !bm.n0) {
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
            cn0 cn0Var = this.d.s0;
            if (cn0Var != null) {
                cn0Var.g(this, this.c);
            }
            canvas.drawRenderNode(this.c);
        }
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.F;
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
            int M = bm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - bm.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - bm.M(40.0f), i6 - bm.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nlb nlbVar = this.d;
        gh8 gh8Var = nlbVar.G1;
        if (gh8Var != null) {
            xe9 xe9Var = gh8Var.e;
            xe9Var.a = 0.0f;
            xe9Var.b = 0.0f;
            xe9Var.c = gh8Var.getMeasuredWidth();
            xe9Var.d = nlbVar.G1.getMeasuredHeight();
        }
        eh8 eh8Var = nlbVar.F1;
        if (eh8Var != null) {
            ewa ewaVar = eh8Var.d;
            ewaVar.a = eh8Var.getMeasuredWidth();
            ewaVar.b = nlbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jlb jlbVar = this.d.w2;
        if (jlbVar != null) {
            jlbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
