package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class pn9 implements v22 {
    public final b32 a;
    public final yn9 b;

    public pn9(yn9 yn9Var, b32 b32Var) {
        this.b = yn9Var;
        this.a = b32Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        yn9 yn9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            op9 op9Var = yn9Var.Q;
            ql0 ql0Var = op9Var.k4;
            op9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof ct6) {
                    op9 op9Var2 = yn9Var.Q;
                    if (ql0Var != null) {
                        op9Var2.W1(ql0Var, (ct6) obj);
                    } else {
                        op9Var2.h2((ct6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        yn9Var.Q.k4 = null;
        b32Var.W(true);
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void n(p1 p1Var) {
        yt7.f(this.b.getCurrentAccount()).d(p1Var);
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
