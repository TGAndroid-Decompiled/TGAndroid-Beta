package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o34 extends d44 {
    public final e I0;
    public final boolean J0;
    public final t54 K0;

    public o34(t54 t54Var, Context context, wie wieVar, e eVar, boolean z) {
        super(t54Var, context, wieVar);
        this.K0 = t54Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override
    public final void j() {
        u6a u6aVar = this.K0.G0;
        if (u6aVar != null) {
            u6aVar.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        t54 t54Var = this.K0;
        qu3 qu3Var = t54Var.i2;
        int i3 = t54Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = t54Var.g1;
        sy6 e0 = sy6.e0(i6);
        ArrayList arrayList = t54Var.h1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new a11(this, (byte) 4));
        ArrayList arrayList2 = t54Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            t54Var.H2.addAll(arrayList);
        }
        t54Var.B();
        nm.r(qu3Var);
        nm.i3(qu3Var, 1500L);
        sy6 e02 = sy6.e0(i6);
        e02.b0[0] = sy6.t(e02.K[0]);
        r1e r1eVar = new r1e();
        r1eVar.masks = false;
        r1eVar.emojis = false;
        for (int i7 = t54Var.i0; i7 < arrayList.size(); i7 = fhg.f(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, r1eVar.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(r1eVar, new ag1((byte) 2));
        yv7.f(i6).k(yv7.z0, 0, Boolean.TRUE);
        t54Var.X(true);
        if (fna.V) {
            fna.P();
            e eVar = this.I0;
            if (eVar != null) {
                u41.b0(eVar).L(2131624018, ki6.M0(2131751260, null), ki6.M0(2131751259, null), ki6.N0("Settings"), new xh0(eVar, (byte) 2)).j();
                return;
            }
            FrameLayout frameLayout = t54Var.r;
            if (frameLayout != null) {
                new u41(frameLayout, t54Var.d2).I(2131624018, ki6.M0(2131751260, null), ki6.M0(2131751259, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        t54 t54Var = this.K0;
        t54Var.Y();
        u6a u6aVar = t54Var.G0;
        if (u6aVar != null) {
            u6aVar.invalidate();
        }
        invalidate();
        v44 v44Var = t54Var.x1;
        if (v44Var != null) {
            v44Var.s();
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
