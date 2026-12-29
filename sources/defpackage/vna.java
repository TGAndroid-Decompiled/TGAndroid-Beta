package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.a;
public final class vna implements ax7 {
    public final g0c a;
    public final AtomicReference b;
    public final View c;
    public final noa d;

    public vna(noa noaVar, g0c g0cVar, AtomicReference atomicReference, View view) {
        this.d = noaVar;
        this.a = g0cVar;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        noa noaVar = this.d;
        ch9 ch9Var = noaVar.y1;
        loa loaVar = noaVar.F1;
        a aVar = noaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        g0c g0cVar = this.a;
        if (longValue == (-g0cVar.id)) {
            ArrayList arrayList = loaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && mk7.w1(noaVar.a).m4.m(-g0cVar.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            loaVar.f = mk7.w1(noaVar.a).m4.m(-g0cVar.id);
            loaVar.d = faf.w(mk7.w1(noaVar.a).b2(Long.valueOf(g0cVar.id)));
            loaVar.e = faf.x(mk7.w1(noaVar.a).b2(Long.valueOf(g0cVar.id)));
            if (z) {
                loaVar.f();
            }
            if (loaVar.f != null) {
                ex7.f(noaVar.a).n(this, ex7.z5);
            }
            if (z) {
                ch9Var.setVisibility(0);
                ch9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (faf.w(mk7.w1(noaVar.a).b2(Long.valueOf(g0cVar.id)))) {
                    aVar.setTitle(gj3.t(mk7.w1(noaVar.a).b2(Long.valueOf(g0cVar.id))));
                    aVar.setSubtitle(fj6.M0(2131745192, null));
                } else if (qe2.o0(noaVar.a, g0cVar.id)) {
                    int i3 = noaVar.a;
                    aVar.setTitle(lt4.i(i3, mk7.w1(i3).O0(Long.valueOf(-g0cVar.id)), false));
                    aVar.setSubtitle(fj6.M0(2131745192, null));
                } else {
                    aVar.setTitle(mk7.w1(noaVar.a).O0(Long.valueOf(-g0cVar.id)).title);
                    aVar.setSubtitle(fj6.M0(2131745172, null));
                }
                noaVar.G2 = noaVar.F2;
                sza szaVar = noaVar.v2;
                if (szaVar != null) {
                    szaVar.d();
                }
                int[] iArr = new int[2];
                sza szaVar2 = new sza(new pp4(0.0f));
                tza tzaVar = new tza(1000.0f);
                yv1 yv1Var = noaVar.Z1;
                if (yv1Var != null && yv1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                tzaVar.b(f);
                tzaVar.a(1.0f);
                szaVar2.m = tzaVar;
                noaVar.v2 = szaVar2;
                szaVar2.b(new gna(this, this.c, iArr, (byte) 1));
                noaVar.v2.a(new yx0(this, (byte) 12));
                noaVar.v2.h();
                if (atomicReference.get() != null) {
                    nm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
