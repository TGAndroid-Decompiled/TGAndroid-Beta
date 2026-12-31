package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.a;
public final class kha implements ss7 {
    public final qub a;
    public final AtomicReference b;
    public final View c;
    public final bia d;

    public kha(bia biaVar, qub qubVar, AtomicReference atomicReference, View view) {
        this.d = biaVar;
        this.a = qubVar;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        bia biaVar = this.d;
        rb9 rb9Var = biaVar.y1;
        zha zhaVar = biaVar.F1;
        a aVar = biaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        qub qubVar = this.a;
        if (longValue == (-qubVar.id)) {
            ArrayList arrayList = zhaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && gg7.w1(biaVar.a).m4.m(-qubVar.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            zhaVar.f = gg7.w1(biaVar.a).m4.m(-qubVar.id);
            zhaVar.d = iif.w(gg7.w1(biaVar.a).b2(Long.valueOf(qubVar.id)));
            zhaVar.e = iif.x(gg7.w1(biaVar.a).b2(Long.valueOf(qubVar.id)));
            if (z) {
                zhaVar.f();
            }
            if (zhaVar.f != null) {
                ws7.f(biaVar.a).n(this, ws7.z5);
            }
            if (z) {
                rb9Var.setVisibility(0);
                rb9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (iif.w(gg7.w1(biaVar.a).b2(Long.valueOf(qubVar.id)))) {
                    aVar.setTitle(nth.t(gg7.w1(biaVar.a).b2(Long.valueOf(qubVar.id))));
                    aVar.setSubtitle(rf6.M0(2131745192, null));
                } else if (gd2.o0(biaVar.a, qubVar.id)) {
                    int i3 = biaVar.a;
                    aVar.setTitle(xq4.i(i3, gg7.w1(i3).O0(Long.valueOf(-qubVar.id)), false));
                    aVar.setSubtitle(rf6.M0(2131745192, null));
                } else {
                    aVar.setTitle(gg7.w1(biaVar.a).O0(Long.valueOf(-qubVar.id)).title);
                    aVar.setSubtitle(rf6.M0(2131745172, null));
                }
                biaVar.G2 = biaVar.F2;
                ata ataVar = biaVar.v2;
                if (ataVar != null) {
                    ataVar.d();
                }
                int[] iArr = new int[2];
                ata ataVar2 = new ata(new dn4(0.0f));
                bta btaVar = new bta(1000.0f);
                wu1 wu1Var = biaVar.Z1;
                if (wu1Var != null && wu1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                btaVar.b(f);
                btaVar.a(1.0f);
                ataVar2.m = btaVar;
                biaVar.v2 = ataVar2;
                ataVar2.b(new vga(this, this.c, iArr, (byte) 1));
                biaVar.v2.a(new nx0(this, (byte) 12));
                biaVar.v2.h();
                if (atomicReference.get() != null) {
                    pm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
