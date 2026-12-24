package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class s62 extends bi9 {
    public final byte f3;
    public final ChatAttachAlertPhotoLayout g3;

    public s62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        switch (this.f3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.g3;
                if (!chatAttachAlertPhotoLayout.C0()) {
                    super.Q0(canvas, rectF, j);
                    return;
                }
                int itemDecorationCount = getItemDecorationCount();
                for (int i = 0; i < itemDecorationCount; i++) {
                    mi9 b0 = b0(i);
                    if (b0 instanceof vp5) {
                        ((vp5) b0).e(canvas, rectF);
                    }
                }
                chatAttachAlertPhotoLayout.b1.a(canvas, rectF, j);
                return;
            default:
                super.Q0(canvas, rectF, j);
                return;
        }
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        switch (this.f3) {
            case 1:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (this.g3.C0()) {
                    erbVar.b = true;
                    return;
                } else {
                    super.a(erbVar, rectF);
                    return;
                }
            default:
                super.a(erbVar, rectF);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 1:
                super.dispatchDraw(canvas);
                tc5 tc5Var = this.g3.b1;
                if (tc5Var != null) {
                    tc5Var.a(canvas, null, getDrawingTime());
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
        switch (this.f3) {
            case 1:
                tc5 tc5Var = this.g3.b1;
                if (tc5Var != null && !tc5Var.d && tc5Var.b.g() && (view.getLayoutParams() instanceof oi9)) {
                    return false;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.g3.d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.g3;
                pc5 pc5Var = chatAttachAlertPhotoLayout.a1;
                if (pc5Var != null) {
                    pc5Var.i();
                }
                chatAttachAlertPhotoLayout.W0();
                PhotoViewer.s0().s();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < this.g3.d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.f3) {
            case 0:
                if (!this.g3.V0) {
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
