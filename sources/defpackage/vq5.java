package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vq5 implements d22 {
    public final zq5 a;

    public vq5(zq5 zq5Var) {
        this.a = zq5Var;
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
        zq5 zq5Var = this.a;
        e eVar = zq5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (j22Var = zq5Var.c) != null) {
            if (i != 8 && i != 7) {
                j22Var.Y(i);
                if (i == 0) {
                    zq5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = zq5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof sr6) {
                    sr6 sr6Var = (sr6) obj;
                    String str2 = sr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = sr6Var.I;
                    }
                    obj2.e = sr6Var.c;
                    obj2.f = sr6Var.g;
                    obj2.k = sr6Var.s;
                    obj2.p = sr6Var.d();
                    obj2.o = sr6Var.b;
                    obj2.z = sr6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = sr6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = sr6Var.n;
                    obj2.j = sr6Var.r;
                    obj2.h = sr6Var.x;
                    TLRPC.VideoSize videoSize = sr6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof wr6) {
                    wr6 wr6Var = (wr6) obj;
                    String str3 = wr6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = wr6Var;
                    }
                    obj2.e = wr6Var.c;
                    obj2.f = wr6Var.g;
                    obj2.k = wr6Var.s;
                    CharSequence charSequence2 = wr6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = wr6Var.n;
                    obj2.j = wr6Var.r;
                    obj2.h = wr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = wr6Var.N;
                    if (botInlineResult != null && wr6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = wr6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            zq5Var.e(arrayList, z5);
            if (i != 8) {
                zq5Var.c.W(true);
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
