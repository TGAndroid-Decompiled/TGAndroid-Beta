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
public final class knb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final xnb d;

    public knb(xnb xnbVar, Activity activity) {
        super(activity);
        this.d = xnbVar;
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
            an0 an0Var = this.d.s0;
            if (an0Var != null) {
                an0Var.g(this, this.c);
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
        xnb xnbVar = this.d;
        bj8 bj8Var = xnbVar.G1;
        if (bj8Var != null) {
            yg9 yg9Var = bj8Var.e;
            yg9Var.a = 0.0f;
            yg9Var.b = 0.0f;
            yg9Var.c = bj8Var.getMeasuredWidth();
            yg9Var.d = xnbVar.G1.getMeasuredHeight();
        }
        zi8 zi8Var = xnbVar.F1;
        if (zi8Var != null) {
            jya jyaVar = zi8Var.d;
            jyaVar.a = zi8Var.getMeasuredWidth();
            jyaVar.b = xnbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        unb unbVar = this.d.w2;
        if (unbVar != null) {
            unbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
