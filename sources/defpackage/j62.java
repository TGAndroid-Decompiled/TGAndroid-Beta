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
                if (view instanceof tg8) {
                    tg8 tg8Var = (tg8) view;
                    if (tg8Var.getPhotoEntry() != null && tg8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tg8Var.f(z, Float.valueOf(250.0f));
                    if (tg8Var.getPhotoEntry() != null && tg8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tg8Var.setHighQuality(z2);
                    if (tg8Var.getPhotoEntry() != null) {
                        j = tg8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.Y1.size() <= 1) {
                        z3 = false;
                    }
                    tg8Var.i(j, z3);
                    return;
                }
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof k5a) {
                    ((k5a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof k5a) {
                    ((k5a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
