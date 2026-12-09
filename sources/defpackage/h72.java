package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h72 extends yf9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public h72(kzc kzcVar) {
        this.a = (byte) 1;
        this.c = kzcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b72 b72Var = chatAttachAlertPhotoLayout.Q;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = f32Var.q0();
                    int i2 = f32Var.s;
                    if (((f32Var.f3.b[0] - i2) - q0) + i2 < f32Var.N0() && (re9Var = (re9) b72Var.L(0)) != null) {
                        View view = re9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            b72Var.A0(0, top2 - topScrollOffset2, null);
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
                    ((kzc) obj).g();
                    return;
                }
                return;
            default:
                fib fibVar = (fib) obj;
                hf9 hf9Var = fibVar.f;
                if (i == 1) {
                    kib kibVar = fibVar.a0;
                    int i3 = kib.T1;
                    if (kibVar.d && fibVar.y != null) {
                        kibVar.A0();
                    }
                }
                if (i == 0) {
                    fibVar.T = !hf9Var.canScrollVertically(-1);
                    hf9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                fibVar.N = z;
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
                q72 q72Var = chatAttachAlertPhotoLayout.S;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                b72 b72Var = chatAttachAlertPhotoLayout.Q;
                if (b72Var.getChildCount() > 0) {
                    f32Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (q72Var.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = f32Var.S0;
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
                            oe9 fastScroll = b72Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(q72Var.E(b72Var));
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
                        b72Var.getFastScroll().setAlpha(0.0f);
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
                fib fibVar = (fib) obj;
                kib kibVar = fibVar.a0;
                hf9 hf9Var = fibVar.f;
                boolean canScrollVertically = hf9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    fibVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                fibVar.e.invalidate();
                int i3 = kib.T1;
                kibVar.b.invalidate();
                if (fibVar.a == 6 && hf9Var.getChildCount() > 0 && RecyclerView.S(hf9Var.getChildAt(0)) >= xi7.s1(kibVar.a).O1().L.size()) {
                    xi7.s1(kibVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public h72(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
