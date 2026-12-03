package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class b82 implements q22 {
    public final e a;
    public final pic b;
    public final d51 c;

    public b82(d51 d51Var, pic picVar, e eVar) {
        this.a = eVar;
        this.b = picVar;
        this.c = d51Var;
    }

    @Override
    public final void n(p1 p1Var) {
        ds7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d51Var.p1;
        pic picVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(picVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof ks6) {
                    ks6 ks6Var = (ks6) obj;
                    String str2 = ks6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ks6Var.I;
                    }
                    obj2.e = ks6Var.c;
                    obj2.f = ks6Var.g;
                    obj2.k = ks6Var.s;
                    obj2.p = ks6Var.d();
                    obj2.z = ks6Var.m;
                    obj2.q = true;
                    obj2.o = ks6Var.b;
                    CharSequence charSequence = ks6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ks6Var.n;
                    obj2.j = ks6Var.r;
                    obj2.h = ks6Var.x;
                    obj2.v = ks6Var.S;
                    obj2.y = ks6Var;
                } else if (obj instanceof os6) {
                    os6 os6Var = (os6) obj;
                    String str3 = os6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = os6Var;
                    }
                    obj2.e = os6Var.c;
                    obj2.f = os6Var.g;
                    obj2.k = os6Var.s;
                    CharSequence charSequence2 = os6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = os6Var.n;
                    obj2.j = os6Var.r;
                    obj2.h = os6Var.x;
                    TLRPC.BotInlineResult botInlineResult = os6Var.N;
                    if (botInlineResult != null && os6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = os6Var.O;
                    }
                    System.currentTimeMillis();
                }
                picVar.a(new im8(obj2));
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
