package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n24 extends i34 {
    public final e F0;
    public final boolean G0;
    public final a54 H0;

    public n24(a54 a54Var, Context context, iwb iwbVar, e eVar, boolean z) {
        super(a54Var, context, iwbVar);
        this.H0 = a54Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        o24 o24Var = this.H0.D0;
        if (o24Var != null) {
            o24Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        a54 a54Var = this.H0;
        qw3 qw3Var = a54Var.g2;
        int i3 = a54Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = a54Var.d1;
        dy6 d0 = dy6.d0(i6);
        ArrayList arrayList = a54Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new s01(this, (byte) 4));
        ArrayList arrayList2 = a54Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            a54Var.F2.addAll(arrayList);
        }
        a54Var.C();
        bm.r(qw3Var);
        bm.g3(qw3Var, 1500L);
        dy6 d02 = dy6.d0(i6);
        d02.Y[0] = dy6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = a54Var.f0; i7 < arrayList.size(); i7 = i8f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new wg2((byte) 0));
        dv7.f(i6).k(dv7.z0, 0, Boolean.TRUE);
        a54Var.Y(true);
        if (bna.W) {
            bna.N();
            e eVar = this.F0;
            if (eVar != null) {
                m41.b0(eVar).L(2131624018, kh6.M0(2131751295, null), kh6.M0(2131751294, null), kh6.N0("Settings"), new jx1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = a54Var.r;
            if (frameLayout != null) {
                new m41(frameLayout, a54Var.a2).I(2131624018, kh6.M0(2131751295, null), kh6.M0(2131751294, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        a54 a54Var = this.H0;
        a54Var.Z();
        o24 o24Var = a54Var.D0;
        if (o24Var != null) {
            o24Var.invalidate();
        }
        invalidate();
        b44 b44Var = a54Var.u1;
        if (b44Var != null) {
            b44Var.t();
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
