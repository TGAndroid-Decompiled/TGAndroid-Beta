package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t62 implements q12 {
    public final e a;
    public final gfc b;
    public final g41 c;

    public t62(g41 g41Var, gfc gfcVar, e eVar) {
        this.a = eVar;
        this.b = gfcVar;
        this.c = g41Var;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        ep7.f(this.a.getCurrentAccount()).d(vq0Var);
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g41Var.d2;
        gfc gfcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new s62(gfcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof rp6) {
                    rp6 rp6Var = (rp6) obj;
                    String str2 = rp6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rp6Var.I;
                    }
                    obj2.e = rp6Var.c;
                    obj2.f = rp6Var.g;
                    obj2.k = rp6Var.s;
                    obj2.p = rp6Var.d();
                    obj2.z = rp6Var.m;
                    obj2.q = true;
                    obj2.o = rp6Var.b;
                    CharSequence charSequence = rp6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rp6Var.n;
                    obj2.j = rp6Var.r;
                    obj2.h = rp6Var.x;
                    obj2.v = rp6Var.S;
                    obj2.y = rp6Var;
                } else if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    String str3 = vp6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vp6Var;
                    }
                    obj2.e = vp6Var.c;
                    obj2.f = vp6Var.g;
                    obj2.k = vp6Var.s;
                    CharSequence charSequence2 = vp6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vp6Var.n;
                    obj2.j = vp6Var.r;
                    obj2.h = vp6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                    if (botInlineResult != null && vp6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vp6Var.O;
                    }
                    System.currentTimeMillis();
                }
                gfcVar.a(new fj8(obj2));
            }
        }
        g41Var.a(true);
    }

    @Override
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
