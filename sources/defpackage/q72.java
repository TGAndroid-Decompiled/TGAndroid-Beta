package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class q72 implements m22 {
    public final e a;
    public final rfc b;
    public final f51 c;

    public q72(f51 f51Var, rfc rfcVar, e eVar) {
        this.a = eVar;
        this.b = rfcVar;
        this.c = f51Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f51 f51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f51Var.d2;
        rfc rfcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            jk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new p72(rfcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    String str2 = lq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = lq6Var.I;
                    }
                    obj2.e = lq6Var.c;
                    obj2.f = lq6Var.g;
                    obj2.k = lq6Var.s;
                    obj2.p = lq6Var.d();
                    obj2.z = lq6Var.m;
                    obj2.q = true;
                    obj2.o = lq6Var.b;
                    CharSequence charSequence = lq6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = lq6Var.n;
                    obj2.j = lq6Var.r;
                    obj2.h = lq6Var.x;
                    obj2.v = lq6Var.S;
                    obj2.y = lq6Var;
                } else if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    String str3 = pq6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = pq6Var;
                    }
                    obj2.e = pq6Var.c;
                    obj2.f = pq6Var.g;
                    obj2.k = pq6Var.s;
                    CharSequence charSequence2 = pq6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = pq6Var.n;
                    obj2.j = pq6Var.r;
                    obj2.h = pq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                    if (botInlineResult != null && pq6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = pq6Var.O;
                    }
                    System.currentTimeMillis();
                }
                rfcVar.a(new pj8(obj2));
            }
        }
        f51Var.a(true);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final void c1(vr0 vr0Var) {
        op7.f(this.a.getCurrentAccount()).d(vr0Var);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
