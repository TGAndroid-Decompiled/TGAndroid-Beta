package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qp5 implements m22 {
    public final up5 a;

    public qp5(up5 up5Var) {
        this.a = up5Var;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var;
        up5 up5Var = this.a;
        e eVar = up5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (o22Var = up5Var.c) != null) {
            if (i != 8 && i != 7) {
                o22Var.I(i);
                if (i == 0) {
                    up5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = o22Var.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = up5Var.c.d2.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    String str2 = lq6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = lq6Var.I;
                    }
                    obj2.e = lq6Var.c;
                    obj2.f = lq6Var.g;
                    obj2.k = lq6Var.s;
                    obj2.p = lq6Var.d();
                    obj2.o = lq6Var.b;
                    obj2.z = lq6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = lq6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = lq6Var.n;
                    obj2.j = lq6Var.r;
                    obj2.h = lq6Var.x;
                    TLRPC.VideoSize videoSize = lq6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    String str3 = pq6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = pq6Var;
                    }
                    obj2.e = pq6Var.c;
                    obj2.f = pq6Var.g;
                    obj2.k = pq6Var.s;
                    CharSequence charSequence2 = pq6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = pq6Var.n;
                    obj2.j = pq6Var.r;
                    obj2.h = pq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                    if (botInlineResult != null && pq6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = pq6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            up5Var.e(arrayList, z5);
            if (i != 8) {
                up5Var.c.a(true);
            }
        }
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
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    @Override
    public final void f0() {
        this.a.q();
    }

    @Override
    public final void m0() {
        hm.t1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
