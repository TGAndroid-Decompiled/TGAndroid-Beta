package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m62 implements vv2 {
    public final byte a;

    public m62(byte b) {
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
                if (view instanceof xf8) {
                    xf8 xf8Var = (xf8) view;
                    if (xf8Var.getPhotoEntry() != null && xf8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xf8Var.d(z, Float.valueOf(250.0f));
                    if (xf8Var.getPhotoEntry() != null && xf8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xf8Var.setHighQuality(z2);
                    if (xf8Var.getPhotoEntry() != null) {
                        j = xf8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                        z3 = false;
                    }
                    xf8Var.g(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l4a) {
                    ((l4a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l4a) {
                    ((l4a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
