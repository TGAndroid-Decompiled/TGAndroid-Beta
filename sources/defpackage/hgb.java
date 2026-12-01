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
public final class hgb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final ugb d;

    public hgb(ugb ugbVar, Activity activity) {
        super(activity);
        this.d = ugbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !gl.m0) {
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
            em0 em0Var = this.d.s0;
            if (em0Var != null) {
                em0Var.g(this, this.c);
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
            int M = gl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - gl.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - gl.M(40.0f), i6 - gl.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ugb ugbVar = this.d;
        dd8 dd8Var = ugbVar.G1;
        if (dd8Var != null) {
            qa9 qa9Var = dd8Var.e;
            qa9Var.a = 0.0f;
            qa9Var.b = 0.0f;
            qa9Var.c = dd8Var.getMeasuredWidth();
            qa9Var.d = ugbVar.G1.getMeasuredHeight();
        }
        bd8 bd8Var = ugbVar.F1;
        if (bd8Var != null) {
            pra praVar = bd8Var.d;
            praVar.a = bd8Var.getMeasuredWidth();
            praVar.b = ugbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qgb qgbVar = this.d.w2;
        if (qgbVar != null) {
            qgbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
