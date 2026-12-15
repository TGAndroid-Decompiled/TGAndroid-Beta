package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class kp9 implements v22 {
    public final b32 a;
    public final tp9 b;

    public kp9(tp9 tp9Var, b32 b32Var) {
        this.b = tp9Var;
        this.a = b32Var;
    }

    @Override
    public final void A(p1 p1Var) {
        rv7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        tp9 tp9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            jr9 jr9Var = tp9Var.Q;
            wl0 wl0Var = jr9Var.k4;
            jr9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof tu6) {
                    jr9 jr9Var2 = tp9Var.Q;
                    if (wl0Var != null) {
                        jr9Var2.W1(wl0Var, (tu6) obj);
                    } else {
                        jr9Var2.h2((tu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        tp9Var.Q.k4 = null;
        b32Var.W(true);
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
