package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_reorderStickerSets;
import org.telegram.ui.ActionBar.e;
public final class d74 extends y74 {
    public final e I0;
    public final boolean J0;
    public final p94 K0;

    public d74(p94 p94Var, Context context, h8c h8cVar, e eVar, boolean z) {
        super(p94Var, context, h8cVar);
        this.K0 = p94Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override
    public final void j() {
        e74 e74Var = this.K0.G0;
        if (e74Var != null) {
            e74Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        p94 p94Var = this.K0;
        z04 z04Var = p94Var.i2;
        int i3 = p94Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = p94Var.g1;
        x57 e0 = x57.e0(i6);
        ArrayList arrayList = p94Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new i21(this, (byte) 4));
        ArrayList arrayList2 = p94Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            p94Var.H2.addAll(arrayList);
        }
        p94Var.C();
        cn.r(z04Var);
        cn.h3(z04Var, 1500L);
        x57 e02 = x57.e0(i6);
        e02.b0[0] = x57.t(e02.K[0]);
        TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
        tLMethod_messages_reorderStickerSets.masks = false;
        tLMethod_messages_reorderStickerSets.emojis = false;
        for (int i7 = p94Var.i0; i7 < arrayList.size(); i7 = ide.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tLMethod_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_messages_reorderStickerSets, new lj2((byte) 0));
        j38.f(i6).k(j38.z0, 0, Boolean.TRUE);
        p94Var.X(true);
        if (yxa.V) {
            yxa.P();
            e eVar = this.I0;
            if (eVar != null) {
                d61.b0(eVar).L(2131624018, xo6.M0(2131751260, null), xo6.M0(2131751259, null), xo6.N0("Settings"), new ti0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = p94Var.r;
            if (frameLayout != null) {
                new d61(frameLayout, p94Var.d2).I(2131624018, xo6.M0(2131751260, null), xo6.M0(2131751259, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        p94 p94Var = this.K0;
        p94Var.Y();
        e74 e74Var = p94Var.G0;
        if (e74Var != null) {
            e74Var.invalidate();
        }
        invalidate();
        q84 q84Var = p94Var.x1;
        if (q84Var != null) {
            q84Var.t();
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
