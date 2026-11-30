package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ek9 implements q12 {
    public final s12 a;
    public final nk9 b;

    public ek9(nk9 nk9Var, s12 s12Var) {
        this.b = nk9Var;
        this.a = s12Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
        nk9 nk9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            em9 em9Var = nk9Var.Q;
            mk0 mk0Var = em9Var.j4;
            em9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof uq6) {
                    em9 em9Var2 = nk9Var.Q;
                    if (mk0Var != null) {
                        em9Var2.S1(mk0Var, (uq6) obj);
                    } else {
                        em9Var2.d2((uq6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        nk9Var.Q.j4 = null;
        s12Var.a(true);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        lq7.f(this.b.getCurrentAccount()).d(vq0Var);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
