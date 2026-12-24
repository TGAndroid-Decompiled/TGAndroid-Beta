package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i82 implements oy2 {
    public final byte a;

    public i82(byte b) {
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
                if (view instanceof yo8) {
                    yo8 yo8Var = (yo8) view;
                    if (yo8Var.getPhotoEntry() != null && yo8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yo8Var.g(z, Float.valueOf(250.0f));
                    if (yo8Var.getPhotoEntry() != null && yo8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yo8Var.setHighQuality(z2);
                    if (yo8Var.getPhotoEntry() != null) {
                        j = yo8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    yo8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof tea) {
                    ((tea) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof tea) {
                    ((tea) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
