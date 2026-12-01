package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l62 extends oc9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public l62(yvc yvcVar) {
        this.a = (byte) 1;
        this.c = yvcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                f62 f62Var = chatAttachAlertPhotoLayout.Q;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                if (i == 0) {
                    int q0 = j22Var.q0();
                    int i2 = j22Var.s;
                    if (((j22Var.f3.b[0] - i2) - q0) + i2 < j22Var.N0() && (db9Var = (db9) f62Var.L(0)) != null) {
                        View view = db9Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            f62Var.A0(0, top2 - topScrollOffset2, null);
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
                    ((yvc) obj).g();
                    return;
                }
                return;
            default:
                teb tebVar = (teb) obj;
                tb9 tb9Var = tebVar.f;
                if (i == 1) {
                    yeb yebVar = tebVar.a0;
                    int i3 = yeb.T1;
                    if (yebVar.d && tebVar.y != null) {
                        yebVar.A0();
                    }
                }
                if (i == 0) {
                    tebVar.T = !tb9Var.canScrollVertically(-1);
                    tb9Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                tebVar.N = z;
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
                u62 u62Var = chatAttachAlertPhotoLayout.S;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                f62 f62Var = chatAttachAlertPhotoLayout.Q;
                if (f62Var.getChildCount() > 0) {
                    j22Var.q1(chatAttachAlertPhotoLayout, i2);
                    if (u62Var.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = j22Var.S0;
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
                            ab9 fastScroll = f62Var.getFastScroll();
                            if (f > 0.0f) {
                                fastScroll.setIsVisible(u62Var.E(f62Var));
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
                        f62Var.getFastScroll().setAlpha(0.0f);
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
                teb tebVar = (teb) obj;
                yeb yebVar = tebVar.a0;
                tb9 tb9Var = tebVar.f;
                boolean canScrollVertically = tb9Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    tebVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                tebVar.e.invalidate();
                int i3 = yeb.T1;
                yebVar.b.invalidate();
                if (tebVar.a == 6 && tb9Var.getChildCount() > 0 && RecyclerView.S(tb9Var.getChildAt(0)) >= fg7.s1(yebVar.a).O1().L.size()) {
                    fg7.s1(yebVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public l62(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
