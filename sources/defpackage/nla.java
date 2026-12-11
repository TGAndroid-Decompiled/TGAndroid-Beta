package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class nla implements nu7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final gma d;

    public nla(gma gmaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = gmaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        gma gmaVar = this.d;
        ye9 ye9Var = gmaVar.v1;
        ema emaVar = gmaVar.C1;
        a aVar = gmaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = emaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && li7.s1(gmaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            emaVar.f = li7.s1(gmaVar.a).j4.l(-dialog.id);
            emaVar.d = rjc.w(li7.s1(gmaVar.a).X1(Long.valueOf(dialog.id)));
            emaVar.e = rjc.x(li7.s1(gmaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                emaVar.f();
            }
            if (emaVar.f != null) {
                ru7.f(gmaVar.a).n(this, ru7.v5);
            }
            if (z) {
                ye9Var.setVisibility(0);
                ye9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (rjc.w(li7.s1(gmaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(fi3.t(li7.s1(gmaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(jh6.M0(2131745319, null));
                } else if (ve2.o0(gmaVar.a, dialog.id)) {
                    int i3 = gmaVar.a;
                    aVar.setTitle(zr4.j(i3, li7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(jh6.M0(2131745319, null));
                } else {
                    aVar.setTitle(li7.s1(gmaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(jh6.M0(2131745299, null));
                }
                gmaVar.D2 = gmaVar.C2;
                zxa zxaVar = gmaVar.s2;
                if (zxaVar != null) {
                    zxaVar.d();
                }
                int[] iArr = new int[2];
                zxa zxaVar2 = new zxa(new eo4(0.0f));
                aya ayaVar = new aya(1000.0f);
                hw1 hw1Var = gmaVar.W1;
                if (hw1Var != null && hw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                ayaVar.b(f);
                ayaVar.a(1.0f);
                zxaVar2.m = ayaVar;
                gmaVar.s2 = zxaVar2;
                zxaVar2.b(new yka(this, this.c, iArr, (byte) 1));
                gmaVar.s2.a(new qx0(this, (byte) 12));
                gmaVar.s2.h();
                if (atomicReference.get() != null) {
                    am.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
