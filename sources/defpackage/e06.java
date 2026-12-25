package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e06 implements s42 {
    public final i06 a;

    public e06(i06 i06Var) {
        this.a = i06Var;
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var;
        i06 i06Var = this.a;
        e eVar = i06Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (y42Var = i06Var.c) != null) {
            if (i != 8 && i != 7) {
                y42Var.X(i);
                if (i == 0) {
                    i06Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = i06Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    String str2 = l17Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = l17Var.I;
                    }
                    obj2.e = l17Var.c;
                    obj2.f = l17Var.g;
                    obj2.k = l17Var.s;
                    obj2.p = l17Var.d();
                    obj2.o = l17Var.b;
                    obj2.z = l17Var.m;
                    obj2.q = true;
                    CharSequence charSequence = l17Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = l17Var.n;
                    obj2.j = l17Var.r;
                    obj2.h = l17Var.x;
                    TLRPC.VideoSize videoSize = l17Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof p17) {
                    p17 p17Var = (p17) obj;
                    String str3 = p17Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = p17Var;
                    }
                    obj2.e = p17Var.c;
                    obj2.f = p17Var.g;
                    obj2.k = p17Var.s;
                    CharSequence charSequence2 = p17Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = p17Var.n;
                    obj2.j = p17Var.r;
                    obj2.h = p17Var.x;
                    TLRPC.BotInlineResult botInlineResult = p17Var.N;
                    if (botInlineResult != null && p17Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = p17Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            i06Var.e(arrayList, z5);
            if (i != 8) {
                i06Var.c.V(true);
            }
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final void g0() {
        this.a.q();
    }

    @Override
    public final void j0() {
        cn.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void x0(Object obj) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
