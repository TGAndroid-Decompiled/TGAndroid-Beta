package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t62 extends CameraView {
    public final s20 a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public t62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new s20(this, (byte) 6);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (hm.m0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.e0 || !chatAttachAlertPhotoLayout.c0)) {
            float translationY = (o22Var.b.getTranslationY() + (o22Var.D2[1] + chatAttachAlertPhotoLayout.b1)) - chatAttachAlertPhotoLayout.Q.getTranslationY();
            nc1 nc1Var = o22Var.B4;
            if (nc1Var != null) {
                f = nc1Var.d() + hm.L(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.e0;
            if (z) {
                rectF = hm.P;
                float f2 = chatAttachAlertPhotoLayout.u1;
                float f3 = 1.0f - chatAttachAlertPhotoLayout.f0;
                rectF.set((0.0f * f3) + f2, (f3 * chatAttachAlertPhotoLayout.a0) + chatAttachAlertPhotoLayout.r1, chatAttachAlertPhotoLayout.t1, hm.R1(Math.min(min, chatAttachAlertPhotoLayout.s1), getMeasuredHeight(), chatAttachAlertPhotoLayout.f0));
            } else if (!z && !chatAttachAlertPhotoLayout.c0) {
                hm.P.set(0.0f, chatAttachAlertPhotoLayout.a0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = hm.P;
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
        v31.a(chatAttachAlertPhotoLayout.Q, this.a);
        chatAttachAlertPhotoLayout.F.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.e0) {
            chatAttachAlertPhotoLayout.F.invalidate();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v31.h(this.c.Q);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.c.F.invalidate();
    }

    @Override
    public final void showTexture(boolean z, boolean z2) {
        super.showTexture(z, z2);
        this.c.F.invalidate();
    }
}
