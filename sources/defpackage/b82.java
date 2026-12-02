package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 implements q22 {
    public final e a;
    public final qic b;
    public final d51 c;

    public b82(d51 d51Var, qic qicVar, e eVar) {
        this.a = eVar;
        this.b = qicVar;
        this.c = d51Var;
    }

    @Override
    public final void n(p1 p1Var) {
        es7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d51Var.p1;
        qic qicVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(qicVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof ls6) {
                    ls6 ls6Var = (ls6) obj;
                    String str2 = ls6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ls6Var.I;
                    }
                    obj2.e = ls6Var.c;
                    obj2.f = ls6Var.g;
                    obj2.k = ls6Var.s;
                    obj2.p = ls6Var.d();
                    obj2.z = ls6Var.m;
                    obj2.q = true;
                    obj2.o = ls6Var.b;
                    CharSequence charSequence = ls6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ls6Var.n;
                    obj2.j = ls6Var.r;
                    obj2.h = ls6Var.x;
                    obj2.v = ls6Var.S;
                    obj2.y = ls6Var;
                } else if (obj instanceof ps6) {
                    ps6 ps6Var = (ps6) obj;
                    String str3 = ps6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = ps6Var;
                    }
                    obj2.e = ps6Var.c;
                    obj2.f = ps6Var.g;
                    obj2.k = ps6Var.s;
                    CharSequence charSequence2 = ps6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = ps6Var.n;
                    obj2.j = ps6Var.r;
                    obj2.h = ps6Var.x;
                    TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                    if (botInlineResult != null && ps6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = ps6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qicVar.a(new jm8(obj2));
            }
        }
        d51Var.W(true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
