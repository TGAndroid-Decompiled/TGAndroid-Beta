package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bpa implements tw7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final tpa d;

    public bpa(tpa tpaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = tpaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        tpa tpaVar = this.d;
        bi9 bi9Var = tpaVar.v1;
        rpa rpaVar = tpaVar.C1;
        a aVar = tpaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = rpaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && pk7.u1(tpaVar.a).j4.m(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            rpaVar.f = pk7.u1(tpaVar.a).j4.m(-dialog.id);
            rpaVar.d = moc.w(pk7.u1(tpaVar.a).Z1(Long.valueOf(dialog.id)));
            rpaVar.e = moc.x(pk7.u1(tpaVar.a).Z1(Long.valueOf(dialog.id)));
            if (z) {
                rpaVar.f();
            }
            if (rpaVar.f != null) {
                xw7.f(tpaVar.a).n(this, xw7.y5);
            }
            if (z) {
                bi9Var.setVisibility(0);
                bi9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (moc.w(pk7.u1(tpaVar.a).Z1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(qi3.t(pk7.u1(tpaVar.a).Z1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(wi6.M0(2131745253, null));
                } else if (bf2.o0(tpaVar.a, dialog.id)) {
                    int i3 = tpaVar.a;
                    aVar.setTitle(ps4.i(i3, pk7.u1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(wi6.M0(2131745253, null));
                } else {
                    aVar.setTitle(pk7.u1(tpaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(wi6.M0(2131745233, null));
                }
                tpaVar.D2 = tpaVar.C2;
                l1b l1bVar = tpaVar.s2;
                if (l1bVar != null) {
                    l1bVar.d();
                }
                int[] iArr = new int[2];
                l1b l1bVar2 = new l1b(new to4(0.0f));
                m1b m1bVar = new m1b(1000.0f);
                zv1 zv1Var = tpaVar.W1;
                if (zv1Var != null && zv1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                m1bVar.b(f);
                m1bVar.a(1.0f);
                l1bVar2.m = m1bVar;
                tpaVar.s2 = l1bVar2;
                l1bVar2.b(new moa(this, this.c, iArr, (byte) 1));
                tpaVar.s2.a(new mx0(this, (byte) 12));
                tpaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
