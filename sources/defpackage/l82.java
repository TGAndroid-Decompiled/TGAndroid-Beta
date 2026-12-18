package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l82 extends CameraView {
    public final f00 a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public l82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new f00((byte) 5);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (cm.n0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.s0 || !chatAttachAlertPhotoLayout.q0)) {
            float translationY = (d42Var.d.getTranslationY() + d42Var.S1[1]) - getTranslationY();
            qd1 qd1Var = d42Var.J4;
            if (qd1Var != null) {
                f = qd1Var.d() + cm.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.s0;
            if (z) {
                rectF = cm.P;
                rectF.set(nk4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.u0(this)), chatAttachAlertPhotoLayout.O1, Math.min(cm.U1(Math.min(min, chatAttachAlertPhotoLayout.N1), getMeasuredHeight(), chatAttachAlertPhotoLayout.t0), chatAttachAlertPhotoLayout.t0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                cm.P.set(0.0f, chatAttachAlertPhotoLayout.o0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = cm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
            }
            canvas.save();
            canvas.clipRect(rectF);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        w41.a(chatAttachAlertPhotoLayout.h0, this.a);
        chatAttachAlertPhotoLayout.T.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
            chatAttachAlertPhotoLayout.T.invalidate();
            m82 m82Var = chatAttachAlertPhotoLayout.i0;
            if (m82Var != null) {
                int i = m82Var.e;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = m82Var.f;
                if (i == chatAttachAlertPhotoLayout2.d.P4 && m82Var.l()) {
                    chatAttachAlertPhotoLayout2.o();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w41.h(this.c.h0);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.c.T.invalidate();
    }

    @Override
    public final void showTexture(boolean z, boolean z2) {
        super.showTexture(z, z2);
        this.c.T.invalidate();
    }
}
