package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f24 extends a34 {
    public final e F0;
    public final boolean G0;
    public final s44 H0;

    public f24(s44 s44Var, Context context, hvb hvbVar, e eVar, boolean z) {
        super(s44Var, context, hvbVar);
        this.H0 = s44Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        g24 g24Var = this.H0.D0;
        if (g24Var != null) {
            g24Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        s44 s44Var = this.H0;
        hw3 hw3Var = s44Var.g2;
        int i3 = s44Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = s44Var.d1;
        sw6 d0 = sw6.d0(i6);
        ArrayList arrayList = s44Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new i01(this, (byte) 4));
        ArrayList arrayList2 = s44Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            s44Var.F2.addAll(arrayList);
        }
        s44Var.C();
        pl.r(hw3Var);
        pl.f3(hw3Var, 1500L);
        sw6 d02 = sw6.d0(i6);
        d02.Y[0] = sw6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = s44Var.f0; i7 < arrayList.size(); i7 = iwe.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new ng2((byte) 0));
        rt7.f(i6).k(rt7.z0, 0, Boolean.TRUE);
        s44Var.Y(true);
        if (tla.V) {
            tla.N();
            e eVar = this.F0;
            if (eVar != null) {
                c41.b0(eVar).L(2131624018, ag6.M0(2131751294, null), ag6.M0(2131751293, null), ag6.N0("Settings"), new ax1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = s44Var.r;
            if (frameLayout != null) {
                new c41(frameLayout, s44Var.a2).I(2131624018, ag6.M0(2131751294, null), ag6.M0(2131751293, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        s44 s44Var = this.H0;
        s44Var.Z();
        g24 g24Var = s44Var.D0;
        if (g24Var != null) {
            g24Var.invalidate();
        }
        invalidate();
        t34 t34Var = s44Var.u1;
        if (t34Var != null) {
            t34Var.t();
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
