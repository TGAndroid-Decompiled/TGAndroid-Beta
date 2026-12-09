package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class jo9 implements z22 {
    public final f32 a;
    public final so9 b;

    public jo9(so9 so9Var, f32 f32Var) {
        this.b = so9Var;
        this.a = f32Var;
    }

    @Override
    public final void l(p1 p1Var) {
        dv7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        so9 so9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            jq9 jq9Var = so9Var.Q;
            vl0 vl0Var = jq9Var.k4;
            jq9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof hu6) {
                    jq9 jq9Var2 = so9Var.Q;
                    if (vl0Var != null) {
                        jq9Var2.W1(vl0Var, (hu6) obj);
                    } else {
                        jq9Var2.h2((hu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        so9Var.Q.k4 = null;
        f32Var.W(true);
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
