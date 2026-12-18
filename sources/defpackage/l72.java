package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l72 implements lx2 {
    public final byte a;

    public l72(byte b) {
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
                if (view instanceof mn8) {
                    mn8 mn8Var = (mn8) view;
                    if (mn8Var.getPhotoEntry() != null && mn8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mn8Var.g(z, Float.valueOf(250.0f));
                    if (mn8Var.getPhotoEntry() != null && mn8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mn8Var.setHighQuality(z2);
                    if (mn8Var.getPhotoEntry() != null) {
                        j = mn8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    mn8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof eda) {
                    ((eda) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof eda) {
                    ((eda) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
