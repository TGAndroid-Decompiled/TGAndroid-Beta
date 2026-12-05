package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class en9 implements q22 {
    public final w22 a;
    public final nn9 b;

    public en9(nn9 nn9Var, w22 w22Var) {
        this.b = nn9Var;
        this.a = w22Var;
    }

    @Override
    public final void o(p1 p1Var) {
        rt7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        nn9 nn9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            dp9 dp9Var = nn9Var.Q;
            kl0 kl0Var = dp9Var.j4;
            dp9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ws6) {
                    dp9 dp9Var2 = nn9Var.Q;
                    if (kl0Var != null) {
                        dp9Var2.V1(kl0Var, (ws6) obj);
                    } else {
                        dp9Var2.g2((ws6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        nn9Var.Q.j4 = null;
        w22Var.W(true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
