package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class bo9 implements v22 {
    public final b32 a;
    public final ko9 b;

    public bo9(ko9 ko9Var, b32 b32Var) {
        this.b = ko9Var;
        this.a = b32Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        ko9 ko9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            cq9 cq9Var = ko9Var.Q;
            wl0 wl0Var = cq9Var.k4;
            cq9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof vt6) {
                    cq9 cq9Var2 = ko9Var.Q;
                    if (wl0Var != null) {
                        cq9Var2.W1(wl0Var, (vt6) obj);
                    } else {
                        cq9Var2.h2((vt6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        ko9Var.Q.k4 = null;
        b32Var.W(true);
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void m(p1 p1Var) {
        ru7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
