package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m82 implements my2 {
    public final byte a;
    public final Object b;
    public final boolean c;

    public m82(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override
    public final void accept(Object obj) {
        u51 u51Var;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yn8) {
                    yn8 yn8Var = (yn8) view;
                    l17 photoEntry = yn8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    yn8Var.setHasSpoiler(z);
                    return;
                }
                return;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view2 instanceof yn8) {
                    yn8 yn8Var2 = (yn8) view2;
                    l17 photoEntry2 = yn8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    yn8Var2.setHighQuality(z);
                    return;
                }
                return;
            default:
                Float f = (Float) obj;
                q41 q41Var = ((l41) obj2).b.q;
                if (q41Var != null && !z2) {
                    q41Var.b(u51Var.e.getHeight() - f.floatValue());
                    return;
                }
                return;
        }
    }
}
