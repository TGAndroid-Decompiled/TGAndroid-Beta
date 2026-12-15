package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements v22 {
    public final e a;
    public final xmc b;
    public final o51 c;

    public h82(o51 o51Var, xmc xmcVar, e eVar) {
        this.a = eVar;
        this.b = xmcVar;
        this.c = o51Var;
    }

    @Override
    public final void A(p1 p1Var) {
        rv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        xmc xmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(xmcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    String str2 = tu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = tu6Var.I;
                    }
                    obj2.e = tu6Var.c;
                    obj2.f = tu6Var.g;
                    obj2.k = tu6Var.s;
                    obj2.p = tu6Var.d();
                    obj2.z = tu6Var.m;
                    obj2.q = true;
                    obj2.o = tu6Var.b;
                    CharSequence charSequence = tu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = tu6Var.n;
                    obj2.j = tu6Var.r;
                    obj2.h = tu6Var.x;
                    obj2.v = tu6Var.S;
                    obj2.y = tu6Var;
                } else if (obj instanceof xu6) {
                    xu6 xu6Var = (xu6) obj;
                    String str3 = xu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = xu6Var;
                    }
                    obj2.e = xu6Var.c;
                    obj2.f = xu6Var.g;
                    obj2.k = xu6Var.s;
                    CharSequence charSequence2 = xu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = xu6Var.n;
                    obj2.j = xu6Var.r;
                    obj2.h = xu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = xu6Var.N;
                    if (botInlineResult != null && xu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = xu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                xmcVar.a(new xp8(obj2));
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
