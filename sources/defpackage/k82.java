package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class k82 extends js8 {
    public final ChatAttachAlertPhotoLayout a;

    public k82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, byc bycVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        a82 a82Var = chatAttachAlertPhotoLayout.N;
        a82 a82Var2 = chatAttachAlertPhotoLayout.T;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        if (d42Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < d42Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            p07 w0 = chatAttachAlertPhotoLayout.w0(i);
            if (w0 != null && !chatAttachAlertPhotoLayout.n0(w0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int e0 = chatAttachAlertPhotoLayout.e0(w0, -1);
                    if (e0 == -1) {
                        e0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
                        z = true;
                    } else {
                        w0.s = null;
                        z = false;
                    }
                    w0.s = bycVar;
                    int childCount = a82Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = a82Var2.getChildAt(i3);
                        if ((childAt instanceof mn8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((d42Var.n1 instanceof zw1) && d42Var.a3) {
                                ((mn8) childAt).e(e0, z, false);
                            } else {
                                ((mn8) childAt).e(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = a82Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = a82Var.getChildAt(i4);
                        if ((childAt2 instanceof mn8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((d42Var.n1 instanceof zw1) && d42Var.a3) {
                                ((mn8) childAt2).e(e0, z, false);
                            } else {
                                ((mn8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    d42Var.m1(i2);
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
        d42 d42Var = this.a.d;
        if (d42Var != null && d42Var.r1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        p07 w0 = this.a.w0(i);
        if (w0 == null) {
            return -1;
        }
        return ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(w0.C));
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
        p07 w0 = this.a.w0(i);
        if (w0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(w0.C))) {
            return true;
        }
        return false;
    }
}
