package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class it5 implements z22 {
    public final mt5 a;

    public it5(mt5 mt5Var) {
        this.a = mt5Var;
    }

    @Override
    public final void H() {
        this.a.q();
    }

    @Override
    public final void I() {
        bm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var;
        mt5 mt5Var = this.a;
        e eVar = mt5Var.a;
        if (eVar != null && eVar.getParentActivity() != null && (f32Var = mt5Var.c) != null) {
            if (i != 8 && i != 7) {
                f32Var.Y(i);
                if (i == 0) {
                    mt5Var.l();
                    return;
                }
                return;
            }
            HashMap<Object, Object> selectedPhotos = f32Var.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = mt5Var.c.p1.getSelectedPhotosOrder();
            ArrayList arrayList = new ArrayList();
            boolean z5 = false;
            for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                ?? obj2 = new Object();
                arrayList.add(obj2);
                String str = null;
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    String str2 = hu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = hu6Var.I;
                    }
                    obj2.e = hu6Var.c;
                    obj2.f = hu6Var.g;
                    obj2.k = hu6Var.s;
                    obj2.p = hu6Var.d();
                    obj2.o = hu6Var.b;
                    obj2.z = hu6Var.m;
                    obj2.q = true;
                    CharSequence charSequence = hu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = hu6Var.n;
                    obj2.j = hu6Var.r;
                    obj2.h = hu6Var.x;
                    TLRPC.VideoSize videoSize = hu6Var.S;
                    obj2.v = videoSize;
                    z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
                } else if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    String str3 = lu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = lu6Var;
                    }
                    obj2.e = lu6Var.c;
                    obj2.f = lu6Var.g;
                    obj2.k = lu6Var.s;
                    CharSequence charSequence2 = lu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = lu6Var.n;
                    obj2.j = lu6Var.r;
                    obj2.h = lu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                    if (botInlineResult != null && lu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = lu6Var.O;
                    }
                    System.currentTimeMillis();
                }
            }
            mt5Var.e(arrayList, z5);
            if (i != 8) {
                mt5Var.c.W(true);
            }
        }
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
