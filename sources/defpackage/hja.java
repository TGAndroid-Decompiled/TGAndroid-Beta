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
            if ((arrayList == null && zg7.s1(zjaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            xjaVar.f = zg7.s1(zjaVar.a).h4.l(-dialog.id);
            xjaVar.d = mhc.w(zg7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)));
            xjaVar.e = mhc.x(zg7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)));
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
                if (mhc.w(zg7.s1(zjaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(uh3.t(zg7.s1(zjaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(pf6.M0(2131745384, null));
                } else if (ne2.o0(zjaVar.a, dialog.id)) {
                    int i3 = zjaVar.a;
                    aVar.setTitle(kr4.j(i3, zg7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(pf6.M0(2131745384, null));
                } else {
                    aVar.setTitle(zg7.s1(zjaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(pf6.M0(2131745364, null));
                }
                zjaVar.D2 = zjaVar.C2;
                nva nvaVar = zjaVar.s2;
                if (nvaVar != null) {
                    nvaVar.d();
                }
                int[] iArr = new int[2];
                nva nvaVar2 = new nva(new pn4(0.0f));
                ova ovaVar = new ova(1000.0f);
                bw1 bw1Var = zjaVar.W1;
                if (bw1Var != null && bw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                ovaVar.b(f);
                ovaVar.a(1.0f);
                nvaVar2.m = ovaVar;
                zjaVar.s2 = nvaVar2;
                nvaVar2.b(new ria(this, this.c, iArr, (byte) 1));
                zjaVar.s2.a(new fx0(this, (byte) 12));
                zjaVar.s2.h();
                if (atomicReference.get() != null) {
                    ol.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
