package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class jr9 implements o22 {
    public final u22 a;
    public final sr9 b;

    public jr9(sr9 sr9Var, u22 u22Var) {
        this.b = sr9Var;
        this.a = u22Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
        sr9 sr9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ht9 ht9Var = sr9Var.Q;
            vl0 vl0Var = ht9Var.j4;
            ht9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof xv6) {
                    ht9 ht9Var2 = sr9Var.Q;
                    if (vl0Var != null) {
                        ht9Var2.X1(vl0Var, (xv6) obj);
                    } else {
                        ht9Var2.i2((xv6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        sr9Var.Q.j4 = null;
        u22Var.V(true);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void s(p1 p1Var) {
        xw7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
