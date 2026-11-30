package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n04 extends i14 {
    public final e F0;
    public final boolean G0;
    public final a34 H0;

    public n04(a34 a34Var, Context context, trb trbVar, e eVar, boolean z) {
        super(a34Var, context, trbVar);
        this.H0 = a34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        o04 o04Var = this.H0.D0;
        if (o04Var != null) {
            o04Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        a34 a34Var = this.H0;
        l04 l04Var = a34Var.g2;
        int i3 = a34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = a34Var.d1;
        qu6 d0 = qu6.d0(i6);
        ArrayList arrayList = a34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new kz0(this, (byte) 3));
        ArrayList arrayList2 = a34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            a34Var.F2.addAll(arrayList);
        }
        a34Var.C();
        hl.r(l04Var);
        hl.e3(l04Var, 1500L);
        qu6 d02 = qu6.d0(i6);
        d02.Y[0] = qu6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = a34Var.f0; i7 < arrayList.size(); i7 = rse.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new hf2((byte) 0));
        lq7.f(i6).k(lq7.x0, 0, Boolean.TRUE);
        a34Var.Y(true);
        if (qia.W) {
            qia.N();
            e eVar = this.F0;
            if (eVar != null) {
                e31.b0(eVar).L(2131624018, xd6.M0(2131751294, null), xd6.M0(2131751293, null), xd6.N0("Settings"), new bw1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = a34Var.r;
            if (frameLayout != null) {
                new e31(frameLayout, a34Var.a2).I(2131624018, xd6.M0(2131751294, null), xd6.M0(2131751293, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        a34 a34Var = this.H0;
        a34Var.Z();
        o04 o04Var = a34Var.D0;
        if (o04Var != null) {
            o04Var.invalidate();
        }
        invalidate();
        b24 b24Var = a34Var.u1;
        if (b24Var != null) {
            b24Var.t();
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
