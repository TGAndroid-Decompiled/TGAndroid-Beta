package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class h82 implements v22 {
    public final e a;
    public final cnc b;
    public final o51 c;

    public h82(o51 o51Var, cnc cncVar, e eVar) {
        this.a = eVar;
        this.b = cncVar;
        this.c = o51Var;
    }

    @Override
    public final void A(p1 p1Var) {
        uv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        cnc cncVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(cncVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof wu6) {
                    wu6 wu6Var = (wu6) obj;
                    String str2 = wu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = wu6Var.I;
                    }
                    obj2.e = wu6Var.c;
                    obj2.f = wu6Var.g;
                    obj2.k = wu6Var.s;
                    obj2.p = wu6Var.d();
                    obj2.z = wu6Var.m;
                    obj2.q = true;
                    obj2.o = wu6Var.b;
                    CharSequence charSequence = wu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = wu6Var.n;
                    obj2.j = wu6Var.r;
                    obj2.h = wu6Var.x;
                    obj2.v = wu6Var.S;
                    obj2.y = wu6Var;
                } else if (obj instanceof av6) {
                    av6 av6Var = (av6) obj;
                    String str3 = av6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = av6Var;
                    }
                    obj2.e = av6Var.c;
                    obj2.f = av6Var.g;
                    obj2.k = av6Var.s;
                    CharSequence charSequence2 = av6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = av6Var.n;
                    obj2.j = av6Var.r;
                    obj2.h = av6Var.x;
                    TLRPC.BotInlineResult botInlineResult = av6Var.N;
                    if (botInlineResult != null && av6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = av6Var.O;
                    }
                    System.currentTimeMillis();
                }
                cncVar.a(new aq8(obj2));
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
