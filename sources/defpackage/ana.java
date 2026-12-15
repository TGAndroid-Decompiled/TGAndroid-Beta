package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class ana implements nv7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final tna d;

    public ana(tna tnaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = tnaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        tna tnaVar = this.d;
        dg9 dg9Var = tnaVar.v1;
        rna rnaVar = tnaVar.C1;
        a aVar = tnaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = rnaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && lj7.s1(tnaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            rnaVar.f = lj7.s1(tnaVar.a).j4.l(-dialog.id);
            rnaVar.d = rlc.w(lj7.s1(tnaVar.a).X1(Long.valueOf(dialog.id)));
            rnaVar.e = rlc.x(lj7.s1(tnaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                rnaVar.f();
            }
            if (rnaVar.f != null) {
                rv7.f(tnaVar.a).n(this, rv7.v5);
            }
            if (z) {
                dg9Var.setVisibility(0);
                dg9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (rlc.w(lj7.s1(tnaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(si3.t(lj7.s1(tnaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(hi6.M0(2131745303, null));
                } else if (bf2.o0(tnaVar.a, dialog.id)) {
                    int i3 = tnaVar.a;
                    aVar.setTitle(os4.i(i3, lj7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(hi6.M0(2131745303, null));
                } else {
                    aVar.setTitle(lj7.s1(tnaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(hi6.M0(2131745283, null));
                }
                tnaVar.D2 = tnaVar.C2;
                mza mzaVar = tnaVar.s2;
                if (mzaVar != null) {
                    mzaVar.d();
                }
                int[] iArr = new int[2];
                mza mzaVar2 = new mza(new uo4(0.0f));
                nza nzaVar = new nza(1000.0f);
                gw1 gw1Var = tnaVar.W1;
                if (gw1Var != null && gw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                nzaVar.b(f);
                nzaVar.a(1.0f);
                mzaVar2.m = nzaVar;
                tnaVar.s2 = mzaVar2;
                mzaVar2.b(new lma(this, this.c, iArr, (byte) 1));
                tnaVar.s2.a(new qx0(this, (byte) 12));
                tnaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
