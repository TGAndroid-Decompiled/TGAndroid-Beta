package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 implements q22 {
    public final e a;
    public final ubf b;
    public final x51 c;

    public b82(x51 x51Var, ubf ubfVar, e eVar) {
        this.a = eVar;
        this.b = ubfVar;
        this.c = x51Var;
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        ex7.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x51 x51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x51Var.s1;
        ubf ubfVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(ubfVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str2 = bw6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = bw6Var.I;
                    }
                    obj2.e = bw6Var.c;
                    obj2.f = bw6Var.g;
                    obj2.k = bw6Var.s;
                    obj2.p = bw6Var.d();
                    obj2.z = bw6Var.m;
                    obj2.q = true;
                    obj2.o = bw6Var.b;
                    CharSequence charSequence = bw6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                    obj2.v = bw6Var.S;
                    obj2.y = bw6Var;
                } else if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    String str3 = fw6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = fw6Var;
                    }
                    obj2.e = fw6Var.c;
                    obj2.f = fw6Var.g;
                    obj2.k = fw6Var.s;
                    CharSequence charSequence2 = fw6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = fw6Var.n;
                    obj2.j = fw6Var.r;
                    obj2.h = fw6Var.x;
                    ntb ntbVar = fw6Var.N;
                    if (ntbVar != null && fw6Var.H) {
                        obj2.m = ntbVar;
                        obj2.n = fw6Var.O;
                    }
                    System.currentTimeMillis();
                }
                ubfVar.a(new hr8(obj2));
            }
        }
        x51Var.W(true);
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
