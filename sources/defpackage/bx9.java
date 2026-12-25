package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class bx9 implements s42 {
    public final y42 a;
    public final kx9 b;

    public bx9(kx9 kx9Var, y42 y42Var) {
        this.b = kx9Var;
        this.a = y42Var;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        kx9 kx9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            az9 az9Var = kx9Var.T;
            mn0 mn0Var = az9Var.m4;
            az9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof l17) {
                    az9 az9Var2 = kx9Var.T;
                    if (mn0Var != null) {
                        az9Var2.Y1(mn0Var, (l17) obj);
                    } else {
                        az9Var2.j2((l17) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        kx9Var.T.m4 = null;
        y42Var.V(true);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        v28.f(this.b.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void x0(Object obj) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
