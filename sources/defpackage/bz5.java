package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bz5 implements x32 {
    public final fz5 a;

    public bz5(fz5 fz5Var) {
        this.a = fz5Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var;
        fz5 fz5Var = this.a;
        e eVar = fz5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (d42Var = fz5Var.c) != null) {
            if (i != 8 && i != 7) {
                d42Var.X(i);
                if (i == 0) {
                    fz5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = d42Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = fz5Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    String str2 = p07Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = p07Var.I;
                    }
                    obj2.e = p07Var.c;
                    obj2.f = p07Var.g;
                    obj2.k = p07Var.s;
                    obj2.p = p07Var.d();
                    obj2.o = p07Var.b;
                    obj2.z = p07Var.m;
                    obj2.q = true;
                    CharSequence charSequence = p07Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = p07Var.n;
                    obj2.j = p07Var.r;
                    obj2.h = p07Var.x;
                    TLRPC.VideoSize videoSize = p07Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    String str3 = t07Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = t07Var;
                    }
                    obj2.e = t07Var.c;
                    obj2.f = t07Var.g;
                    obj2.k = t07Var.s;
                    CharSequence charSequence2 = t07Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = t07Var.n;
                    obj2.j = t07Var.r;
                    obj2.h = t07Var.x;
                    TLRPC.BotInlineResult botInlineResult = t07Var.N;
                    if (botInlineResult != null && t07Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = t07Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            fz5Var.e(arrayList, z5);
            if (i != 8) {
                fz5Var.c.V(true);
            }
        }
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void n0() {
        this.a.q();
    }

    @Override
    public final void s0() {
        cm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
