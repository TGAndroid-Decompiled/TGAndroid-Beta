package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cu5 implements v22 {
    public final gu5 a;

    public cu5(gu5 gu5Var) {
        this.a = gu5Var;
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
        gu5 gu5Var = this.a;
        e eVar = gu5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (b32Var = gu5Var.c) != null) {
            if (i != 8 && i != 7) {
                b32Var.Y(i);
                if (i == 0) {
                    gu5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = gu5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    String str2 = qu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = qu6Var.I;
                    }
                    obj2.e = qu6Var.c;
                    obj2.f = qu6Var.g;
                    obj2.k = qu6Var.s;
                    obj2.p = qu6Var.d();
                    obj2.o = qu6Var.b;
                    obj2.z = qu6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = qu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = qu6Var.n;
                    obj2.j = qu6Var.r;
                    obj2.h = qu6Var.x;
                    TLRPC.VideoSize videoSize = qu6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str3 = uu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = uu6Var;
                    }
                    obj2.e = uu6Var.c;
                    obj2.f = uu6Var.g;
                    obj2.k = uu6Var.s;
                    CharSequence charSequence2 = uu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = uu6Var.n;
                    obj2.j = uu6Var.r;
                    obj2.h = uu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = uu6Var.N;
                    if (botInlineResult != null && uu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = uu6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            gu5Var.e(arrayList, z5);
            if (i != 8) {
                gu5Var.c.W(true);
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
