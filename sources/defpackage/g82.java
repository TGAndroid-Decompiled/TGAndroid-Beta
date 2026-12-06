package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g82 implements v22 {
    public final e a;
    public final mkc b;
    public final j51 c;

    public g82(j51 j51Var, mkc mkcVar, e eVar) {
        this.a = eVar;
        this.b = mkcVar;
        this.c = j51Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j51 j51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j51Var.p1;
        mkc mkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            xj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new f82(mkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof ct6) {
                    ct6 ct6Var = (ct6) obj;
                    String str2 = ct6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ct6Var.I;
                    }
                    obj2.e = ct6Var.c;
                    obj2.f = ct6Var.g;
                    obj2.k = ct6Var.s;
                    obj2.p = ct6Var.d();
                    obj2.z = ct6Var.m;
                    obj2.q = true;
                    obj2.o = ct6Var.b;
                    CharSequence charSequence = ct6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ct6Var.n;
                    obj2.j = ct6Var.r;
                    obj2.h = ct6Var.x;
                    obj2.v = ct6Var.S;
                    obj2.y = ct6Var;
                } else if (obj instanceof gt6) {
                    gt6 gt6Var = (gt6) obj;
                    String str3 = gt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = gt6Var;
                    }
                    obj2.e = gt6Var.c;
                    obj2.f = gt6Var.g;
                    obj2.k = gt6Var.s;
                    CharSequence charSequence2 = gt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = gt6Var.n;
                    obj2.j = gt6Var.r;
                    obj2.h = gt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = gt6Var.N;
                    if (botInlineResult != null && gt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = gt6Var.O;
                    }
                    System.currentTimeMillis();
                }
                mkcVar.a(new xn8(obj2));
            }
        }
        j51Var.W(true);
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void n(p1 p1Var) {
        yt7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
