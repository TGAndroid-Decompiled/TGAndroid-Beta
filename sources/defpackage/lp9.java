package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class lp9 implements v22 {
    public final b32 a;
    public final up9 b;

    public lp9(up9 up9Var, b32 b32Var) {
        this.b = up9Var;
        this.a = b32Var;
    }

    @Override
    public final void A(p1 p1Var) {
        sv7.f(this.b.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        up9 up9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            kr9 kr9Var = up9Var.Q;
            wl0 wl0Var = kr9Var.k4;
            kr9Var.k4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof uu6) {
                    kr9 kr9Var2 = up9Var.Q;
                    if (wl0Var != null) {
                        kr9Var2.W1(wl0Var, (uu6) obj);
                    } else {
                        kr9Var2.h2((uu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        up9Var.Q.k4 = null;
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
