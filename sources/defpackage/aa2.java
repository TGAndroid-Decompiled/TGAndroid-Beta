package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class aa2 implements n42 {
    public final e a;
    public final qhe b;
    public final z61 c;

    public aa2(z61 z61Var, qhe qheVar, e eVar) {
        this.a = eVar;
        this.b = qheVar;
        this.c = z61Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        z61 z61Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = z61Var.s1;
        qhe qheVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dl.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new z92(qheVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    String str2 = t17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = t17Var.I;
                    }
                    obj2.e = t17Var.c;
                    obj2.f = t17Var.g;
                    obj2.k = t17Var.s;
                    obj2.p = t17Var.d();
                    obj2.z = t17Var.m;
                    obj2.q = true;
                    obj2.o = t17Var.b;
                    CharSequence charSequence = t17Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = t17Var.n;
                    obj2.j = t17Var.r;
                    obj2.h = t17Var.x;
                    obj2.v = t17Var.S;
                    obj2.y = t17Var;
                } else if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    String str3 = x17Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = x17Var;
                    }
                    obj2.e = x17Var.c;
                    obj2.f = x17Var.g;
                    obj2.k = x17Var.s;
                    CharSequence charSequence2 = x17Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = x17Var.n;
                    obj2.j = x17Var.r;
                    obj2.h = x17Var.x;
                    TLRPC.BotInlineResult botInlineResult = x17Var.N;
                    if (botInlineResult != null && x17Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = x17Var.O;
                    }
                    System.currentTimeMillis();
                }
                qheVar.a(new zx8(obj2));
            }
        }
        z61Var.V(true);
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void s(o1 o1Var) {
        e38.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void N() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
