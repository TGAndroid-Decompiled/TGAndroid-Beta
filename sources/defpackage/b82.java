package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 implements gy2 {
    public final byte a;

    public b82(byte b) {
        this.a = b;
    }

    @Override
    public final void accept(Object obj) {
        boolean z;
        boolean z2;
        long j;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof uo8) {
                    uo8 uo8Var = (uo8) view;
                    if (uo8Var.getPhotoEntry() != null && uo8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uo8Var.g(z, Float.valueOf(250.0f));
                    if (uo8Var.getPhotoEntry() != null && uo8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    uo8Var.setHighQuality(z2);
                    if (uo8Var.getPhotoEntry() != null) {
                        j = uo8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    uo8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof lea) {
                    ((lea) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof lea) {
                    ((lea) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
