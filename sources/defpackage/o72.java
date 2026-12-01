package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o72 implements d22 {
    public final e a;
    public final shc b;
    public final r41 c;

    public o72(r41 r41Var, shc shcVar, e eVar) {
        this.a = eVar;
        this.b = shcVar;
        this.c = r41Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void p(p1 p1Var) {
        nr7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r41Var.p1;
        shc shcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new n72(shcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof sr6) {
                    sr6 sr6Var = (sr6) obj;
                    String str2 = sr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = sr6Var.I;
                    }
                    obj2.e = sr6Var.c;
                    obj2.f = sr6Var.g;
                    obj2.k = sr6Var.s;
                    obj2.p = sr6Var.d();
                    obj2.z = sr6Var.m;
                    obj2.q = true;
                    obj2.o = sr6Var.b;
                    CharSequence charSequence = sr6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = sr6Var.n;
                    obj2.j = sr6Var.r;
                    obj2.h = sr6Var.x;
                    obj2.v = sr6Var.S;
                    obj2.y = sr6Var;
                } else if (obj instanceof wr6) {
                    wr6 wr6Var = (wr6) obj;
                    String str3 = wr6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = wr6Var;
                    }
                    obj2.e = wr6Var.c;
                    obj2.f = wr6Var.g;
                    obj2.k = wr6Var.s;
                    CharSequence charSequence2 = wr6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = wr6Var.n;
                    obj2.j = wr6Var.r;
                    obj2.h = wr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = wr6Var.N;
                    if (botInlineResult != null && wr6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = wr6Var.O;
                    }
                    System.currentTimeMillis();
                }
                shcVar.a(new sl8(obj2));
            }
        }
        r41Var.W(true);
    }

    @Override
    public final void L() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
