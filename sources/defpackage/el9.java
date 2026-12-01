package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class el9 implements d22 {
    public final j22 a;
    public final nl9 b;

    public el9(nl9 nl9Var, j22 j22Var) {
        this.b = nl9Var;
        this.a = j22Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void p(p1 p1Var) {
        kr7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        nl9 nl9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            en9 en9Var = nl9Var.Q;
            xk0 xk0Var = en9Var.j4;
            en9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof rr6) {
                    en9 en9Var2 = nl9Var.Q;
                    if (xk0Var != null) {
                        en9Var2.V1(xk0Var, (rr6) obj);
                    } else {
                        en9Var2.g2((rr6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        nl9Var.Q.j4 = null;
        j22Var.W(true);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
