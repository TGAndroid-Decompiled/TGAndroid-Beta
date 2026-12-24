package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i06 implements u42 {
    public final m06 a;

    public i06(m06 m06Var) {
        this.a = m06Var;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var;
        m06 m06Var = this.a;
        e eVar = m06Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (a52Var = m06Var.c) != null) {
            if (i != 8 && i != 7) {
                a52Var.X(i);
                if (i == 0) {
                    m06Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = a52Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = m06Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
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
                    obj2.o = a27Var.b;
                    obj2.z = a27Var.m;
                    obj2.q = true;
                    CharSequence charSequence = a27Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = a27Var.n;
                    obj2.j = a27Var.r;
                    obj2.h = a27Var.x;
                    TLRPC.VideoSize videoSize = a27Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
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
            }
            m06Var.e(arrayList, z5);
            if (i != 8) {
                m06Var.c.V(true);
            }
        }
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
    public final void h0() {
        this.a.q();
    }

    @Override
    public final void k0() {
        cn.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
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
