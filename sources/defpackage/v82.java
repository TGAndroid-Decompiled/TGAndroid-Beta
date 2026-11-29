package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class v82 implements m22 {
    public final o22 a;
    public final y82 b;

    public v82(y82 y82Var, o22 o22Var) {
        this.b = y82Var;
        this.a = o22Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        hl9 hl9Var = this.b.r;
        o22 o22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ml0 ml0Var = hl9Var.j4;
            hl9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof lq6) {
                    if (ml0Var != null) {
                        hl9Var.R1(ml0Var, (lq6) obj);
                    } else {
                        hl9Var.c2((lq6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        hl9Var.j4 = null;
        o22Var.a(true);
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
    public final void c1(vr0 vr0Var) {
        op7.f(this.b.n).d(vr0Var);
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
