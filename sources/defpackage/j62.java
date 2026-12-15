package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class j62 implements fw2 {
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
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof ug8) {
                    ug8 ug8Var = (ug8) view;
                    if (ug8Var.getPhotoEntry() != null && ug8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ug8Var.f(z, Float.valueOf(250.0f));
                    if (ug8Var.getPhotoEntry() != null && ug8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ug8Var.setHighQuality(z2);
                    if (ug8Var.getPhotoEntry() != null) {
                        j = ug8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.Y1.size() <= 1) {
                        z3 = false;
                    }
                    ug8Var.i(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l5a) {
                    ((l5a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l5a) {
                    ((l5a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
