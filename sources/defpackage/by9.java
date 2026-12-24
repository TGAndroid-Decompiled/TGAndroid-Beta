package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class by9 implements u42 {
    public final a52 a;
    public final ly9 b;

    public by9(ly9 ly9Var, a52 a52Var) {
        this.b = ly9Var;
        this.a = a52Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = a52Var.s1;
        ly9 ly9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            b0a b0aVar = ly9Var.T;
            nn0 nn0Var = b0aVar.m4;
            b0aVar.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof a27) {
                    b0a b0aVar2 = ly9Var.T;
                    if (nn0Var != null) {
                        b0aVar2.X1(nn0Var, (a27) obj);
                    } else {
                        b0aVar2.i2((a27) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        ly9Var.T.m4 = null;
        a52Var.V(true);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        j38.f(this.b.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void y0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
