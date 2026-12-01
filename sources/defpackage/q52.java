package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class q52 implements su2 {
    public final byte a;

    public q52(byte b) {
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
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof nc8) {
                    nc8 nc8Var = (nc8) view;
                    if (nc8Var.getPhotoEntry() != null && nc8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nc8Var.d(z, Float.valueOf(250.0f));
                    if (nc8Var.getPhotoEntry() != null && nc8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nc8Var.setHighQuality(z2);
                    if (nc8Var.getPhotoEntry() != null) {
                        j = nc8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                        z3 = false;
                    }
                    nc8Var.g(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof j1a) {
                    ((j1a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof j1a) {
                    ((j1a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
