package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c82 implements r22 {
    public final e a;
    public final qic b;
    public final e51 c;

    public c82(e51 e51Var, qic qicVar, e eVar) {
        this.a = eVar;
        this.b = qicVar;
        this.c = e51Var;
    }

    @Override
    public final void n(p1 p1Var) {
        es7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = e51Var.p1;
        qic qicVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            rj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new b82(qicVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    String str2 = ms6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ms6Var.I;
                    }
                    obj2.e = ms6Var.c;
                    obj2.f = ms6Var.g;
                    obj2.k = ms6Var.s;
                    obj2.p = ms6Var.d();
                    obj2.z = ms6Var.m;
                    obj2.q = true;
                    obj2.o = ms6Var.b;
                    CharSequence charSequence = ms6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ms6Var.n;
                    obj2.j = ms6Var.r;
                    obj2.h = ms6Var.x;
                    obj2.v = ms6Var.S;
                    obj2.y = ms6Var;
                } else if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    String str3 = qs6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = qs6Var;
                    }
                    obj2.e = qs6Var.c;
                    obj2.f = qs6Var.g;
                    obj2.k = qs6Var.s;
                    CharSequence charSequence2 = qs6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = qs6Var.n;
                    obj2.j = qs6Var.r;
                    obj2.h = qs6Var.x;
                    TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                    if (botInlineResult != null && qs6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = qs6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qicVar.a(new jm8(obj2));
            }
        }
        e51Var.W(true);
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
