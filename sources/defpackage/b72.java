package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b72 extends CameraView {
    public final o00 a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public b72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new o00((byte) 4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (nm.n0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.s0 || !chatAttachAlertPhotoLayout.q0)) {
            float translationY = (v22Var.d.getTranslationY() + v22Var.S1[1]) - getTranslationY();
            ad1 ad1Var = v22Var.J4;
            if (ad1Var != null) {
                f = ad1Var.d() + nm.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.s0;
            if (z) {
                rectF = nm.P;
                rectF.set(rh4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(this)), chatAttachAlertPhotoLayout.O1, Math.min(nm.V1(Math.min(min, chatAttachAlertPhotoLayout.N1), getMeasuredHeight(), chatAttachAlertPhotoLayout.t0), chatAttachAlertPhotoLayout.u0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                nm.P.set(0.0f, chatAttachAlertPhotoLayout.o0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = nm.P;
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
        n41.a(chatAttachAlertPhotoLayout.h0, this.a);
        chatAttachAlertPhotoLayout.T.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
            chatAttachAlertPhotoLayout.T.invalidate();
            c72 c72Var = chatAttachAlertPhotoLayout.i0;
            if (c72Var != null) {
                int i = c72Var.e;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = c72Var.f;
                if (i == chatAttachAlertPhotoLayout2.d.P4 && c72Var.l()) {
                    chatAttachAlertPhotoLayout2.o();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n41.h(this.c.h0);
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
