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
public final class bhb extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final ohb d;

    public bhb(ohb ohbVar, Activity activity) {
        super(activity);
        this.d = ohbVar;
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
        ohb ohbVar = this.d;
        ud8 ud8Var = ohbVar.G1;
        if (ud8Var != null) {
            jb9 jb9Var = ud8Var.e;
            jb9Var.a = 0.0f;
            jb9Var.b = 0.0f;
            jb9Var.c = ud8Var.getMeasuredWidth();
            jb9Var.d = ohbVar.G1.getMeasuredHeight();
        }
        sd8 sd8Var = ohbVar.F1;
        if (sd8Var != null) {
            gsa gsaVar = sd8Var.d;
            gsaVar.a = sd8Var.getMeasuredWidth();
            gsaVar.b = ohbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        khb khbVar = this.d.w2;
        if (khbVar != null) {
            khbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
