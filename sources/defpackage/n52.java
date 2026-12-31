package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class n52 extends rb9 {
    public final byte i3;
    public final ChatAttachAlertPhotoLayout j3;

    public n52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                if (!chatAttachAlertPhotoLayout.B0()) {
                    super.Q0(canvas, rectF, j);
                    return;
                }
                int itemDecorationCount = getItemDecorationCount();
                for (int i = 0; i < itemDecorationCount; i++) {
                    bc9 b0 = b0(i);
                    if (b0 instanceof hm5) {
                        ((hm5) b0).e(canvas, rectF);
                    }
                }
                chatAttachAlertPhotoLayout.e1.a(canvas, rectF, j);
                return;
            default:
                super.Q0(canvas, rectF, j);
                return;
        }
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        switch (this.i3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (this.j3.B0()) {
                    thbVar.b = true;
                    return;
                } else {
                    super.a(thbVar, rectF);
                    return;
                }
            default:
                super.a(thbVar, rectF);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i3) {
            case 1:
                super.dispatchDraw(canvas);
                fb5 fb5Var = this.j3.e1;
                if (fb5Var != null) {
                    fb5Var.a(canvas, null, getDrawingTime());
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 1:
                fb5 fb5Var = this.j3.e1;
                if (fb5Var != null && !fb5Var.d && fb5Var.b.g() && (view.getLayoutParams() instanceof dc9)) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.j3.d.i3.b[0] - pm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.j3;
                bb5 bb5Var = chatAttachAlertPhotoLayout.d1;
                if (bb5Var != null) {
                    bb5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.q0().s();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.j3.d.i3.b[0] - pm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.i3) {
            case 0:
                if (!this.j3.Y0) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }
}
