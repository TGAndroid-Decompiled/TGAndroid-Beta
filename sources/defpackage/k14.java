package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k14 extends f24 {
    public final e F0;
    public final boolean G0;
    public final x34 H0;

    public k14(x34 x34Var, Context context, ysb ysbVar, e eVar, boolean z) {
        super(x34Var, context, ysbVar);
        this.H0 = x34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override
    public final void j() {
        l14 l14Var = this.H0.D0;
        if (l14Var != null) {
            l14Var.invalidate();
        }
    }

    @Override
    public final void o(int i, int i2) {
        x34 x34Var = this.H0;
        mv3 mv3Var = x34Var.g2;
        int i3 = x34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = x34Var.d1;
        ov6 d0 = ov6.d0(i6);
        ArrayList arrayList = x34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        Collections.sort(d0.t0(0), new vz0(this, (byte) 3));
        ArrayList arrayList2 = x34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            x34Var.F2.addAll(arrayList);
        }
        x34Var.C();
        gl.r(mv3Var);
        gl.e3(mv3Var, 1500L);
        ov6 d02 = ov6.d0(i6);
        d02.Y[0] = ov6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        for (int i7 = x34Var.f0; i7 < arrayList.size(); i7 = tte.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new ag2((byte) 0));
        nr7.f(i6).k(nr7.x0, 0, Boolean.TRUE);
        x34Var.Y(true);
        if (vja.W) {
            vja.N();
            e eVar = this.F0;
            if (eVar != null) {
                p31.b0(eVar).L(2131624018, ve6.M0(2131751294, null), ve6.M0(2131751293, null), ve6.N0("Settings"), new nw1(eVar, (byte) 1)).j();
                return;
            }
            FrameLayout frameLayout = x34Var.r;
            if (frameLayout != null) {
                new p31(frameLayout, x34Var.a2).I(2131624018, ve6.M0(2131751294, null), ve6.M0(2131751293, null)).j();
            }
        }
    }

    @Override
    public final void p() {
        x34 x34Var = this.H0;
        x34Var.Z();
        l14 l14Var = x34Var.D0;
        if (l14Var != null) {
            l14Var.invalidate();
        }
        invalidate();
        y24 y24Var = x34Var.u1;
        if (y24Var != null) {
            y24Var.t();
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
