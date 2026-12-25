package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g82 implements my2 {
    public final byte a;

    public g82(byte b) {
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
                if (view instanceof yn8) {
                    yn8 yn8Var = (yn8) view;
                    if (yn8Var.getPhotoEntry() != null && yn8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yn8Var.g(z, Float.valueOf(250.0f));
                    if (yn8Var.getPhotoEntry() != null && yn8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yn8Var.setHighQuality(z2);
                    if (yn8Var.getPhotoEntry() != null) {
                        j = yn8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    yn8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof tda) {
                    ((tda) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof tda) {
                    ((tda) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
