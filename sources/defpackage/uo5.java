package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uo5 implements q12 {
    public final yo5 a;

    public uo5(yo5 yo5Var) {
        this.a = yo5Var;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override
    public final void R() {
        this.a.q();
    }

    @Override
    public final void V() {
        gl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        yo5 yo5Var = this.a;
        e eVar = yo5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (s12Var = yo5Var.c) != null) {
            if (i != 8 && i != 7) {
                s12Var.I(i);
                if (i == 0) {
                    yo5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = yo5Var.c.d2.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof rp6) {
                    rp6 rp6Var = (rp6) obj;
                    String str2 = rp6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rp6Var.I;
                    }
                    obj2.e = rp6Var.c;
                    obj2.f = rp6Var.g;
                    obj2.k = rp6Var.s;
                    obj2.p = rp6Var.d();
                    obj2.o = rp6Var.b;
                    obj2.z = rp6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = rp6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rp6Var.n;
                    obj2.j = rp6Var.r;
                    obj2.h = rp6Var.x;
                    TLRPC.VideoSize videoSize = rp6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof vp6) {
                    vp6 vp6Var = (vp6) obj;
                    String str3 = vp6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vp6Var;
                    }
                    obj2.e = vp6Var.c;
                    obj2.f = vp6Var.g;
                    obj2.k = vp6Var.s;
                    CharSequence charSequence2 = vp6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vp6Var.n;
                    obj2.j = vp6Var.r;
                    obj2.h = vp6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                    if (botInlineResult != null && vp6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vp6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            yo5Var.e(arrayList, z5);
            if (i != 8) {
                yo5Var.c.a(true);
            }
        }
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
