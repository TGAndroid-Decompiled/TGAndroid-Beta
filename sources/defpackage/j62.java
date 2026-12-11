package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class j62 implements tv2 {
    public final byte a;

    public j62(byte b) {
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
                if (view instanceof of8) {
                    of8 of8Var = (of8) view;
                    if (of8Var.getPhotoEntry() != null && of8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    of8Var.d(z, Float.valueOf(250.0f));
                    if (of8Var.getPhotoEntry() != null && of8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    of8Var.setHighQuality(z2);
                    if (of8Var.getPhotoEntry() != null) {
                        j = of8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                        z3 = false;
                    }
                    of8Var.g(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof c4a) {
                    ((c4a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof c4a) {
                    ((c4a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
