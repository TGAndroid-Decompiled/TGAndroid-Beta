package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class b34 extends w34 {
    public final e F0;
    public final boolean G0;
    public final o54 H0;

    public b34(o54 o54Var, Context context, yxb yxbVar, e eVar, boolean z) {
        super(o54Var, context, yxbVar);
        this.H0 = o54Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        c34 c34Var = this.H0.D0;
        if (c34Var != null) {
            c34Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        o54 o54Var = this.H0;
        dx3 dx3Var = o54Var.g2;
        int i3 = o54Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = o54Var.d1;
        py6 d0 = py6.d0(i6);
        ArrayList arrayList = o54Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new s01(this, (byte) 4));
        ArrayList arrayList2 = o54Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            o54Var.F2.addAll(arrayList);
        }
        o54Var.C();
        bm.r(dx3Var);
        bm.g3(dx3Var, 1500L);
        py6 d02 = py6.d0(i6);
        d02.Y[0] = py6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = o54Var.f0; i7 < arrayList.size(); i7 = caf.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new eh2((byte) 0));
        rv7.f(i6).k(rv7.z0, 0, Boolean.TRUE);
        o54Var.Y(true);
        if (goa.W) {
            goa.N();
            e eVar = this.F0;
            if (eVar != null) {
                m41.b0(eVar).L(2131624018, hi6.M0(2131751296, null), hi6.M0(2131751295, null), hi6.N0("Settings"), new hh0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = o54Var.r;
            if (frameLayout != null) {
                new m41(frameLayout, o54Var.a2).I(2131624018, hi6.M0(2131751296, null), hi6.M0(2131751295, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        o54 o54Var = this.H0;
        o54Var.Z();
        c34 c34Var = o54Var.D0;
        if (c34Var != null) {
            c34Var.invalidate();
        }
        invalidate();
        p44 p44Var = o54Var.u1;
        if (p44Var != null) {
            p44Var.t();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (!this.G0) {
                this.H0.y0.invalidate();
            }
        }
    }
}
