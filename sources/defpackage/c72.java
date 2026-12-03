package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class c72 extends bi8 {
    public final ChatAttachAlertPhotoLayout a;

    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, pkc pkcVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        t62 t62Var = chatAttachAlertPhotoLayout.K;
        t62 t62Var2 = chatAttachAlertPhotoLayout.Q;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        if (x22Var.W2 < 0 || ChatAttachAlertPhotoLayout.L1.size() < x22Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.J1;
            ms6 t0 = chatAttachAlertPhotoLayout.t0(i);
            if (t0 != null && !chatAttachAlertPhotoLayout.m0(t0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.L1.size() + 1 <= chatAttachAlertPhotoLayout.y0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(t0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
                        z = true;
                    } else {
                        t0.s = null;
                        z = false;
                    }
                    t0.s = pkcVar;
                    int childCount = t62Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = t62Var2.getChildAt(i3);
                        if ((childAt instanceof dd8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((x22Var.k1 instanceof cw1) && x22Var.X2) {
                                ((dd8) childAt).c(e0, z, false);
                            } else {
                                ((dd8) childAt).c(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = t62Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = t62Var.getChildAt(i4);
                        if ((childAt2 instanceof dd8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((x22Var.k1 instanceof cw1) && x22Var.X2) {
                                ((dd8) childAt2).c(e0, z, false);
                            } else {
                                ((dd8) childAt2).c(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    x22Var.m1(i2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override
    public final int G() {
        return ChatAttachAlertPhotoLayout.L1.size();
    }

    @Override
    public final boolean O() {
        x22 x22Var = this.a.d;
        if (x22Var != null && x22Var.o1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ms6 t0 = this.a.t0(i);
        if (t0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.M1.indexOf(Integer.valueOf(t0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.M1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.a.O0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.L1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ms6 t0 = this.a.t0(i);
        if (t0 != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(t0.C))) {
            return true;
        }
        return false;
    }
}
