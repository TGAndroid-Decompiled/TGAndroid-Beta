package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j24 extends e34 {
    public final e F0;
    public final boolean G0;
    public final w44 H0;

    public j24(w44 w44Var, Context context, nvb nvbVar, e eVar, boolean z) {
        super(w44Var, context, nvbVar);
        this.H0 = w44Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        k24 k24Var = this.H0.D0;
        if (k24Var != null) {
            k24Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        w44 w44Var = this.H0;
        lw3 lw3Var = w44Var.g2;
        int i3 = w44Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = w44Var.d1;
        yw6 d0 = yw6.d0(i6);
        ArrayList arrayList = w44Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new n01(this, (byte) 4));
        ArrayList arrayList2 = w44Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            w44Var.F2.addAll(arrayList);
        }
        w44Var.C();
        ul.r(lw3Var);
        ul.f3(lw3Var, 1500L);
        yw6 d02 = yw6.d0(i6);
        d02.Y[0] = yw6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = w44Var.f0; i7 < arrayList.size(); i7 = o7f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new sg2((byte) 0));
        yt7.f(i6).k(yt7.z0, 0, Boolean.TRUE);
        w44Var.Y(true);
        if (fma.W) {
            fma.N();
            e eVar = this.F0;
            if (eVar != null) {
                h41.b0(eVar).L(2131624018, fg6.M0(2131751295, null), fg6.M0(2131751294, null), fg6.N0("Settings"), new fx1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = w44Var.r;
            if (frameLayout != null) {
                new h41(frameLayout, w44Var.a2).I(2131624018, fg6.M0(2131751295, null), fg6.M0(2131751294, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        w44 w44Var = this.H0;
        w44Var.Z();
        k24 k24Var = w44Var.D0;
        if (k24Var != null) {
            k24Var.invalidate();
        }
        invalidate();
        x34 x34Var = w44Var.u1;
        if (x34Var != null) {
            x34Var.t();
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
