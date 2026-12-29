package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p34 extends e44 {
    public final e I0;
    public final boolean J0;
    public final u54 K0;

    public p34(u54 u54Var, Context context, ule uleVar, e eVar, boolean z) {
        super(u54Var, context, uleVar);
        this.K0 = u54Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override
    public final void j() {
        p8a p8aVar = this.K0.G0;
        if (p8aVar != null) {
            p8aVar.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        u54 u54Var = this.K0;
        ru3 ru3Var = u54Var.i2;
        int i3 = u54Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = u54Var.g1;
        zz6 e0 = zz6.e0(i6);
        ArrayList arrayList = u54Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new b11(this, (byte) 4));
        ArrayList arrayList2 = u54Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            u54Var.H2.addAll(arrayList);
        }
        u54Var.B();
        nm.r(ru3Var);
        nm.i3(ru3Var, 1500L);
        zz6 e02 = zz6.e0(i6);
        e02.b0[0] = zz6.t(e02.K[0]);
        o4e o4eVar = new o4e();
        o4eVar.masks = false;
        o4eVar.emojis = false;
        for (int i7 = u54Var.i0; i7 < arrayList.size(); i7 = zkg.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, o4eVar.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(o4eVar, new bg1((byte) 2));
        ex7.f(i6).k(ex7.z0, 0, Boolean.TRUE);
        u54Var.Y(true);
        if (apa.V) {
            apa.P();
            e eVar = this.I0;
            if (eVar != null) {
                v41.b0(eVar).L(2131624018, fj6.M0(2131751260, null), fj6.M0(2131751259, null), fj6.N0("Settings"), new xh0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = u54Var.r;
            if (frameLayout != null) {
                new v41(frameLayout, u54Var.d2).I(2131624018, fj6.M0(2131751260, null), fj6.M0(2131751259, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        u54 u54Var = this.K0;
        u54Var.Z();
        p8a p8aVar = u54Var.G0;
        if (p8aVar != null) {
            p8aVar.invalidate();
        }
        invalidate();
        w44 w44Var = u54Var.x1;
        if (w44Var != null) {
            w44Var.s();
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
