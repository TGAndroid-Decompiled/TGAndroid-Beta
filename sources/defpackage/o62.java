package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o62 implements pv2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public o62(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        z31 z31Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof se8) {
                    se8 se8Var = (se8) view;
                    ct6 photoEntry = se8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    se8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                if (view2 instanceof se8) {
                    se8 se8Var2 = (se8) view2;
                    ct6 photoEntry2 = se8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    se8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                v21 v21Var = ((q21) obj2).b.q;
                if (v21Var != null && !z2) {
                    v21Var.b(z31Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
