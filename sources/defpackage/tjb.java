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
public final class tjb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final gkb d;

    public tjb(gkb gkbVar, Activity activity) {
        super(activity);
        this.d = gkbVar;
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
            bn0 bn0Var = this.d.s0;
            if (bn0Var != null) {
                bn0Var.g(this, this.c);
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
        gkb gkbVar = this.d;
        og8 og8Var = gkbVar.G1;
        if (og8Var != null) {
            ee9 ee9Var = og8Var.e;
            ee9Var.a = 0.0f;
            ee9Var.b = 0.0f;
            ee9Var.c = og8Var.getMeasuredWidth();
            ee9Var.d = gkbVar.G1.getMeasuredHeight();
        }
        mg8 mg8Var = gkbVar.F1;
        if (mg8Var != null) {
            cva cvaVar = mg8Var.d;
            cvaVar.a = mg8Var.getMeasuredWidth();
            cvaVar.b = gkbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ckb ckbVar = this.d.w2;
        if (ckbVar != null) {
            ckbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
