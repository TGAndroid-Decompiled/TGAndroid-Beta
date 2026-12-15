package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class dna implements qv7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final wna d;

    public dna(wna wnaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = wnaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        wna wnaVar = this.d;
        gg9 gg9Var = wnaVar.v1;
        una unaVar = wnaVar.C1;
        a aVar = wnaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = unaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && oj7.s1(wnaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            unaVar.f = oj7.s1(wnaVar.a).j4.l(-dialog.id);
            unaVar.d = wlc.w(oj7.s1(wnaVar.a).X1(Long.valueOf(dialog.id)));
            unaVar.e = wlc.x(oj7.s1(wnaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                unaVar.f();
            }
            if (unaVar.f != null) {
                uv7.f(wnaVar.a).n(this, uv7.v5);
            }
            if (z) {
                gg9Var.setVisibility(0);
                gg9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (wlc.w(oj7.s1(wnaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(si3.t(oj7.s1(wnaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ki6.M0(2131745303, null));
                } else if (bf2.o0(wnaVar.a, dialog.id)) {
                    int i3 = wnaVar.a;
                    aVar.setTitle(ps4.i(i3, oj7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ki6.M0(2131745303, null));
                } else {
                    aVar.setTitle(oj7.s1(wnaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ki6.M0(2131745283, null));
                }
                wnaVar.D2 = wnaVar.C2;
                pza pzaVar = wnaVar.s2;
                if (pzaVar != null) {
                    pzaVar.d();
                }
                int[] iArr = new int[2];
                pza pzaVar2 = new pza(new vo4(0.0f));
                qza qzaVar = new qza(1000.0f);
                gw1 gw1Var = wnaVar.W1;
                if (gw1Var != null && gw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                qzaVar.b(f);
                qzaVar.a(1.0f);
                pzaVar2.m = qzaVar;
                wnaVar.s2 = pzaVar2;
                pzaVar2.b(new oma(this, this.c, iArr, (byte) 1));
                wnaVar.s2.a(new qx0(this, (byte) 12));
                wnaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
