package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class gja implements zr7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final yja d;

    public gja(yja yjaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = yjaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        yja yjaVar = this.d;
        lc9 lc9Var = yjaVar.v1;
        wja wjaVar = yjaVar.C1;
        a aVar = yjaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = wjaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && yg7.s1(yjaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            wjaVar.f = yg7.s1(yjaVar.a).h4.l(-dialog.id);
            wjaVar.d = lhc.w(yg7.s1(yjaVar.a).X1(Long.valueOf(dialog.id)));
            wjaVar.e = lhc.x(yg7.s1(yjaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                wjaVar.f();
            }
            if (wjaVar.f != null) {
                ds7.f(yjaVar.a).n(this, ds7.t5);
            }
            if (z) {
                lc9Var.setVisibility(0);
                lc9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (lhc.w(yg7.s1(yjaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(uh3.t(yg7.s1(yjaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(of6.M0(2131745384, null));
                } else if (ne2.o0(yjaVar.a, dialog.id)) {
                    int i3 = yjaVar.a;
                    aVar.setTitle(jr4.j(i3, yg7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(of6.M0(2131745384, null));
                } else {
                    aVar.setTitle(yg7.s1(yjaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(of6.M0(2131745364, null));
                }
                yjaVar.D2 = yjaVar.C2;
                mva mvaVar = yjaVar.s2;
                if (mvaVar != null) {
                    mvaVar.d();
                }
                int[] iArr = new int[2];
                mva mvaVar2 = new mva(new on4(0.0f));
                nva nvaVar = new nva(1000.0f);
                bw1 bw1Var = yjaVar.W1;
                if (bw1Var != null && bw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                nvaVar.b(f);
                nvaVar.a(1.0f);
                mvaVar2.m = nvaVar;
                yjaVar.s2 = mvaVar2;
                mvaVar2.b(new qia(this, this.c, iArr, (byte) 1));
                yjaVar.s2.a(new fx0(this, (byte) 12));
                yjaVar.s2.h();
                if (atomicReference.get() != null) {
                    ol.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
