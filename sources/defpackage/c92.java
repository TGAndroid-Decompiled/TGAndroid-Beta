package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c92 extends lo9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public c92(tcd tcdVar) {
        this.a = (byte) 1;
        this.c = tcdVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        byte b;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b2) {
            case 0:
                if (i == 0) {
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                    ci5 ci5Var = chatAttachAlertPhotoLayout.d1;
                    if (ci5Var == null || (ci5Var.e == 0 && (b = ci5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((tcd) obj).g();
                    return;
                }
                return;
            default:
                ssb ssbVar = (ssb) obj;
                un9 un9Var = ssbVar.f;
                if (i == 1) {
                    ysb ysbVar = ssbVar.d0;
                    int i2 = ysb.W1;
                    if (ysbVar.d && ssbVar.y != null) {
                        ysbVar.B0();
                    }
                }
                if (i == 0) {
                    ssbVar.W = !un9Var.canScrollVertically(-1);
                    un9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                ssbVar.Q = z;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                v82 v82Var = chatAttachAlertPhotoLayout.T;
                if (v82Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    y42Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = y42Var.V0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            }
                            chatAttachAlertPhotoLayout.f0(f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.J1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        v82Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.l0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 0 || i2 != 0) {
                    this.b = true;
                    return;
                }
                return;
            default:
                ssb ssbVar = (ssb) obj;
                ysb ysbVar = ssbVar.d0;
                un9 un9Var = ssbVar.f;
                boolean canScrollVertically = un9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    ssbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                ssbVar.e.invalidate();
                int i3 = ysb.W1;
                ysbVar.b.invalidate();
                if (ssbVar.a == 6 && un9Var.getChildCount() > 0 && RecyclerView.U(un9Var.getChildAt(0)) >= cq7.w1(ysbVar.a).S1().L.size()) {
                    cq7.w1(ysbVar.a).S1().R();
                    return;
                }
                return;
        }
    }

    public c92(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
