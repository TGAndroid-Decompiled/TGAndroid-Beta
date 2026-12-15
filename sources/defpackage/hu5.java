package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hu5 implements v22 {
    public final lu5 a;

    public hu5(lu5 lu5Var) {
        this.a = lu5Var;
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void B0() {
        this.a.q();
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        lu5 lu5Var = this.a;
        e eVar = lu5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (b32Var = lu5Var.c) != null) {
            if (i != 8 && i != 7) {
                b32Var.Y(i);
                if (i == 0) {
                    lu5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = lu5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof wu6) {
                    wu6 wu6Var = (wu6) obj;
                    String str2 = wu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = wu6Var.I;
                    }
                    obj2.e = wu6Var.c;
                    obj2.f = wu6Var.g;
                    obj2.k = wu6Var.s;
                    obj2.p = wu6Var.d();
                    obj2.o = wu6Var.b;
                    obj2.z = wu6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = wu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = wu6Var.n;
                    obj2.j = wu6Var.r;
                    obj2.h = wu6Var.x;
                    TLRPC.VideoSize videoSize = wu6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof av6) {
                    av6 av6Var = (av6) obj;
                    String str3 = av6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = av6Var;
                    }
                    obj2.e = av6Var.c;
                    obj2.f = av6Var.g;
                    obj2.k = av6Var.s;
                    CharSequence charSequence2 = av6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = av6Var.n;
                    obj2.j = av6Var.r;
                    obj2.h = av6Var.x;
                    TLRPC.BotInlineResult botInlineResult = av6Var.N;
                    if (botInlineResult != null && av6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = av6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            lu5Var.e(arrayList, z5);
            if (i != 8) {
                lu5Var.c.W(true);
            }
        }
    }

    @Override
    public final void M0() {
        bm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
