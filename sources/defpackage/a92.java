package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class a92 extends st8 {
    public final ChatAttachAlertPhotoLayout a;

    public a92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, sje sjeVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        q82 q82Var = chatAttachAlertPhotoLayout.N;
        q82 q82Var2 = chatAttachAlertPhotoLayout.T;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (t42Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < t42Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            t17 x0 = chatAttachAlertPhotoLayout.x0(i);
            if (x0 != null && !chatAttachAlertPhotoLayout.o0(x0)) {
                int i2 = 1;
                if (ChatAttachAlertPhotoLayout.V1.size() + 1 <= chatAttachAlertPhotoLayout.E0()) {
                    int f0 = chatAttachAlertPhotoLayout.f0(x0, -1);
                    if (f0 == -1) {
                        f0 = ChatAttachAlertPhotoLayout.W1.indexOf(Integer.valueOf(x0.C));
                        z = true;
                    } else {
                        x0.s = null;
                        z = false;
                    }
                    x0.s = sjeVar;
                    int childCount = q82Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = q82Var2.getChildAt(i3);
                        if ((childAt instanceof uo8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                                ((uo8) childAt).e(f0, z, false);
                            } else {
                                ((uo8) childAt).e(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = q82Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = q82Var.getChildAt(i4);
                        if ((childAt2 instanceof uo8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                                ((uo8) childAt2).e(f0, z, false);
                            } else {
                                ((uo8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    t42Var.m1(i2);
                    return f0;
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
        t42 t42Var = this.a.d;
        if (t42Var != null && t42Var.r1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        t17 x0 = this.a.x0(i);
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
        t17 x0 = this.a.x0(i);
        if (x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C))) {
            return true;
        }
        return false;
    }
}
