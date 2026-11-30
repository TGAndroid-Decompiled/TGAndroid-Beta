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
public final class dfb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final qfb d;

    public dfb(qfb qfbVar, Activity activity) {
        super(activity);
        this.d = qfbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !hl.m0) {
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
            tl0 tl0Var = this.d.s0;
            if (tl0Var != null) {
                tl0Var.g(this, this.c);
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
            int M = hl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - hl.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - hl.M(40.0f), i6 - hl.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qfb qfbVar = this.d;
        ac8 ac8Var = qfbVar.G1;
        if (ac8Var != null) {
            o99 o99Var = ac8Var.e;
            o99Var.a = 0.0f;
            o99Var.b = 0.0f;
            o99Var.c = ac8Var.getMeasuredWidth();
            o99Var.d = qfbVar.G1.getMeasuredHeight();
        }
        yb8 yb8Var = qfbVar.F1;
        if (yb8Var != null) {
            jqa jqaVar = yb8Var.d;
            jqaVar.a = yb8Var.getMeasuredWidth();
            jqaVar.b = qfbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mfb mfbVar = this.d.w2;
        if (mfbVar != null) {
            mfbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
