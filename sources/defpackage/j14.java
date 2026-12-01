package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j14 extends e24 {
    public final e F0;
    public final boolean G0;
    public final w34 H0;

    public j14(w34 w34Var, Context context, atb atbVar, e eVar, boolean z) {
        super(w34Var, context, atbVar);
        this.H0 = w34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        k14 k14Var = this.H0.D0;
        if (k14Var != null) {
            k14Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        w34 w34Var = this.H0;
        lv3 lv3Var = w34Var.g2;
        int i3 = w34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = w34Var.d1;
        nv6 d0 = nv6.d0(i6);
        ArrayList arrayList = w34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new vz0(this, (byte) 3));
        ArrayList arrayList2 = w34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            w34Var.F2.addAll(arrayList);
        }
        w34Var.C();
        gl.r(lv3Var);
        gl.e3(lv3Var, 1500L);
        nv6 d02 = nv6.d0(i6);
        d02.Y[0] = nv6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = w34Var.f0; i7 < arrayList.size(); i7 = ute.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new ag2((byte) 0));
        or7.f(i6).k(or7.x0, 0, Boolean.TRUE);
        w34Var.Y(true);
        if (wja.W) {
            wja.N();
            e eVar = this.F0;
            if (eVar != null) {
                p31.b0(eVar).L(2131624018, ue6.M0(2131751294, null), ue6.M0(2131751293, null), ue6.N0("Settings"), new nw1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = w34Var.r;
            if (frameLayout != null) {
                new p31(frameLayout, w34Var.a2).I(2131624018, ue6.M0(2131751294, null), ue6.M0(2131751293, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        w34 w34Var = this.H0;
        w34Var.Z();
        k14 k14Var = w34Var.D0;
        if (k14Var != null) {
            k14Var.invalidate();
        }
        invalidate();
        x24 x24Var = w34Var.u1;
        if (x24Var != null) {
            x24Var.t();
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
