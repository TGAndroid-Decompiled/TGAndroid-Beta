package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class hja implements as7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final zja d;

    public hja(zja zjaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = zjaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        zja zjaVar = this.d;
        mc9 mc9Var = zjaVar.v1;
        xja xjaVar = zjaVar.C1;
        a aVar = zjaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = xjaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && ah7.s1(zjaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            xjaVar.f = ah7.s1(zjaVar.a).j4.l(-dialog.id);
            xjaVar.d = mhc.w(ah7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)));
            xjaVar.e = mhc.x(ah7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                xjaVar.f();
            }
            if (xjaVar.f != null) {
                es7.f(zjaVar.a).n(this, es7.t5);
            }
            if (z) {
                mc9Var.setVisibility(0);
                mc9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (mhc.w(ah7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(vh3.t(ah7.s1(zjaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(qf6.M0(2131745381, null));
                } else if (oe2.o0(zjaVar.a, dialog.id)) {
                    int i3 = zjaVar.a;
                    aVar.setTitle(lr4.j(i3, ah7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(qf6.M0(2131745381, null));
                } else {
                    aVar.setTitle(ah7.s1(zjaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(qf6.M0(2131745361, null));
                }
                zjaVar.D2 = zjaVar.C2;
                nva nvaVar = zjaVar.s2;
                if (nvaVar != null) {
                    nvaVar.d();
                }
                int[] iArr = new int[2];
                nva nvaVar2 = new nva(new qn4(0.0f));
                ova ovaVar = new ova(1000.0f);
                cw1 cw1Var = zjaVar.W1;
                if (cw1Var != null && cw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                ovaVar.b(f);
                ovaVar.a(1.0f);
                nvaVar2.m = ovaVar;
                zjaVar.s2 = nvaVar2;
                nvaVar2.b(new ria(this, this.c, iArr, (byte) 1));
                zjaVar.s2.a(new gx0(this, (byte) 12));
                zjaVar.s2.h();
                if (atomicReference.get() != null) {
                    pl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
