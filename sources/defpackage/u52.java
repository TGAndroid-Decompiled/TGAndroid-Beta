package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u52 implements uu2 {
    public final byte a;

    public u52(byte b) {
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
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ma8) {
                    ma8 ma8Var = (ma8) view;
                    if (ma8Var.getPhotoEntry() != null && ma8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ma8Var.c(z, Float.valueOf(250.0f));
                    if (ma8Var.getPhotoEntry() != null && ma8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ma8Var.setHighQuality(z2);
                    if (ma8Var.getPhotoEntry() != null) {
                        j = ma8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.z1.size() <= 1) {
                        z3 = false;
                    }
                    ma8Var.f(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof hz9) {
                    ((hz9) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof hz9) {
                    ((hz9) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
