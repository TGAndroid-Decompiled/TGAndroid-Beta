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
public final class ahb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final nhb d;

    public ahb(nhb nhbVar, Activity activity) {
        super(activity);
        this.d = nhbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !ol.m0) {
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
            qm0 qm0Var = this.d.s0;
            if (qm0Var != null) {
                qm0Var.g(this, this.c);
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
            int M = ol.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - ol.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - ol.M(40.0f), i6 - ol.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nhb nhbVar = this.d;
        td8 td8Var = nhbVar.G1;
        if (td8Var != null) {
            ib9 ib9Var = td8Var.e;
            ib9Var.a = 0.0f;
            ib9Var.b = 0.0f;
            ib9Var.c = td8Var.getMeasuredWidth();
            ib9Var.d = nhbVar.G1.getMeasuredHeight();
        }
        rd8 rd8Var = nhbVar.F1;
        if (rd8Var != null) {
            fsa fsaVar = rd8Var.d;
            fsaVar.a = rd8Var.getMeasuredWidth();
            fsaVar.b = nhbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jhb jhbVar = this.d.w2;
        if (jhbVar != null) {
            jhbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
