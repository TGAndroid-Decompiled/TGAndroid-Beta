package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k04 extends f14 {
    public final e F0;
    public final boolean G0;
    public final x24 H0;

    public k04(x24 x24Var, Context context, kqb kqbVar, e eVar, boolean z) {
        super(x24Var, context, kqbVar);
        this.H0 = x24Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        l04 l04Var = this.H0.D0;
        if (l04Var != null) {
            l04Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        x24 x24Var = this.H0;
        i04 i04Var = x24Var.g2;
        int i3 = x24Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = x24Var.d1;
        ot6 d0 = ot6.d0(i6);
        ArrayList arrayList = x24Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new kz0(this, (byte) 2));
        ArrayList arrayList2 = x24Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            x24Var.F2.addAll(arrayList);
        }
        x24Var.C();
        gl.r(i04Var);
        gl.e3(i04Var, 1500L);
        ot6 d02 = ot6.d0(i6);
        d02.Y[0] = ot6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = x24Var.f0; i7 < arrayList.size(); i7 = a2f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new gf2((byte) 0));
        ep7.f(i6).k(ep7.x0, 0, Boolean.TRUE);
        x24Var.X(true);
        if (kha.W) {
            kha.N();
            e eVar = this.F0;
            if (eVar != null) {
                e31.b0(eVar).L(2131624018, sc6.M0(2131751294, null), sc6.M0(2131751293, null), sc6.N0("Settings"), new bw1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = x24Var.r;
            if (frameLayout != null) {
                new e31(frameLayout, x24Var.a2).I(2131624018, sc6.M0(2131751294, null), sc6.M0(2131751293, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        x24 x24Var = this.H0;
        x24Var.Y();
        l04 l04Var = x24Var.D0;
        if (l04Var != null) {
            l04Var.invalidate();
        }
        invalidate();
        y14 y14Var = x24Var.u1;
        if (y14Var != null) {
            y14Var.t();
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
