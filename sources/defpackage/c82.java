package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c82 implements o22 {
    public final e a;
    public final cqc b;
    public final l51 c;

    public c82(l51 l51Var, cqc cqcVar, e eVar) {
        this.a = eVar;
        this.b = cqcVar;
        this.c = l51Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        l51 l51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l51Var.p1;
        cqc cqcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new b82(cqcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    String str2 = xv6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = xv6Var.I;
                    }
                    obj2.e = xv6Var.c;
                    obj2.f = xv6Var.g;
                    obj2.k = xv6Var.s;
                    obj2.p = xv6Var.d();
                    obj2.z = xv6Var.m;
                    obj2.q = true;
                    obj2.o = xv6Var.b;
                    CharSequence charSequence = xv6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = xv6Var.n;
                    obj2.j = xv6Var.r;
                    obj2.h = xv6Var.x;
                    obj2.v = xv6Var.S;
                    obj2.y = xv6Var;
                } else if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str3 = bw6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = bw6Var;
                    }
                    obj2.e = bw6Var.c;
                    obj2.f = bw6Var.g;
                    obj2.k = bw6Var.s;
                    CharSequence charSequence2 = bw6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                    TLRPC.BotInlineResult botInlineResult = bw6Var.N;
                    if (botInlineResult != null && bw6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = bw6Var.O;
                    }
                    System.currentTimeMillis();
                }
                cqcVar.a(new qr8(obj2));
            }
        }
        l51Var.V(true);
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void s(p1 p1Var) {
        xw7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
