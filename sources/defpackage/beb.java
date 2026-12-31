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
public final class beb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final neb d;

    public beb(neb nebVar, Activity activity) {
        super(activity);
        this.d = nebVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !pm.n0) {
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
            nn0 nn0Var = this.d.v0;
            if (nn0Var != null) {
                nn0Var.g(this, this.c);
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
            int M = pm.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - pm.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - pm.M(40.0f), i6 - pm.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        neb nebVar = this.d;
        yd8 yd8Var = nebVar.J1;
        if (yd8Var != null) {
            pa9 pa9Var = yd8Var.e;
            pa9Var.a = 0.0f;
            pa9Var.b = 0.0f;
            pa9Var.c = yd8Var.getMeasuredWidth();
            pa9Var.d = nebVar.J1.getMeasuredHeight();
        }
        wd8 wd8Var = nebVar.I1;
        if (wd8Var != null) {
            xpa xpaVar = wd8Var.d;
            xpaVar.a = wd8Var.getMeasuredWidth();
            xpaVar.b = nebVar.I1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        keb kebVar = this.d.z2;
        if (kebVar != null) {
            kebVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
