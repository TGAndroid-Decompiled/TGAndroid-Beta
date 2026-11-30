package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class d52 implements yt2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public d52(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        w21 w21Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.t1;
                if (view instanceof ba8) {
                    ba8 ba8Var = (ba8) view;
                    rp6 photoEntry = ba8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    ba8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                if (view2 instanceof ba8) {
                    ba8 ba8Var2 = (ba8) view2;
                    rp6 photoEntry2 = ba8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    ba8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                s11 s11Var = ((n11) obj2).b.q;
                if (s11Var != null && !z2) {
                    s11Var.b(w21Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
