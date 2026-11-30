package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class u62 implements q12 {
    public final e a;
    public final ngc b;
    public final g41 c;

    public u62(g41 g41Var, ngc ngcVar, e eVar) {
        this.a = eVar;
        this.b = ngcVar;
        this.c = g41Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g41Var.d2;
        ngc ngcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            jj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new t62(ngcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof uq6) {
                    uq6 uq6Var = (uq6) obj;
                    String str2 = uq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = uq6Var.I;
                    }
                    obj2.e = uq6Var.c;
                    obj2.f = uq6Var.g;
                    obj2.k = uq6Var.s;
                    obj2.p = uq6Var.d();
                    obj2.z = uq6Var.m;
                    obj2.q = true;
                    obj2.o = uq6Var.b;
                    CharSequence charSequence = uq6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = uq6Var.n;
                    obj2.j = uq6Var.r;
                    obj2.h = uq6Var.x;
                    obj2.v = uq6Var.S;
                    obj2.y = uq6Var;
                } else if (obj instanceof yq6) {
                    yq6 yq6Var = (yq6) obj;
                    String str3 = yq6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = yq6Var;
                    }
                    obj2.e = yq6Var.c;
                    obj2.f = yq6Var.g;
                    obj2.k = yq6Var.s;
                    CharSequence charSequence2 = yq6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = yq6Var.n;
                    obj2.j = yq6Var.r;
                    obj2.h = yq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                    if (botInlineResult != null && yq6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = yq6Var.O;
                    }
                    System.currentTimeMillis();
                }
                ngcVar.a(new ok8(obj2));
            }
        }
        g41Var.a(true);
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
    public final void b1(vq0 vq0Var) {
        lq7.f(this.a.getCurrentAccount()).d(vq0Var);
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
