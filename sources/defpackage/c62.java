package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c62 implements pv2 {
    public final byte a;

    public c62(byte b) {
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
                if (view instanceof ei8) {
                    ei8 ei8Var = (ei8) view;
                    if (ei8Var.getPhotoEntry() != null && ei8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ei8Var.g(z, Float.valueOf(250.0f));
                    if (ei8Var.getPhotoEntry() != null && ei8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ei8Var.setHighQuality(z2);
                    if (ei8Var.getPhotoEntry() != null) {
                        j = ei8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    ei8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                k2d k2dVar = (k2d) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l6a) {
                    ((l6a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l6a) {
                    ((l6a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
