package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c72 extends CameraView {
    public final nz a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new nz((byte) 5);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (ol.m0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.p0 || !chatAttachAlertPhotoLayout.n0)) {
            float translationY = (w22Var.d.getTranslationY() + w22Var.P1[1]) - getTranslationY();
            lc1 lc1Var = w22Var.G4;
            if (lc1Var != null) {
                f = lc1Var.d() + ol.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.p0;
            if (z) {
                rectF = ol.P;
                rectF.set(jg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(this)), chatAttachAlertPhotoLayout.F1, Math.min(ol.S1(Math.min(min, chatAttachAlertPhotoLayout.E1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.q0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                ol.P.set(0.0f, chatAttachAlertPhotoLayout.l0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = ol.P;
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
        t31.a(chatAttachAlertPhotoLayout.e0, this.a);
        chatAttachAlertPhotoLayout.Q.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
            chatAttachAlertPhotoLayout.Q.invalidate();
            d72 d72Var = chatAttachAlertPhotoLayout.f0;
            if (d72Var != null) {
                int i = d72Var.e;
                w22 w22Var = d72Var.f.d;
                if (i == w22Var.M4 && d72Var.i()) {
                    w22Var.e.g();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t31.h(this.c.e0);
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
