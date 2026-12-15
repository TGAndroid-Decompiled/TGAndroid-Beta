package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements v22 {
    public final e a;
    public final zmc b;
    public final o51 c;

    public h82(o51 o51Var, zmc zmcVar, e eVar) {
        this.a = eVar;
        this.b = zmcVar;
        this.c = o51Var;
    }

    @Override
    public final void A(p1 p1Var) {
        sv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        zmc zmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(zmcVar, (byte) 0), null);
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
                    TLRPC.BotInlineResult botInlineResult = yu6Var.N;
                    if (botInlineResult != null && yu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = yu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                zmcVar.a(new yp8(obj2));
            }
        }
        o51Var.W(true);
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
