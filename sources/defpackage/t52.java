package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t52 extends da9 {
    public final byte a;
    public boolean b;
    public final Object c;

    public t52(ktc ktcVar) {
        this.a = (byte) 1;
        this.c = ktcVar;
        this.b = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        int i2;
        v89 v89Var;
        int topScrollOffset;
        int topScrollOffset2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                o52 o52Var = chatAttachAlertPhotoLayout.F;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (i == 0) {
                    int M = gl.M(13.0f);
                    r7 r7Var = s12Var.X2;
                    if (r7Var != null) {
                        i2 = gl.M(r7Var.getAlpha() * 26.0f);
                    } else {
                        i2 = 0;
                    }
                    int i3 = M + i2;
                    int i4 = s12Var.t0;
                    if (((s12Var.Y3[0] - i4) - i3) + i4 < (s12Var.L2.getAlpha() * s12Var.L2.getMeasuredHeight()) + a.getCurrentActionBarHeight() && (v89Var = (v89) o52Var.L(0)) != null) {
                        View view = v89Var.a;
                        int top = view.getTop();
                        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
                        if (top > topScrollOffset) {
                            int top2 = view.getTop();
                            topScrollOffset2 = chatAttachAlertPhotoLayout.getTopScrollOffset();
                            o52Var.z0(0, top2 - topScrollOffset2, null);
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
                    ((ktc) obj).f();
                    return;
                }
                return;
            default:
                jcb jcbVar = (jcb) obj;
                l99 l99Var = jcbVar.f;
                if (i == 1) {
                    ocb ocbVar = jcbVar.a0;
                    int i5 = ocb.X1;
                    if (ocbVar.d && jcbVar.y != null) {
                        ocbVar.G0();
                    }
                }
                if (i == 0) {
                    jcbVar.T = !l99Var.canScrollVertically(-1);
                    l99Var.canScrollVertically(1);
                } else {
                    z = true;
                }
                jcbVar.N = z;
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
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                o52 o52Var = chatAttachAlertPhotoLayout.F;
                if (o52Var.getChildCount() > 0) {
                    s12Var.I1(chatAttachAlertPhotoLayout, i2);
                    float f = 0.0f;
                    if (chatAttachAlertPhotoLayout.H.b() > 30) {
                        boolean z = this.b;
                        boolean z2 = s12Var.L1;
                        if (z != z2) {
                            this.b = z2;
                            ViewPropertyAnimator animate = o52Var.getFastScroll().animate();
                            if (this.b) {
                                f = 1.0f;
                            }
                            km8.s(animate, f, 100L);
                        }
                    } else {
                        o52Var.getFastScroll().setAlpha(0.0f);
                    }
                    if (i2 != 0) {
                        chatAttachAlertPhotoLayout.V();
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
                jcb jcbVar = (jcb) obj;
                ocb ocbVar = jcbVar.a0;
                l99 l99Var = jcbVar.f;
                boolean canScrollVertically = l99Var.canScrollVertically(1);
                if (canScrollVertically != this.b) {
                    jcbVar.r.invalidate();
                    this.b = canScrollVertically;
                }
                jcbVar.e.invalidate();
                int i3 = ocb.X1;
                ocbVar.b.invalidate();
                if (jcbVar.a == 6 && l99Var.getChildCount() > 0 && RecyclerView.S(l99Var.getChildAt(0)) >= ce7.s1(ocbVar.a).O1().L.size()) {
                    ce7.s1(ocbVar.a).O1().R();
                    return;
                }
                return;
        }
    }

    public t52(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.c = frameLayout;
    }
}
