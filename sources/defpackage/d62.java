package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d62 implements lv2 {
    public final byte a;

    public d62(byte b) {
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
                if (view instanceof cd8) {
                    cd8 cd8Var = (cd8) view;
                    if (cd8Var.getPhotoEntry() != null && cd8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cd8Var.d(z, Float.valueOf(250.0f));
                    if (cd8Var.getPhotoEntry() != null && cd8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cd8Var.setHighQuality(z2);
                    if (cd8Var.getPhotoEntry() != null) {
                        j = cd8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                        z3 = false;
                    }
                    cd8Var.g(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof y1a) {
                    ((y1a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof y1a) {
                    ((y1a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
