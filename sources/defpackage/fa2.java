package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class fa2 implements s42 {
    public final e a;
    public final cxc b;
    public final d71 c;

    public fa2(d71 d71Var, cxc cxcVar, e eVar) {
        this.a = eVar;
        this.b = cxcVar;
        this.c = d71Var;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d71 d71Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d71Var.s1;
        cxc cxcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            el.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new ea2(cxcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    String str2 = l17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = l17Var.I;
                    }
                    obj2.e = l17Var.c;
                    obj2.f = l17Var.g;
                    obj2.k = l17Var.s;
                    obj2.p = l17Var.d();
                    obj2.z = l17Var.m;
                    obj2.q = true;
                    obj2.o = l17Var.b;
                    CharSequence charSequence = l17Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = l17Var.n;
                    obj2.j = l17Var.r;
                    obj2.h = l17Var.x;
                    obj2.v = l17Var.S;
                    obj2.y = l17Var;
                } else if (obj instanceof p17) {
                    p17 p17Var = (p17) obj;
                    String str3 = p17Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = p17Var;
                    }
                    obj2.e = p17Var.c;
                    obj2.f = p17Var.g;
                    obj2.k = p17Var.s;
                    CharSequence charSequence2 = p17Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = p17Var.n;
                    obj2.j = p17Var.r;
                    obj2.h = p17Var.x;
                    TLRPC.BotInlineResult botInlineResult = p17Var.N;
                    if (botInlineResult != null && p17Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = p17Var.O;
                    }
                    System.currentTimeMillis();
                }
                cxcVar.a(new ex8(obj2));
            }
        }
        d71Var.V(true);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        v28.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void x0(Object obj) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
