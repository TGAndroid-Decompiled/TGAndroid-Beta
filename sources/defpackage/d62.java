package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d62 implements dw2 {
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
                boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                if (view instanceof li8) {
                    li8 li8Var = (li8) view;
                    if (li8Var.getPhotoEntry() != null && li8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    li8Var.g(z, Float.valueOf(250.0f));
                    if (li8Var.getPhotoEntry() != null && li8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    li8Var.setHighQuality(z2);
                    if (li8Var.getPhotoEntry() != null) {
                        j = li8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.S1.size() <= 1) {
                        z3 = false;
                    }
                    li8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof j7a) {
                    ((j7a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof j7a) {
                    ((j7a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
