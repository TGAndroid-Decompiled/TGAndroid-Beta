package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d72 extends ue9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public d72(syc sycVar) {
        this.a = (byte) 1;
        this.c = sycVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                x62 x62Var = chatAttachAlertPhotoLayout.Q;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (md9Var = (md9) x62Var.L(0)) != null) {
                        View view = md9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            x62Var.A0(0, top2 - topScrollOffset2, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 0 && this.b) {
                    this.b = false;
                    ((syc) obj).g();
                    return;
                }
                return;
            default:
                jhb jhbVar = (jhb) obj;
                ce9 ce9Var = jhbVar.f;
                if (i == 1) {
                    ohb ohbVar = jhbVar.a0;
                    int i3 = ohb.T1;
                    if (ohbVar.d && jhbVar.y != null) {
                        ohbVar.A0();
                    }
                }
                if (i == 0) {
                    jhbVar.T = !ce9Var.canScrollVertically(-1);
                    ce9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                jhbVar.N = z;
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        float f;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                m72 m72Var = chatAttachAlertPhotoLayout.S;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                x62 x62Var = chatAttachAlertPhotoLayout.Q;
                if (x62Var.getChildCount() > 0) {
                    b32Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (m72Var.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = b32Var.S0;
                        if (z != z2) {
                            this.b = z2;
                            if (z2) {
                                f = 1.0f;
                            } else {
                                f = 0.0f;
                            }
                            ObjectAnimator objectAnimator = chatAttachAlertPhotoLayout.A1;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                            }
                            jd9 fastScroll = x62Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(m72Var.E(x62Var));
                            }
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
                            chatAttachAlertPhotoLayout.A1 = ofFloat;
                            ofFloat.setDuration(100L);
                            chatAttachAlertPhotoLayout.A1.start();
                        }
                    } else {
                        ObjectAnimator objectAnimator2 = chatAttachAlertPhotoLayout.A1;
                        if (objectAnimator2 != null) {
                            objectAnimator2.cancel();
                        }
                        x62Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.k0();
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
                jhb jhbVar = (jhb) obj;
                ohb ohbVar = jhbVar.a0;
                ce9 ce9Var = jhbVar.f;
                boolean canScrollVertically = ce9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    jhbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                jhbVar.e.invalidate();
                int i3 = ohb.T1;
                ohbVar.b.invalidate();
                if (jhbVar.a == 6 && ce9Var.getChildCount() > 0 && RecyclerView.S(ce9Var.getChildAt(0)) >= qh7.s1(ohbVar.a).O1().L.size()) {
                    qh7.s1(ohbVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public d72(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
