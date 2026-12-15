package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bna implements ov7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final una d;

    public bna(una unaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = unaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        una unaVar = this.d;
        eg9 eg9Var = unaVar.v1;
        sna snaVar = unaVar.C1;
        a aVar = unaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = snaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && mj7.s1(unaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            snaVar.f = mj7.s1(unaVar.a).j4.l(-dialog.id);
            snaVar.d = tlc.w(mj7.s1(unaVar.a).X1(Long.valueOf(dialog.id)));
            snaVar.e = tlc.x(mj7.s1(unaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                snaVar.f();
            }
            if (snaVar.f != null) {
                sv7.f(unaVar.a).n(this, sv7.v5);
            }
            if (z) {
                eg9Var.setVisibility(0);
                eg9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (tlc.w(mj7.s1(unaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(si3.t(mj7.s1(unaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ii6.M0(2131745303, null));
                } else if (bf2.o0(unaVar.a, dialog.id)) {
                    int i3 = unaVar.a;
                    aVar.setTitle(ps4.i(i3, mj7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ii6.M0(2131745303, null));
                } else {
                    aVar.setTitle(mj7.s1(unaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ii6.M0(2131745283, null));
                }
                unaVar.D2 = unaVar.C2;
                nza nzaVar = unaVar.s2;
                if (nzaVar != null) {
                    nzaVar.d();
                }
                int[] iArr = new int[2];
                nza nzaVar2 = new nza(new vo4(0.0f));
                oza ozaVar = new oza(1000.0f);
                gw1 gw1Var = unaVar.W1;
                if (gw1Var != null && gw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                ozaVar.b(f);
                ozaVar.a(1.0f);
                nzaVar2.m = ozaVar;
                unaVar.s2 = nzaVar2;
                nzaVar2.b(new mma(this, this.c, iArr, (byte) 1));
                unaVar.s2.a(new qx0(this, (byte) 12));
                unaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
