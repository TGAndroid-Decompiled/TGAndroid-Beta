package defpackage;

import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e72 extends vg9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public e72(g1d g1dVar) {
        this.a = (byte) 1;
        this.c = g1dVar;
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
                    gc5 gc5Var = chatAttachAlertPhotoLayout.a1;
                    if (gc5Var == null || (gc5Var.e == 0 && (b = gc5Var.d.e) != 1 && b != 2)) {
                        chatAttachAlertPhotoLayout.U0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((g1d) obj).g();
                    return;
                }
                return;
            default:
                vjb vjbVar = (vjb) obj;
                eg9 eg9Var = vjbVar.f;
                if (i == 1) {
                    bkb bkbVar = vjbVar.a0;
                    int i2 = bkb.T1;
                    if (bkbVar.d && vjbVar.y != null) {
                        bkbVar.A0();
                    }
                }
                if (i == 0) {
                    vjbVar.T = !eg9Var.canScrollVertically(-1);
                    eg9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                vjbVar.N = z;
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
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                x20 x20Var = chatAttachAlertPhotoLayout.Q;
                if (x20Var.getChildCount() > 0 && !chatAttachAlertPhotoLayout.D0()) {
                    b32Var.q1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.S.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = b32Var.S0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            }
                            chatAttachAlertPhotoLayout.g0(f);
                        }
                    } else {
                        ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.M1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        x20Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.m0();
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
                vjb vjbVar = (vjb) obj;
                bkb bkbVar = vjbVar.a0;
                eg9 eg9Var = vjbVar.f;
                boolean canScrollVertically = eg9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    vjbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                vjbVar.e.invalidate();
                int i3 = bkb.T1;
                bkbVar.b.invalidate();
                if (vjbVar.a == 6 && eg9Var.getChildCount() > 0 && RecyclerView.T(eg9Var.getChildAt(0)) >= mj7.s1(bkbVar.a).O1().L.size()) {
                    mj7.s1(bkbVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public e72(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
