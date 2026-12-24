package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d72 extends CameraView {
    public final a00 a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public d72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new a00((byte) 4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (bm.n0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.p0 || !chatAttachAlertPhotoLayout.n0)) {
            float translationY = (u22Var.d.getTranslationY() + u22Var.P1[1]) - getTranslationY();
            wc1 wc1Var = u22Var.G4;
            if (wc1Var != null) {
                f = wc1Var.d() + bm.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.p0;
            if (z) {
                rectF = bm.P;
                rectF.set(ho4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.M1), Math.max(chatAttachAlertPhotoLayout.J1, chatAttachAlertPhotoLayout.v0(this)), chatAttachAlertPhotoLayout.L1, Math.min(bm.V1(Math.min(min, chatAttachAlertPhotoLayout.K1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.u0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                bm.P.set(0.0f, chatAttachAlertPhotoLayout.l0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = bm.P;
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
        b41.a(chatAttachAlertPhotoLayout.e0, this.a);
        chatAttachAlertPhotoLayout.Q.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
            chatAttachAlertPhotoLayout.Q.invalidate();
            e72 e72Var = chatAttachAlertPhotoLayout.f0;
            if (e72Var != null) {
                int i = e72Var.e;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = e72Var.f;
                if (i == chatAttachAlertPhotoLayout2.d.M4 && e72Var.l()) {
                    chatAttachAlertPhotoLayout2.o();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b41.h(this.c.e0);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.c.Q.invalidate();
    }

    @Override
    public final void showTexture(boolean z, boolean z2) {
        super.showTexture(z, z2);
        this.c.Q.invalidate();
    }
}
