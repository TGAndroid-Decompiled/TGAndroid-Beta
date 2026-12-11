package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l24 extends g34 {
    public final e F0;
    public final boolean G0;
    public final y44 H0;

    public l24(y44 y44Var, Context context, ewb ewbVar, e eVar, boolean z) {
        super(y44Var, context, ewbVar);
        this.H0 = y44Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        m24 m24Var = this.H0.D0;
        if (m24Var != null) {
            m24Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        y44 y44Var = this.H0;
        ow3 ow3Var = y44Var.g2;
        int i3 = y44Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = y44Var.d1;
        rx6 d0 = rx6.d0(i6);
        ArrayList arrayList = y44Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new s01(this, (byte) 4));
        ArrayList arrayList2 = y44Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            y44Var.F2.addAll(arrayList);
        }
        y44Var.C();
        am.r(ow3Var);
        am.g3(ow3Var, 1500L);
        rx6 d02 = rx6.d0(i6);
        d02.Y[0] = rx6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = y44Var.f0; i7 < arrayList.size(); i7 = z7f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new vg2((byte) 0));
        ru7.f(i6).k(ru7.z0, 0, Boolean.TRUE);
        y44Var.Y(true);
        if (uma.W) {
            uma.N();
            e eVar = this.F0;
            if (eVar != null) {
                m41.b0(eVar).L(2131624018, jh6.M0(2131751296, null), jh6.M0(2131751295, null), jh6.N0("Settings"), new hh0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = y44Var.r;
            if (frameLayout != null) {
                new m41(frameLayout, y44Var.a2).I(2131624018, jh6.M0(2131751296, null), jh6.M0(2131751295, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        y44 y44Var = this.H0;
        y44Var.Z();
        m24 m24Var = y44Var.D0;
        if (m24Var != null) {
            m24Var.invalidate();
        }
        invalidate();
        z34 z34Var = y44Var.u1;
        if (z34Var != null) {
            z34Var.t();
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
