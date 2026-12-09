package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l72 extends CameraView {
    public final zz a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public l72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new zz((byte) 5);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (bm.n0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.p0 || !chatAttachAlertPhotoLayout.n0)) {
            float translationY = (f32Var.d.getTranslationY() + f32Var.P1[1]) - getTranslationY();
            wc1 wc1Var = f32Var.G4;
            if (wc1Var != null) {
                f = wc1Var.d() + bm.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.p0;
            if (z) {
                rectF = bm.P;
                rectF.set(bh4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(this)), chatAttachAlertPhotoLayout.F1, Math.min(bm.U1(Math.min(min, chatAttachAlertPhotoLayout.E1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.q0(this)));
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
        e41.a(chatAttachAlertPhotoLayout.e0, this.a);
        chatAttachAlertPhotoLayout.Q.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
            chatAttachAlertPhotoLayout.Q.invalidate();
            m72 m72Var = chatAttachAlertPhotoLayout.f0;
            if (m72Var != null) {
                int i = m72Var.e;
                f32 f32Var = m72Var.f.d;
                if (i == f32Var.M4 && m72Var.i()) {
                    f32Var.e.g();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e41.h(this.c.e0);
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
