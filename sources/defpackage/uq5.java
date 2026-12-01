package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uq5 implements d22 {
    public final yq5 a;

    public uq5(yq5 yq5Var) {
        this.a = yq5Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void L() {
        this.a.q();
    }

    @Override
    public final void b0() {
        gl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        yq5 yq5Var = this.a;
        e eVar = yq5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (j22Var = yq5Var.c) != null) {
            if (i != 8 && i != 7) {
                j22Var.Y(i);
                if (i == 0) {
                    yq5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = yq5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    String str2 = rr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = rr6Var.I;
                    }
                    obj2.e = rr6Var.c;
                    obj2.f = rr6Var.g;
                    obj2.k = rr6Var.s;
                    obj2.p = rr6Var.d();
                    obj2.o = rr6Var.b;
                    obj2.z = rr6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = rr6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = rr6Var.n;
                    obj2.j = rr6Var.r;
                    obj2.h = rr6Var.x;
                    TLRPC.VideoSize videoSize = rr6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    String str3 = vr6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = vr6Var;
                    }
                    obj2.e = vr6Var.c;
                    obj2.f = vr6Var.g;
                    obj2.k = vr6Var.s;
                    CharSequence charSequence2 = vr6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = vr6Var.n;
                    obj2.j = vr6Var.r;
                    obj2.h = vr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                    if (botInlineResult != null && vr6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = vr6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            yq5Var.e(arrayList, z5);
            if (i != 8) {
                yq5Var.c.W(true);
            }
        }
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
