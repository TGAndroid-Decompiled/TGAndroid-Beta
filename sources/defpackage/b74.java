package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_reorderStickerSets;
import org.telegram.ui.ActionBar.e;
public final class b74 extends w74 {
    public final e I0;
    public final boolean J0;
    public final n94 K0;

    public b74(n94 n94Var, Context context, z6c z6cVar, e eVar, boolean z) {
        super(n94Var, context, z6cVar);
        this.K0 = n94Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override
    public final void j() {
        c74 c74Var = this.K0.G0;
        if (c74Var != null) {
            c74Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        n94 n94Var = this.K0;
        x04 x04Var = n94Var.i2;
        int i3 = n94Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = n94Var.g1;
        i57 e0 = i57.e0(i6);
        ArrayList arrayList = n94Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new g21(this, (byte) 4));
        ArrayList arrayList2 = n94Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            n94Var.H2.addAll(arrayList);
        }
        n94Var.C();
        cn.r(x04Var);
        cn.h3(x04Var, 1500L);
        i57 e02 = i57.e0(i6);
        e02.b0[0] = i57.t(e02.K[0]);
        TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
        tLMethod_messages_reorderStickerSets.masks = false;
        tLMethod_messages_reorderStickerSets.emojis = false;
        for (int i7 = n94Var.i0; i7 < arrayList.size(); i7 = u9e.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tLMethod_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_messages_reorderStickerSets, new jj2((byte) 0));
        v28.f(i6).k(v28.z0, 0, Boolean.TRUE);
        n94Var.X(true);
        if (xwa.V) {
            xwa.P();
            e eVar = this.I0;
            if (eVar != null) {
                b61.b0(eVar).L(2131624018, uo6.M0(2131751260, null), uo6.M0(2131751259, null), uo6.N0("Settings"), new ti0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = n94Var.r;
            if (frameLayout != null) {
                new b61(frameLayout, n94Var.d2).I(2131624018, uo6.M0(2131751260, null), uo6.M0(2131751259, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        n94 n94Var = this.K0;
        n94Var.Y();
        c74 c74Var = n94Var.G0;
        if (c74Var != null) {
            c74Var.invalidate();
        }
        invalidate();
        o84 o84Var = n94Var.x1;
        if (o84Var != null) {
            o84Var.t();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (!this.J0) {
                this.K0.B0.invalidate();
            }
        }
    }
}
