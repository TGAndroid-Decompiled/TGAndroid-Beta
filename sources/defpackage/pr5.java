package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pr5 implements q22 {
    public final tr5 a;

    public pr5(tr5 tr5Var) {
        this.a = tr5Var;
    }

    @Override
    public final void R() {
        this.a.q();
    }

    @Override
    public final void b0() {
        ol.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        tr5 tr5Var = this.a;
        e eVar = tr5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (w22Var = tr5Var.c) != null) {
            if (i != 8 && i != 7) {
                w22Var.Y(i);
                if (i == 0) {
                    tr5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = tr5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof ls6) {
                    ls6 ls6Var = (ls6) obj;
                    String str2 = ls6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ls6Var.I;
                    }
                    obj2.e = ls6Var.c;
                    obj2.f = ls6Var.g;
                    obj2.k = ls6Var.s;
                    obj2.p = ls6Var.d();
                    obj2.o = ls6Var.b;
                    obj2.z = ls6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = ls6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ls6Var.n;
                    obj2.j = ls6Var.r;
                    obj2.h = ls6Var.x;
                    TLRPC.VideoSize videoSize = ls6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof ps6) {
                    ps6 ps6Var = (ps6) obj;
                    String str3 = ps6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = ps6Var;
                    }
                    obj2.e = ps6Var.c;
                    obj2.f = ps6Var.g;
                    obj2.k = ps6Var.s;
                    CharSequence charSequence2 = ps6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = ps6Var.n;
                    obj2.j = ps6Var.r;
                    obj2.h = ps6Var.x;
                    TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                    if (botInlineResult != null && ps6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = ps6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            tr5Var.e(arrayList, z5);
            if (i != 8) {
                tr5Var.c.W(true);
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
