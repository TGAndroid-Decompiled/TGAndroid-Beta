package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements gy2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public h82(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        q51 q51Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof uo8) {
                    uo8 uo8Var = (uo8) view;
                    t17 photoEntry = uo8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    uo8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view2 instanceof uo8) {
                    uo8 uo8Var2 = (uo8) view2;
                    t17 photoEntry2 = uo8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    uo8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                m41 m41Var = ((h41) obj2).b.q;
                if (m41Var != null && !z2) {
                    m41Var.b(q51Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
