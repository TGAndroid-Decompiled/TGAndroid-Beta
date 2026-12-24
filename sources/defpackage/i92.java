package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i92 extends CameraView {
    public final f10 a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public i92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new f10((byte) 4);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (cn.n0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.s0 || !chatAttachAlertPhotoLayout.q0)) {
            float translationY = (a52Var.d.getTranslationY() + a52Var.S1[1]) - getTranslationY();
            pe1 pe1Var = a52Var.J4;
            if (pe1Var != null) {
                f = pe1Var.d() + cn.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.s0;
            if (z) {
                rectF = cn.P;
                rectF.set(rl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.u0(this)), chatAttachAlertPhotoLayout.O1, Math.min(cn.V1(Math.min(min, chatAttachAlertPhotoLayout.N1), getMeasuredHeight(), chatAttachAlertPhotoLayout.t0), chatAttachAlertPhotoLayout.t0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                cn.P.set(0.0f, chatAttachAlertPhotoLayout.o0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = cn.P;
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
        w51.a(chatAttachAlertPhotoLayout.h0, this.a);
        chatAttachAlertPhotoLayout.T.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
            chatAttachAlertPhotoLayout.T.invalidate();
            j92 j92Var = chatAttachAlertPhotoLayout.i0;
            if (j92Var != null) {
                int i = j92Var.e;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = j92Var.f;
                if (i == chatAttachAlertPhotoLayout2.d.P4 && j92Var.l()) {
                    chatAttachAlertPhotoLayout2.o();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w51.h(this.c.h0);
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
