package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eu5 implements v22 {
    public final iu5 a;

    public eu5(iu5 iu5Var) {
        this.a = iu5Var;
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
        iu5 iu5Var = this.a;
        e eVar = iu5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (b32Var = iu5Var.c) != null) {
            if (i != 8 && i != 7) {
                b32Var.Y(i);
                if (i == 0) {
                    iu5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = iu5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    String str2 = tu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = tu6Var.I;
                    }
                    obj2.e = tu6Var.c;
                    obj2.f = tu6Var.g;
                    obj2.k = tu6Var.s;
                    obj2.p = tu6Var.d();
                    obj2.o = tu6Var.b;
                    obj2.z = tu6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = tu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = tu6Var.n;
                    obj2.j = tu6Var.r;
                    obj2.h = tu6Var.x;
                    TLRPC.VideoSize videoSize = tu6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof xu6) {
                    xu6 xu6Var = (xu6) obj;
                    String str3 = xu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = xu6Var;
                    }
                    obj2.e = xu6Var.c;
                    obj2.f = xu6Var.g;
                    obj2.k = xu6Var.s;
                    CharSequence charSequence2 = xu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = xu6Var.n;
                    obj2.j = xu6Var.r;
                    obj2.h = xu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = xu6Var.N;
                    if (botInlineResult != null && xu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = xu6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            iu5Var.e(arrayList, z5);
            if (i != 8) {
                iu5Var.c.W(true);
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
