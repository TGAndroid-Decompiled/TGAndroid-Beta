package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class a82 implements p22 {
    public final e a;
    public final d8f b;
    public final w51 c;

    public a82(w51 w51Var, d8f d8fVar, e eVar) {
        this.a = eVar;
        this.b = d8fVar;
        this.c = w51Var;
    }

    @Override
    public final boolean K1() {
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        yv7.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w51 w51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w51Var.s1;
        d8f d8fVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new z72(d8fVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str2 = uu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = uu6Var.I;
                    }
                    obj2.e = uu6Var.c;
                    obj2.f = uu6Var.g;
                    obj2.k = uu6Var.s;
                    obj2.p = uu6Var.d();
                    obj2.z = uu6Var.m;
                    obj2.q = true;
                    obj2.o = uu6Var.b;
                    CharSequence charSequence = uu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = uu6Var.n;
                    obj2.j = uu6Var.r;
                    obj2.h = uu6Var.x;
                    obj2.v = uu6Var.S;
                    obj2.y = uu6Var;
                } else if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    String str3 = yu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = yu6Var;
                    }
                    obj2.e = yu6Var.c;
                    obj2.f = yu6Var.g;
                    obj2.k = yu6Var.s;
                    CharSequence charSequence2 = yu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = yu6Var.n;
                    obj2.j = yu6Var.r;
                    obj2.h = yu6Var.x;
                    frb frbVar = yu6Var.N;
                    if (frbVar != null && yu6Var.H) {
                        obj2.m = frbVar;
                        obj2.n = yu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                d8fVar.a(new pp8(obj2));
            }
        }
        w51Var.V(true);
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
