package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k92 implements x32 {
    public final e a;
    public final yvc b;
    public final f61 c;

    public k92(f61 f61Var, yvc yvcVar, e eVar) {
        this.a = eVar;
        this.b = yvcVar;
        this.c = f61Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f61 f61Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f61Var.s1;
        yvc yvcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ek.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new j92(yvcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    String str2 = p07Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = p07Var.I;
                    }
                    obj2.e = p07Var.c;
                    obj2.f = p07Var.g;
                    obj2.k = p07Var.s;
                    obj2.p = p07Var.d();
                    obj2.z = p07Var.m;
                    obj2.q = true;
                    obj2.o = p07Var.b;
                    CharSequence charSequence = p07Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = p07Var.n;
                    obj2.j = p07Var.r;
                    obj2.h = p07Var.x;
                    obj2.v = p07Var.S;
                    obj2.y = p07Var;
                } else if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    String str3 = t07Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = t07Var;
                    }
                    obj2.e = t07Var.c;
                    obj2.f = t07Var.g;
                    obj2.k = t07Var.s;
                    CharSequence charSequence2 = t07Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = t07Var.n;
                    obj2.j = t07Var.r;
                    obj2.h = t07Var.x;
                    TLRPC.BotInlineResult botInlineResult = t07Var.N;
                    if (botInlineResult != null && t07Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = t07Var.O;
                    }
                    System.currentTimeMillis();
                }
                yvcVar.a(new rw8(obj2));
            }
        }
        f61Var.V(true);
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        v18.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
