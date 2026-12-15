package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c34 extends x34 {
    public final e F0;
    public final boolean G0;
    public final p54 H0;

    public c34(p54 p54Var, Context context, ayb aybVar, e eVar, boolean z) {
        super(p54Var, context, aybVar);
        this.H0 = p54Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        d34 d34Var = this.H0.D0;
        if (d34Var != null) {
            d34Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        p54 p54Var = this.H0;
        ex3 ex3Var = p54Var.g2;
        int i3 = p54Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = p54Var.d1;
        qy6 d0 = qy6.d0(i6);
        ArrayList arrayList = p54Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new s01(this, (byte) 4));
        ArrayList arrayList2 = p54Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            p54Var.F2.addAll(arrayList);
        }
        p54Var.C();
        bm.r(ex3Var);
        bm.g3(ex3Var, 1500L);
        qy6 d02 = qy6.d0(i6);
        d02.Y[0] = qy6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = p54Var.f0; i7 < arrayList.size(); i7 = eaf.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new eh2((byte) 0));
        sv7.f(i6).k(sv7.z0, 0, Boolean.TRUE);
        p54Var.Y(true);
        if (hoa.W) {
            hoa.N();
            e eVar = this.F0;
            if (eVar != null) {
                m41.b0(eVar).L(2131624018, ii6.M0(2131751296, null), ii6.M0(2131751295, null), ii6.N0("Settings"), new hh0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = p54Var.r;
            if (frameLayout != null) {
                new m41(frameLayout, p54Var.a2).I(2131624018, ii6.M0(2131751296, null), ii6.M0(2131751295, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        p54 p54Var = this.H0;
        p54Var.Z();
        d34 d34Var = p54Var.D0;
        if (d34Var != null) {
            d34Var.invalidate();
        }
        invalidate();
        q44 q44Var = p54Var.u1;
        if (q44Var != null) {
            q44Var.t();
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
