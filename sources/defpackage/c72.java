package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class c72 extends kn8 {
    public final ChatAttachAlertPhotoLayout a;

    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, fsc fscVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        s62 s62Var = chatAttachAlertPhotoLayout.K;
        s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (u22Var.W2 < 0 || ChatAttachAlertPhotoLayout.S1.size() < u22Var.W2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.Q1;
            xv6 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.n0(x0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.S1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(x0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = fscVar;
                    int childCount = s62Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = s62Var2.getChildAt(i3);
                        if ((childAt instanceof li8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
                                ((li8) childAt).e(e0, z, false);
                            } else {
                                ((li8) childAt).e(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = s62Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = s62Var.getChildAt(i4);
                        if ((childAt2 instanceof li8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((u22Var.k1 instanceof zv1) && u22Var.X2) {
                                ((li8) childAt2).e(e0, z, false);
                            } else {
                                ((li8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    u22Var.m1(i2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override
    public final int G() {
        return ChatAttachAlertPhotoLayout.S1.size();
    }

    @Override
    public final boolean O() {
        u22 u22Var = this.a.d;
        if (u22Var != null && u22Var.o1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        xv6 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.T1.indexOf(Integer.valueOf(x0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        this.a.X0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.S1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        xv6 x0 = this.a.x0(i);
        if (x0 != null && ChatAttachAlertPhotoLayout.S1.containsKey(Integer.valueOf(x0.C))) {
            return true;
        }
        return false;
    }
}
