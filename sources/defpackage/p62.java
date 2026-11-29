package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p62 extends na9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public p62(utc utcVar) {
        this.a = (byte) 1;
        this.c = utcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        int i2;
        e99 e99Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                j62 j62Var = chatAttachAlertPhotoLayout.F;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                if (i == 0) {
                    int L = hm.L(13.0f);
                    r7 r7Var = o22Var.X2;
                    if (r7Var != null) {
                        i2 = hm.L(r7Var.getAlpha() * 26.0f);
                    } else {
                        i2 = 0;
                    }
                    int i3 = L + i2;
                    int i4 = o22Var.t0;
                    if (((o22Var.Y3[0] - i4) - i3) + i4 < (o22Var.L2.getAlpha() * o22Var.L2.getMeasuredHeight()) + a.getCurrentActionBarHeight() && (e99Var = (e99) j62Var.L(0)) != null) {
                        View view = e99Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            j62Var.y0(0, top2 - topScrollOffset2, null);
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
                    ((utc) obj).f();
                    return;
                }
                return;
            default:
                rcb rcbVar = (rcb) obj;
                u99 u99Var = rcbVar.f;
                if (i == 1) {
                    wcb wcbVar = rcbVar.a0;
                    int i5 = wcb.X1;
                    if (wcbVar.d && rcbVar.y != null) {
                        wcbVar.G0();
                    }
                }
                if (i == 0) {
                    rcbVar.T = !u99Var.canScrollVertically(-1);
                    u99Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                rcbVar.N = z;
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
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                j62 j62Var = chatAttachAlertPhotoLayout.F;
                if (j62Var.getChildCount() > 0) {
                    o22Var.I1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.H.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = o22Var.L1;
                        if (z != z2) {
                            this.b = z2;
                            ViewPropertyAnimator animate = j62Var.getFastScroll().animate();
                            if (this.b) {
                                f = 1.0f;
                            }
                            um8.s(animate, f, 100L);
                        }
                    } else {
                        j62Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.W();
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
                rcb rcbVar = (rcb) obj;
                wcb wcbVar = rcbVar.a0;
                u99 u99Var = rcbVar.f;
                boolean canScrollVertically = u99Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    rcbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                rcbVar.e.invalidate();
                int i3 = wcb.X1;
                wcbVar.b.invalidate();
                if (rcbVar.a == 6 && u99Var.getChildCount() > 0 && RecyclerView.S(u99Var.getChildAt(0)) >= ye7.t1(wcbVar.a).P1().L.size()) {
                    ye7.t1(wcbVar.a).P1().R();
                    return;
                }
                return;
        }
    }

    public p62(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
