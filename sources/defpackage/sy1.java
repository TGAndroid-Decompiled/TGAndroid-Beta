package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class sy1 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final ChatActivityEnterView c;

    public sy1(ChatActivityEnterView chatActivityEnterView, boolean z, byte b) {
        this.a = b;
        this.c = chatActivityEnterView;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b = true;
                return;
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.c;
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hz1 hz1Var;
        byte b = this.a;
        int i = 0;
        float f = 0.0f;
        ChatActivityEnterView chatActivityEnterView = this.c;
        switch (b) {
            case 0:
                if (this.b) {
                    f = 1.0f;
                }
                chatActivityEnterView.A0 = f;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null) {
                    s02Var.Y();
                    return;
                }
                return;
            case 1:
                if (chatActivityEnterView.f9) {
                    ImageView imageView = chatActivityEnterView.o2;
                    if (!this.b) {
                        i = 8;
                    }
                    imageView.setVisibility(i);
                    return;
                }
                return;
            case 2:
                if (!this.b) {
                    float f2 = ChatActivityEnterView.j9;
                    chatActivityEnterView.t(1.0f);
                }
                chatActivityEnterView.U0.setRotation(0.0f);
                chatActivityEnterView.a6 = false;
                m12 m12Var = chatActivityEnterView.c1;
                if (m12Var != null) {
                    m12Var.setScaleX(1.0f);
                    chatActivityEnterView.c1.setScaleY(1.0f);
                }
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.S = false;
                    recordCircle.invalidate();
                }
                edb edbVar = chatActivityEnterView.O5;
                if (edbVar != null) {
                    edbVar.a();
                }
                Bitmap bitmap = chatActivityEnterView.R5;
                if (bitmap != null) {
                    bitmap.recycle();
                    chatActivityEnterView.R5 = null;
                    return;
                }
                return;
            case 3:
                if (animator.equals(chatActivityEnterView.k3)) {
                    chatActivityEnterView.h2.setVisibility(8);
                    if (this.b && (hz1Var = chatActivityEnterView.B2) != null) {
                        hz1Var.setVisibility(8);
                    }
                    chatActivityEnterView.k3 = null;
                    return;
                }
                return;
            default:
                chatActivityEnterView.E2 = null;
                if (!this.b) {
                    chatActivityEnterView.B2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    public sy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 2;
        this.c = chatActivityEnterView;
    }
}
