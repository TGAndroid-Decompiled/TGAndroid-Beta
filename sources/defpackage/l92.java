package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l92 implements v22 {
    public final b32 a;
    public final o92 b;

    public l92(o92 o92Var, b32 b32Var) {
        this.b = o92Var;
        this.a = b32Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        op9 op9Var = this.b.K;
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ql0 ql0Var = op9Var.k4;
            op9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ct6) {
                    if (ql0Var != null) {
                        op9Var.W1(ql0Var, (ct6) obj);
                    } else {
                        op9Var.h2((ct6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        op9Var.k4 = null;
        b32Var.W(true);
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void n(p1 p1Var) {
        yt7.f(this.b.J).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
