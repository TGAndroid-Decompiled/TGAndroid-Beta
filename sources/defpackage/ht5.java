package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ht5 implements v22 {
    public final lt5 a;

    public ht5(lt5 lt5Var) {
        this.a = lt5Var;
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        lt5 lt5Var = this.a;
        e eVar = lt5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (b32Var = lt5Var.c) != null) {
            if (i != 8 && i != 7) {
                b32Var.Y(i);
                if (i == 0) {
                    lt5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = lt5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    String str2 = vt6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = vt6Var.I;
                    }
                    obj2.e = vt6Var.c;
                    obj2.f = vt6Var.g;
                    obj2.k = vt6Var.s;
                    obj2.p = vt6Var.d();
                    obj2.o = vt6Var.b;
                    obj2.z = vt6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = vt6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = vt6Var.n;
                    obj2.j = vt6Var.r;
                    obj2.h = vt6Var.x;
                    TLRPC.VideoSize videoSize = vt6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof zt6) {
                    zt6 zt6Var = (zt6) obj;
                    String str3 = zt6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = zt6Var;
                    }
                    obj2.e = zt6Var.c;
                    obj2.f = zt6Var.g;
                    obj2.k = zt6Var.s;
                    CharSequence charSequence2 = zt6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = zt6Var.n;
                    obj2.j = zt6Var.r;
                    obj2.h = zt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = zt6Var.N;
                    if (botInlineResult != null && zt6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = zt6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            lt5Var.e(arrayList, z5);
            if (i != 8) {
                lt5Var.c.W(true);
            }
        }
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void a0() {
        this.a.q();
    }

    @Override
    public final void h0() {
        am.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
