package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t82 implements d22 {
    public final j22 a;
    public final w82 b;

    public t82(w82 w82Var, j22 j22Var) {
        this.b = w82Var;
        this.a = j22Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void p(p1 p1Var) {
        nr7.f(this.b.J).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        hn9 hn9Var = this.b.K;
        j22 j22Var = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            xk0 xk0Var = hn9Var.j4;
            hn9Var.j4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof sr6) {
                    if (xk0Var != null) {
                        hn9Var.V1(xk0Var, (sr6) obj);
                    } else {
                        hn9Var.g2((sr6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        hn9Var.j4 = null;
        j22Var.W(true);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
