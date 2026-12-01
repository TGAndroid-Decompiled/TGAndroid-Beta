package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class o72 implements d22 {
    public final e a;
    public final phc b;
    public final r41 c;

    public o72(r41 r41Var, phc phcVar, e eVar) {
        this.a = eVar;
        this.b = phcVar;
        this.c = r41Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void p(p1 p1Var) {
        kr7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r41Var.p1;
        phc phcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new n72(phcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    String str2 = rr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rr6Var.I;
                    }
                    obj2.e = rr6Var.c;
                    obj2.f = rr6Var.g;
                    obj2.k = rr6Var.s;
                    obj2.p = rr6Var.d();
                    obj2.z = rr6Var.m;
                    obj2.q = true;
                    obj2.o = rr6Var.b;
                    CharSequence charSequence = rr6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rr6Var.n;
                    obj2.j = rr6Var.r;
                    obj2.h = rr6Var.x;
                    obj2.v = rr6Var.S;
                    obj2.y = rr6Var;
                } else if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    String str3 = vr6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vr6Var;
                    }
                    obj2.e = vr6Var.c;
                    obj2.f = vr6Var.g;
                    obj2.k = vr6Var.s;
                    CharSequence charSequence2 = vr6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vr6Var.n;
                    obj2.j = vr6Var.r;
                    obj2.h = vr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                    if (botInlineResult != null && vr6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vr6Var.O;
                    }
                    System.currentTimeMillis();
                }
                phcVar.a(new pl8(obj2));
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
