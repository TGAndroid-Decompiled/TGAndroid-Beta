package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a06 implements n42 {
    public final e06 a;

    public a06(e06 e06Var) {
        this.a = e06Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var;
        e06 e06Var = this.a;
        e eVar = e06Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (t42Var = e06Var.c) != null) {
            if (i != 8 && i != 7) {
                t42Var.X(i);
                if (i == 0) {
                    e06Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = e06Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    String str2 = t17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = t17Var.I;
                    }
                    obj2.e = t17Var.c;
                    obj2.f = t17Var.g;
                    obj2.k = t17Var.s;
                    obj2.p = t17Var.d();
                    obj2.o = t17Var.b;
                    obj2.z = t17Var.m;
                    obj2.q = true;
                    CharSequence charSequence = t17Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = t17Var.n;
                    obj2.j = t17Var.r;
                    obj2.h = t17Var.x;
                    TLRPC.VideoSize videoSize = t17Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof x17) {
                    x17 x17Var = (x17) obj;
                    String str3 = x17Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = x17Var;
                    }
                    obj2.e = x17Var.c;
                    obj2.f = x17Var.g;
                    obj2.k = x17Var.s;
                    CharSequence charSequence2 = x17Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = x17Var.n;
                    obj2.j = x17Var.r;
                    obj2.h = x17Var.x;
                    TLRPC.BotInlineResult botInlineResult = x17Var.N;
                    if (botInlineResult != null && x17Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = x17Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            e06Var.e(arrayList, z5);
            if (i != 8) {
                e06Var.c.V(true);
            }
        }
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void N() {
        this.a.q();
    }

    @Override
    public final void m0() {
        an.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
