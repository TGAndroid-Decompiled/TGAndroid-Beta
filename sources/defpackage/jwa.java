package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class jwa implements a38 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final bxa d;

    public jwa(bxa bxaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = bxaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        bxa bxaVar = this.d;
        oo9 oo9Var = bxaVar.y1;
        zwa zwaVar = bxaVar.F1;
        a aVar = bxaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = zwaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && kq7.w1(bxaVar.a).m4.m(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            zwaVar.f = kq7.w1(bxaVar.a).m4.m(-dialog.id);
            zwaVar.d = zfe.w(kq7.w1(bxaVar.a).b2(Long.valueOf(dialog.id)));
            zwaVar.e = zfe.x(kq7.w1(bxaVar.a).b2(Long.valueOf(dialog.id)));
            if (z) {
                zwaVar.f();
            }
            if (zwaVar.f != null) {
                e38.f(bxaVar.a).n(this, e38.z5);
            }
            if (z) {
                oo9Var.setVisibility(0);
                oo9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (zfe.w(kq7.w1(bxaVar.a).b2(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(dm3.t(kq7.w1(bxaVar.a).b2(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(qo6.M0(2131745225, null));
                } else if (yg2.o0(bxaVar.a, dialog.id)) {
                    int i3 = bxaVar.a;
                    aVar.setTitle(jx4.i(i3, kq7.w1(i3).O0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(qo6.M0(2131745225, null));
                } else {
                    aVar.setTitle(kq7.w1(bxaVar.a).O0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(qo6.M0(2131745205, null));
                }
                bxaVar.G2 = bxaVar.F2;
                z8b z8bVar = bxaVar.v2;
                if (z8bVar != null) {
                    z8bVar.d();
                }
                int[] iArr = new int[2];
                z8b z8bVar2 = new z8b(new mt4(0.0f));
                a9b a9bVar = new a9b(1000.0f);
                rx1 rx1Var = bxaVar.Z1;
                if (rx1Var != null && rx1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                a9bVar.b(f);
                a9bVar.a(1.0f);
                z8bVar2.m = a9bVar;
                bxaVar.v2 = z8bVar2;
                z8bVar2.b(new uva(this, this.c, iArr, (byte) 1));
                bxaVar.v2.a(new yy0(this, (byte) 12));
                bxaVar.v2.h();
                if (atomicReference.get() != null) {
                    an.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
