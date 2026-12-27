package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ux9 implements n42 {
    public final t42 a;
    public final ey9 b;

    public ux9(ey9 ey9Var, t42 t42Var) {
        this.b = ey9Var;
        this.a = t42Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        ey9 ey9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            uz9 uz9Var = ey9Var.T;
            jn0 jn0Var = uz9Var.m4;
            uz9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof t17) {
                    uz9 uz9Var2 = ey9Var.T;
                    if (jn0Var != null) {
                        uz9Var2.Y1(jn0Var, (t17) obj);
                    } else {
                        uz9Var2.j2((t17) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        ey9Var.T.m4 = null;
        t42Var.V(true);
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void s(o1 o1Var) {
        e38.f(this.b.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void N() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
