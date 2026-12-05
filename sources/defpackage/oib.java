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
public final class oib extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final bjb d;

    public oib(bjb bjbVar, Activity activity) {
        super(activity);
        this.d = bjbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !pl.n0) {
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
            rm0 rm0Var = this.d.s0;
            if (rm0Var != null) {
                rm0Var.g(this, this.c);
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
            int M = pl.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - pl.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - pl.M(40.0f), i6 - pl.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        bjb bjbVar = this.d;
        cf8 cf8Var = bjbVar.G1;
        if (cf8Var != null) {
            rc9 rc9Var = cf8Var.e;
            rc9Var.a = 0.0f;
            rc9Var.b = 0.0f;
            rc9Var.c = cf8Var.getMeasuredWidth();
            rc9Var.d = bjbVar.G1.getMeasuredHeight();
        }
        af8 af8Var = bjbVar.F1;
        if (af8Var != null) {
            sta staVar = af8Var.d;
            staVar.a = af8Var.getMeasuredWidth();
            staVar.b = bjbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xib xibVar = this.d.w2;
        if (xibVar != null) {
            xibVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
