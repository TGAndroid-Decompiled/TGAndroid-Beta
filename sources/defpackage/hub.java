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
public final class hub extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final uub d;

    public hub(uub uubVar, Activity activity) {
        super(activity);
        this.d = uubVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !cn.n0) {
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
            so0 so0Var = this.d.v0;
            if (so0Var != null) {
                so0Var.g(this, this.c);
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
            int M = cn.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - cn.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - cn.M(40.0f), i6 - cn.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        uub uubVar = this.d;
        oo8 oo8Var = uubVar.J1;
        if (oo8Var != null) {
            sm9 sm9Var = oo8Var.e;
            sm9Var.a = 0.0f;
            sm9Var.b = 0.0f;
            sm9Var.c = oo8Var.getMeasuredWidth();
            sm9Var.d = uubVar.J1.getMeasuredHeight();
        }
        mo8 mo8Var = uubVar.I1;
        if (mo8Var != null) {
            d5b d5bVar = mo8Var.d;
            d5bVar.a = mo8Var.getMeasuredWidth();
            d5bVar.b = uubVar.I1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qub qubVar = this.d.z2;
        if (qubVar != null) {
            qubVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
