package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bva implements r18 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final tva d;

    public bva(tva tvaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = tvaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        tva tvaVar = this.d;
        bn9 bn9Var = tvaVar.y1;
        rva rvaVar = tvaVar.F1;
        a aVar = tvaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = rvaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && ep7.s1(tvaVar.a).m4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            rvaVar.f = ep7.s1(tvaVar.a).m4.l(-dialog.id);
            rvaVar.d = muc.w(ep7.s1(tvaVar.a).X1(Long.valueOf(dialog.id)));
            rvaVar.e = muc.x(ep7.s1(tvaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                rvaVar.f();
            }
            if (rvaVar.f != null) {
                v18.f(tvaVar.a).n(this, v18.v5);
            }
            if (z) {
                bn9Var.setVisibility(0);
                bn9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (muc.w(ep7.s1(tvaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(gl3.t(ep7.s1(tvaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(on6.M0(2131745267, null));
                } else if (dg2.o0(tvaVar.a, dialog.id)) {
                    int i3 = tvaVar.a;
                    aVar.setTitle(lw4.i(i3, ep7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(on6.M0(2131745267, null));
                } else {
                    aVar.setTitle(ep7.s1(tvaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(on6.M0(2131745247, null));
                }
                tvaVar.G2 = tvaVar.F2;
                j7b j7bVar = tvaVar.v2;
                if (j7bVar != null) {
                    j7bVar.d();
                }
                int[] iArr = new int[2];
                j7b j7bVar2 = new j7b(new ns4(0.0f));
                k7b k7bVar = new k7b(1000.0f);
                zw1 zw1Var = tvaVar.Z1;
                if (zw1Var != null && zw1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                k7bVar.b(f);
                k7bVar.a(1.0f);
                j7bVar2.m = k7bVar;
                tvaVar.v2 = j7bVar2;
                j7bVar2.b(new mua(this, this.c, iArr, (byte) 1));
                tvaVar.v2.a(new ey0(this, (byte) 12));
                tvaVar.v2.h();
                if (atomicReference.get() != null) {
                    cm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
