package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qr5 implements r22 {
    public final ur5 a;

    public qr5(ur5 ur5Var) {
        this.a = ur5Var;
    }

    @Override
    public final void R() {
        this.a.q();
    }

    @Override
    public final void b0() {
        pl.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var;
        ur5 ur5Var = this.a;
        e eVar = ur5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (x22Var = ur5Var.c) != null) {
            if (i != 8 && i != 7) {
                x22Var.Y(i);
                if (i == 0) {
                    ur5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = x22Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = ur5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    String str2 = ms6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = ms6Var.I;
                    }
                    obj2.e = ms6Var.c;
                    obj2.f = ms6Var.g;
                    obj2.k = ms6Var.s;
                    obj2.p = ms6Var.d();
                    obj2.o = ms6Var.b;
                    obj2.z = ms6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = ms6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = ms6Var.n;
                    obj2.j = ms6Var.r;
                    obj2.h = ms6Var.x;
                    TLRPC.VideoSize videoSize = ms6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    String str3 = qs6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = qs6Var;
                    }
                    obj2.e = qs6Var.c;
                    obj2.f = qs6Var.g;
                    obj2.k = qs6Var.s;
                    CharSequence charSequence2 = qs6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = qs6Var.n;
                    obj2.j = qs6Var.r;
                    obj2.h = qs6Var.x;
                    TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                    if (botInlineResult != null && qs6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = qs6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            ur5Var.e(arrayList, z5);
            if (i != 8) {
                ur5Var.c.W(true);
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
