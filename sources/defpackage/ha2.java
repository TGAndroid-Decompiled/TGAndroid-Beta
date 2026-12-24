package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ha2 implements u42 {
    public final e a;
    public final kyc b;
    public final f71 c;

    public ha2(f71 f71Var, kyc kycVar, e eVar) {
        this.a = eVar;
        this.b = kycVar;
        this.c = f71Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f71 f71Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f71Var.s1;
        kyc kycVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            el.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new ga2(kycVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    String str2 = a27Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = a27Var.I;
                    }
                    obj2.e = a27Var.c;
                    obj2.f = a27Var.g;
                    obj2.k = a27Var.s;
                    obj2.p = a27Var.d();
                    obj2.z = a27Var.m;
                    obj2.q = true;
                    obj2.o = a27Var.b;
                    CharSequence charSequence = a27Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = a27Var.n;
                    obj2.j = a27Var.r;
                    obj2.h = a27Var.x;
                    obj2.v = a27Var.S;
                    obj2.y = a27Var;
                } else if (obj instanceof e27) {
                    e27 e27Var = (e27) obj;
                    String str3 = e27Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = e27Var;
                    }
                    obj2.e = e27Var.c;
                    obj2.f = e27Var.g;
                    obj2.k = e27Var.s;
                    CharSequence charSequence2 = e27Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = e27Var.n;
                    obj2.j = e27Var.r;
                    obj2.h = e27Var.x;
                    TLRPC.BotInlineResult botInlineResult = e27Var.N;
                    if (botInlineResult != null && e27Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = e27Var.O;
                    }
                    System.currentTimeMillis();
                }
                kycVar.a(new ey8(obj2));
            }
        }
        f71Var.V(true);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        j38.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void y0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
