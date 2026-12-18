package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class a82 extends bn9 {
    public final byte j3;
    public final ChatAttachAlertPhotoLayout k3;

    public a82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        switch (this.j3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.k3;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.P0(canvas, rectF, j);
                    return;
                }
                int itemDecorationCount = getItemDecorationCount();
                for (int i = 0; i < itemDecorationCount; i++) {
                    mn9 b0 = b0(i);
                    if (b0 instanceof cu5) {
                        ((cu5) b0).e(canvas, rectF);
                    }
                }
                chatAttachAlertPhotoLayout.e1.a(canvas, rectF, j);
                return;
            default:
                super.P0(canvas, rectF, j);
                return;
        }
    }

    @Override
    public final void a(xwb xwbVar, RectF rectF) {
        switch (this.j3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (this.k3.C0()) {
                    xwbVar.b = true;
                    return;
                } else {
                    super.a(xwbVar, rectF);
                    return;
                }
            default:
                super.a(xwbVar, rectF);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.j3) {
            case 1:
                super.dispatchDraw(canvas);
                dh5 dh5Var = this.k3.e1;
                if (dh5Var != null) {
                    dh5Var.a(canvas, null, getDrawingTime());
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
        switch (this.j3) {
            case 1:
                dh5 dh5Var = this.k3.e1;
                if (dh5Var != null && !dh5Var.d && dh5Var.b.g() && (view.getLayoutParams() instanceof on9)) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.k3.d.i3.b[0] - cm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.j3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.k3;
                zg5 zg5Var = chatAttachAlertPhotoLayout.d1;
                if (zg5Var != null) {
                    zg5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.q0().r();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.j3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.k3.d.i3.b[0] - cm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.j3) {
            case 0:
                if (!this.k3.Y0) {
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
