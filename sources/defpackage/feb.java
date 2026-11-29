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
public final class feb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final seb d;

    public feb(seb sebVar, Activity activity) {
        super(activity);
        this.d = sebVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !hm.m0) {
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
            tm0 tm0Var = this.d.s0;
            if (tm0Var != null) {
                tm0Var.g(this, this.c);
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
            int L = hm.L(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - hm.L(120.0f), L, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - hm.L(40.0f), i6 - hm.L(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        seb sebVar = this.d;
        db8 db8Var = sebVar.G1;
        if (db8Var != null) {
            p89 p89Var = db8Var.e;
            p89Var.a = 0.0f;
            p89Var.b = 0.0f;
            p89Var.c = db8Var.getMeasuredWidth();
            p89Var.d = sebVar.G1.getMeasuredHeight();
        }
        bb8 bb8Var = sebVar.F1;
        if (bb8Var != null) {
            kpa kpaVar = bb8Var.d;
            kpaVar.a = bb8Var.getMeasuredWidth();
            kpaVar.b = sebVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oeb oebVar = this.d.w2;
        if (oebVar != null) {
            oebVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
