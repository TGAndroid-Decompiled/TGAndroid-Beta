package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p62 extends CameraView {
    public final az a;
    public boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, Context context, boolean z, boolean z2) {
        super(context, z, z2);
        this.c = chatAttachAlertPhotoLayout;
        this.a = new az((byte) 5);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        RectF rectF;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (gl.m0) {
            return;
        }
        if (!this.b && (chatAttachAlertPhotoLayout.p0 || !chatAttachAlertPhotoLayout.n0)) {
            float translationY = (j22Var.d.getTranslationY() + j22Var.P1[1]) - getTranslationY();
            zb1 zb1Var = j22Var.G4;
            if (zb1Var != null) {
                f = zb1Var.d() + gl.M(8.0f);
            } else {
                f = 0.0f;
            }
            int min = (int) Math.min(translationY - f, getMeasuredHeight());
            boolean z = chatAttachAlertPhotoLayout.p0;
            if (z) {
                rectF = gl.P;
                rectF.set(of4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(this)), chatAttachAlertPhotoLayout.F1, Math.min(gl.S1(Math.min(min, chatAttachAlertPhotoLayout.E1), getMeasuredHeight(), chatAttachAlertPhotoLayout.q0), chatAttachAlertPhotoLayout.q0(this)));
            } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                gl.P.set(0.0f, chatAttachAlertPhotoLayout.l0, getMeasuredWidth(), Math.min(min, getMeasuredHeight()));
                return;
            } else {
                rectF = gl.P;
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
        h31.a(chatAttachAlertPhotoLayout.e0, this.a);
        chatAttachAlertPhotoLayout.Q.invalidate();
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
            chatAttachAlertPhotoLayout.Q.invalidate();
            q62 q62Var = chatAttachAlertPhotoLayout.f0;
            if (q62Var != null) {
                int i = q62Var.e;
                j22 j22Var = q62Var.f.d;
                if (i == j22Var.M4 && q62Var.i()) {
                    j22Var.e.g();
                }
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h31.h(this.c.e0);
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
