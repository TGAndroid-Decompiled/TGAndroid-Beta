package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class kw9 implements x32 {
    public final d42 a;
    public final tw9 b;

    public kw9(tw9 tw9Var, d42 d42Var) {
        this.b = tw9Var;
        this.a = d42Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        tw9 tw9Var = this.b;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            ky9 ky9Var = tw9Var.T;
            mm0 mm0Var = ky9Var.n4;
            ky9Var.n4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof p07) {
                    ky9 ky9Var2 = tw9Var.T;
                    if (mm0Var != null) {
                        ky9Var2.W1(mm0Var, (p07) obj);
                    } else {
                        ky9Var2.h2((p07) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        tw9Var.T.n4 = null;
        d42Var.V(true);
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        v18.f(this.b.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
