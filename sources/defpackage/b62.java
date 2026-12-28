package defpackage;

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b62 implements ov2 {
    public final byte a;

    public b62(byte b) {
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
                if (view instanceof lg8) {
                    lg8 lg8Var = (lg8) view;
                    if (lg8Var.getPhotoEntry() != null && lg8Var.getPhotoEntry().M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lg8Var.g(z, Float.valueOf(250.0f));
                    if (lg8Var.getPhotoEntry() != null && lg8Var.getPhotoEntry().c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lg8Var.setHighQuality(z2);
                    if (lg8Var.getPhotoEntry() != null) {
                        j = lg8Var.getPhotoEntry().N;
                    } else {
                        j = 0;
                    }
                    if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                        z3 = false;
                    }
                    lg8Var.j(j, z3);
                    return;
                }
                return;
            case 1:
                qzc qzcVar = (qzc) obj;
                return;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof q4a) {
                    ((q4a) view2).a(false, true);
                    return;
                }
                return;
            default:
                View view3 = (View) obj;
                if (view3 instanceof q4a) {
                    ((q4a) view3).a(false, true);
                    return;
                }
                return;
        }
    }
}
