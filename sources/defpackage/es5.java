package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class es5 implements v22 {
    public final is5 a;

    public es5(is5 is5Var) {
        this.a = is5Var;
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        is5 is5Var = this.a;
        e eVar = is5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (b32Var = is5Var.c) != null) {
            if (i != 8 && i != 7) {
                b32Var.Y(i);
                if (i == 0) {
                    is5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = is5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof ct6) {
                    ct6 ct6Var = (ct6) obj;
                    String str2 = ct6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ct6Var.I;
                    }
                    obj2.e = ct6Var.c;
                    obj2.f = ct6Var.g;
                    obj2.k = ct6Var.s;
                    obj2.p = ct6Var.d();
                    obj2.o = ct6Var.b;
                    obj2.z = ct6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = ct6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ct6Var.n;
                    obj2.j = ct6Var.r;
                    obj2.h = ct6Var.x;
                    TLRPC.VideoSize videoSize = ct6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof gt6) {
                    gt6 gt6Var = (gt6) obj;
                    String str3 = gt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = gt6Var;
                    }
                    obj2.e = gt6Var.c;
                    obj2.f = gt6Var.g;
                    obj2.k = gt6Var.s;
                    CharSequence charSequence2 = gt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = gt6Var.n;
                    obj2.j = gt6Var.r;
                    obj2.h = gt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = gt6Var.N;
                    if (botInlineResult != null && gt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = gt6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            is5Var.e(arrayList, z5);
            if (i != 8) {
                is5Var.c.W(true);
            }
        }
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
    public final void e0() {
        ul.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
