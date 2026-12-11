package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements v22 {
    public final e a;
    public final xkc b;
    public final o51 c;

    public h82(o51 o51Var, xkc xkcVar, e eVar) {
        this.a = eVar;
        this.b = xkcVar;
        this.c = o51Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        xkc xkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ck.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(xkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    String str2 = vt6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = vt6Var.I;
                    }
                    obj2.e = vt6Var.c;
                    obj2.f = vt6Var.g;
                    obj2.k = vt6Var.s;
                    obj2.p = vt6Var.d();
                    obj2.z = vt6Var.m;
                    obj2.q = true;
                    obj2.o = vt6Var.b;
                    CharSequence charSequence = vt6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = vt6Var.n;
                    obj2.j = vt6Var.r;
                    obj2.h = vt6Var.x;
                    obj2.v = vt6Var.S;
                    obj2.y = vt6Var;
                } else if (obj instanceof zt6) {
                    zt6 zt6Var = (zt6) obj;
                    String str3 = zt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = zt6Var;
                    }
                    obj2.e = zt6Var.c;
                    obj2.f = zt6Var.g;
                    obj2.k = zt6Var.s;
                    CharSequence charSequence2 = zt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = zt6Var.n;
                    obj2.j = zt6Var.r;
                    obj2.h = zt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = zt6Var.N;
                    if (botInlineResult != null && zt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = zt6Var.O;
                    }
                    System.currentTimeMillis();
                }
                xkcVar.a(new uo8(obj2));
            }
        }
        o51Var.W(true);
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void m(p1 p1Var) {
        ru7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
