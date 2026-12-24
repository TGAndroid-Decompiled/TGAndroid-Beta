package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ru5 implements o22 {
    public final vu5 a;

    public ru5(vu5 vu5Var) {
        this.a = vu5Var;
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var;
        vu5 vu5Var = this.a;
        e eVar = vu5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (u22Var = vu5Var.c) != null) {
            if (i != 8 && i != 7) {
                u22Var.X(i);
                if (i == 0) {
                    vu5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = u22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = vu5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    String str2 = xv6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = xv6Var.I;
                    }
                    obj2.e = xv6Var.c;
                    obj2.f = xv6Var.g;
                    obj2.k = xv6Var.s;
                    obj2.p = xv6Var.d();
                    obj2.o = xv6Var.b;
                    obj2.z = xv6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = xv6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = xv6Var.n;
                    obj2.j = xv6Var.r;
                    obj2.h = xv6Var.x;
                    TLRPC.VideoSize videoSize = xv6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str3 = bw6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = bw6Var;
                    }
                    obj2.e = bw6Var.c;
                    obj2.f = bw6Var.g;
                    obj2.k = bw6Var.s;
                    CharSequence charSequence2 = bw6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                    TLRPC.BotInlineResult botInlineResult = bw6Var.N;
                    if (botInlineResult != null && bw6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = bw6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            vu5Var.e(arrayList, z5);
            if (i != 8) {
                vu5Var.c.V(true);
            }
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void Q() {
        this.a.q();
    }

    @Override
    public final void T() {
        bm.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
