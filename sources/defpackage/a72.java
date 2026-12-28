package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class a72 extends hl8 {
    public final ChatAttachAlertPhotoLayout a;

    public a72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override
    public final int D(int i, daf dafVar) {
        boolean z;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        q62 q62Var = chatAttachAlertPhotoLayout.N;
        q62 q62Var2 = chatAttachAlertPhotoLayout.T;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (v22Var.Z2 < 0 || ChatAttachAlertPhotoLayout.V1.size() < v22Var.Z2 || w(i)) {
            boolean z2 = ChatAttachAlertPhotoLayout.T1;
            uu6 x0 = chatAttachAlertPhotoLayout.x0(i);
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
                    x0.s = dafVar;
                    int childCount = q62Var2.getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount) {
                            break;
                        }
                        View childAt = q62Var2.getChildAt(i3);
                        if ((childAt instanceof lg8) && ((Integer) childAt.getTag()).intValue() == i) {
                            if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
                                ((lg8) childAt).e(f0, z, false);
                            } else {
                                ((lg8) childAt).e(-1, z, false);
                            }
                        } else {
                            i3++;
                        }
                    }
                    int childCount2 = q62Var.getChildCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= childCount2) {
                            break;
                        }
                        View childAt2 = q62Var.getChildAt(i4);
                        if ((childAt2 instanceof lg8) && ((Integer) childAt2.getTag()).intValue() == i) {
                            if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
                                ((lg8) childAt2).e(f0, z, false);
                            } else {
                                ((lg8) childAt2).e(-1, z, false);
                            }
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        i2 = 2;
                    }
                    v22Var.m1(i2);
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
        v22 v22Var = this.a.d;
        if (v22Var != null && v22Var.r1) {
            return true;
        }
        return false;
    }

    @Override
    public final int S(int i) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        uu6 x0 = this.a.x0(i);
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
        uu6 x0 = this.a.x0(i);
        if (x0 != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(x0.C))) {
            return true;
        }
        return false;
    }
}
