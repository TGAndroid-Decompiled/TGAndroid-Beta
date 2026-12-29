package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mu5 implements q22 {
    public final qu5 a;

    public mu5(qu5 qu5Var) {
        this.a = qu5Var;
    }

    @Override
    public final void B0() {
        nm.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void o0() {
        this.a.q();
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        qu5 qu5Var = this.a;
        e eVar = qu5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (w22Var = qu5Var.c) != null) {
            if (i != 8 && i != 7) {
                w22Var.Y(i);
                if (i == 0) {
                    qu5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = w22Var.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = qu5Var.c.s1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str2 = bw6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = bw6Var.I;
                    }
                    obj2.e = bw6Var.c;
                    obj2.f = bw6Var.g;
                    obj2.k = bw6Var.s;
                    obj2.p = bw6Var.d();
                    obj2.o = bw6Var.b;
                    obj2.z = bw6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = bw6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = bw6Var.n;
                    obj2.j = bw6Var.r;
                    obj2.h = bw6Var.x;
                    TLRPC.VideoSize videoSize = bw6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    String str3 = fw6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = fw6Var;
                    }
                    obj2.e = fw6Var.c;
                    obj2.f = fw6Var.g;
                    obj2.k = fw6Var.s;
                    CharSequence charSequence2 = fw6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = fw6Var.n;
                    obj2.j = fw6Var.r;
                    obj2.h = fw6Var.x;
                    ntb ntbVar = fw6Var.N;
                    if (ntbVar != null && fw6Var.H) {
                        obj2.m = ntbVar;
                        obj2.n = fw6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            qu5Var.e(arrayList, z5);
            if (i != 8) {
                qu5Var.c.W(true);
            }
        }
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
