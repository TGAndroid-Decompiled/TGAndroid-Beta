package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s62 implements vv2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public s62(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        e41 e41Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof xf8) {
                    xf8 xf8Var = (xf8) view;
                    hu6 photoEntry = xf8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    xf8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                if (view2 instanceof xf8) {
                    xf8 xf8Var2 = (xf8) view2;
                    hu6 photoEntry2 = xf8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    xf8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                a31 a31Var = ((v21) obj2).b.q;
                if (a31Var != null && !z2) {
                    a31Var.b(e41Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
