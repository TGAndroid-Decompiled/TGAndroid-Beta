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
public final class kjb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final xjb d;

    public kjb(xjb xjbVar, Activity activity) {
        super(activity);
        this.d = xjbVar;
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
        xjb xjbVar = this.d;
        bh8 bh8Var = xjbVar.J1;
        if (bh8Var != null) {
            ie9 ie9Var = bh8Var.e;
            ie9Var.a = 0.0f;
            ie9Var.b = 0.0f;
            ie9Var.c = bh8Var.getMeasuredWidth();
            ie9Var.d = xjbVar.J1.getMeasuredHeight();
        }
        zg8 zg8Var = xjbVar.I1;
        if (zg8Var != null) {
            uua uuaVar = zg8Var.d;
            uuaVar.a = zg8Var.getMeasuredWidth();
            uuaVar.b = xjbVar.I1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tjb tjbVar = this.d.z2;
        if (tjbVar != null) {
            tjbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
