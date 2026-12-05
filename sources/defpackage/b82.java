package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 implements q22 {
    public final e a;
    public final fkc b;
    public final e51 c;

    public b82(e51 e51Var, fkc fkcVar, e eVar) {
        this.a = eVar;
        this.b = fkcVar;
        this.c = e51Var;
    }

    @Override
    public final void o(p1 p1Var) {
        rt7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = e51Var.p1;
        fkc fkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            rj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(fkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    String str2 = ws6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ws6Var.I;
                    }
                    obj2.e = ws6Var.c;
                    obj2.f = ws6Var.g;
                    obj2.k = ws6Var.s;
                    obj2.p = ws6Var.d();
                    obj2.z = ws6Var.m;
                    obj2.q = true;
                    obj2.o = ws6Var.b;
                    CharSequence charSequence = ws6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ws6Var.n;
                    obj2.j = ws6Var.r;
                    obj2.h = ws6Var.x;
                    obj2.v = ws6Var.S;
                    obj2.y = ws6Var;
                } else if (obj instanceof at6) {
                    at6 at6Var = (at6) obj;
                    String str3 = at6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = at6Var;
                    }
                    obj2.e = at6Var.c;
                    obj2.f = at6Var.g;
                    obj2.k = at6Var.s;
                    CharSequence charSequence2 = at6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = at6Var.n;
                    obj2.j = at6Var.r;
                    obj2.h = at6Var.x;
                    TLRPC.BotInlineResult botInlineResult = at6Var.N;
                    if (botInlineResult != null && at6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = at6Var.O;
                    }
                    System.currentTimeMillis();
                }
                fkcVar.a(new qn8(obj2));
            }
        }
        e51Var.W(true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
