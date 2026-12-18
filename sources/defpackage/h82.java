package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 extends sn9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public h82(rbd rbdVar) {
        this.a = (byte) 1;
        this.c = rbdVar;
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
                    zg5 zg5Var = chatAttachAlertPhotoLayout.d1;
                    if (zg5Var == null || (zg5Var.e == 0 && (b = zg5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.T0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((rbd) obj).g();
                    return;
                }
                return;
            default:
                prb prbVar = (prb) obj;
                bn9 bn9Var = prbVar.f;
                if (i == 1) {
                    urb urbVar = prbVar.d0;
                    int i2 = urb.W1;
                    if (urbVar.d && prbVar.y != null) {
                        urbVar.A0();
                    }
                }
                if (i == 0) {
                    prbVar.W = !bn9Var.canScrollVertically(-1);
                    bn9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                prbVar.Q = z;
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
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                a82 a82Var = chatAttachAlertPhotoLayout.T;
                if (a82Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.C0()) {
                    d42Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.V.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = d42Var.V0;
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
                        a82Var.getFastScroll().setAlpha(0.0f);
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
                prb prbVar = (prb) obj;
                urb urbVar = prbVar.d0;
                bn9 bn9Var = prbVar.f;
                boolean canScrollVertically = bn9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    prbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                prbVar.e.invalidate();
                int i3 = urb.W1;
                urbVar.b.invalidate();
                if (prbVar.a == 6 && bn9Var.getChildCount() > 0 && RecyclerView.U(bn9Var.getChildAt(0)) >= ep7.s1(urbVar.a).O1().L.size()) {
                    ep7.s1(urbVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public h82(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
