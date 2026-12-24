package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class h92 extends wt8 {
    public final ChatAttachAlertPhotoLayout a;

    public h92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, n0d n0dVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        x82 x82Var = chatAttachAlertPhotoLayout.N;
        x82 x82Var2 = chatAttachAlertPhotoLayout.T;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (a52Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < a52Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            a27 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.n0(x0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(x0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = n0dVar;
                    int childCount = x82Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = x82Var2.getChildAt(i3);
                        if ((childAt instanceof yo8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
                                ((yo8) childAt).e(e0, z, false);
                            } else {
                                ((yo8) childAt).e(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = x82Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = x82Var.getChildAt(i4);
                        if ((childAt2 instanceof yo8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((a52Var.n1 instanceof yx1) && a52Var.a3) {
                                ((yo8) childAt2).e(e0, z, false);
                            } else {
                                ((yo8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    a52Var.m1(i2);
                    return e0;
                }
            }
        }
        return -1;
    }

    @Override
    public final int G() {
        return ChatAttachAlertPhotoLayout.V1.size();
    }

    @Override
    public final boolean O() {
        a52 a52Var = this.a.d;
        if (a52Var != null && a52Var.r1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        a27 x0 = this.a.x0(i);
        if (x0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
    }

    @Override
    public final ArrayList d() {
        return ChatAttachAlertPhotoLayout.W1;
    }

    @Override
    public final void m() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.a.X0();
    }

    @Override
    public final HashMap u() {
        return ChatAttachAlertPhotoLayout.V1;
    }

    @Override
    public final boolean w(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        a27 x0 = this.a.x0(i);
        if (x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C))) {
            return true;
        }
        return false;
    }
}
