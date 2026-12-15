package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements v22 {
    public final e a;
    public final qmc b;
    public final o51 c;

    public h82(o51 o51Var, qmc qmcVar, e eVar) {
        this.a = eVar;
        this.b = qmcVar;
        this.c = o51Var;
    }

    @Override
    public final void A(p1 p1Var) {
        ov7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        qmc qmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(qmcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    String str2 = qu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = qu6Var.I;
                    }
                    obj2.e = qu6Var.c;
                    obj2.f = qu6Var.g;
                    obj2.k = qu6Var.s;
                    obj2.p = qu6Var.d();
                    obj2.z = qu6Var.m;
                    obj2.q = true;
                    obj2.o = qu6Var.b;
                    CharSequence charSequence = qu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = qu6Var.n;
                    obj2.j = qu6Var.r;
                    obj2.h = qu6Var.x;
                    obj2.v = qu6Var.S;
                    obj2.y = qu6Var;
                } else if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str3 = uu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = uu6Var;
                    }
                    obj2.e = uu6Var.c;
                    obj2.f = uu6Var.g;
                    obj2.k = uu6Var.s;
                    CharSequence charSequence2 = uu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = uu6Var.n;
                    obj2.j = uu6Var.r;
                    obj2.h = uu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = uu6Var.N;
                    if (botInlineResult != null && uu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = uu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qmcVar.a(new up8(obj2));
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
