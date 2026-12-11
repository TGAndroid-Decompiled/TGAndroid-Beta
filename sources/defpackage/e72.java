package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class e72 extends pf9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public e72(dzc dzcVar) {
        this.a = (byte) 1;
        this.c = dzcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                y62 y62Var = chatAttachAlertPhotoLayout.Q;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = b32Var.q0();
                    int i2 = b32Var.s;
                    if (((b32Var.f3.b[0] - i2) - q0) + i2 < b32Var.N0() && (ie9Var = (ie9) y62Var.L(0)) != null) {
                        View view = ie9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            y62Var.A0(0, top2 - topScrollOffset2, null);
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
                    ((dzc) obj).g();
                    return;
                }
                return;
            default:
                zhb zhbVar = (zhb) obj;
                ye9 ye9Var = zhbVar.f;
                if (i == 1) {
                    eib eibVar = zhbVar.a0;
                    int i3 = eib.T1;
                    if (eibVar.d && zhbVar.y != null) {
                        eibVar.A0();
                    }
                }
                if (i == 0) {
                    zhbVar.T = !ye9Var.canScrollVertically(-1);
                    ye9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                zhbVar.N = z;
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
                n72 n72Var = chatAttachAlertPhotoLayout.S;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                y62 y62Var = chatAttachAlertPhotoLayout.Q;
                if (y62Var.getChildCount() > 0) {
                    b32Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (n72Var.b() > 30) {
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
                            fe9 fastScroll = y62Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(n72Var.E(y62Var));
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
                        y62Var.getFastScroll().setAlpha(0.0f);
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
                zhb zhbVar = (zhb) obj;
                eib eibVar = zhbVar.a0;
                ye9 ye9Var = zhbVar.f;
                boolean canScrollVertically = ye9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    zhbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                zhbVar.e.invalidate();
                int i3 = eib.T1;
                eibVar.b.invalidate();
                if (zhbVar.a == 6 && ye9Var.getChildCount() > 0 && RecyclerView.S(ye9Var.getChildAt(0)) >= li7.s1(eibVar.a).O1().L.size()) {
                    li7.s1(eibVar.a).O1().R();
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
