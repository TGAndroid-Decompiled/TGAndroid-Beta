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
public final class klb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final xlb d;

    public klb(xlb xlbVar, Activity activity) {
        super(activity);
        this.d = xlbVar;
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
        xlb xlbVar = this.d;
        kh8 kh8Var = xlbVar.G1;
        if (kh8Var != null) {
            bf9 bf9Var = kh8Var.e;
            bf9Var.a = 0.0f;
            bf9Var.b = 0.0f;
            bf9Var.c = kh8Var.getMeasuredWidth();
            bf9Var.d = xlbVar.G1.getMeasuredHeight();
        }
        ih8 ih8Var = xlbVar.F1;
        if (ih8Var != null) {
            iwa iwaVar = ih8Var.d;
            iwaVar.a = ih8Var.getMeasuredWidth();
            iwaVar.b = xlbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tlb tlbVar = this.d.w2;
        if (tlbVar != null) {
            tlbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
