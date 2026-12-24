package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rwa implements f38 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final jxa d;

    public rwa(jxa jxaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = jxaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        jxa jxaVar = this.d;
        uo9 uo9Var = jxaVar.y1;
        hxa hxaVar = jxaVar.F1;
        a aVar = jxaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = hxaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && pq7.v1(jxaVar.a).m4.m(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            hxaVar.f = pq7.v1(jxaVar.a).m4.m(-dialog.id);
            hxaVar.d = uwc.w(pq7.v1(jxaVar.a).a2(Long.valueOf(dialog.id)));
            hxaVar.e = uwc.x(pq7.v1(jxaVar.a).a2(Long.valueOf(dialog.id)));
            if (z) {
                hxaVar.f();
            }
            if (hxaVar.f != null) {
                j38.f(jxaVar.a).n(this, j38.z5);
            }
            if (z) {
                uo9Var.setVisibility(0);
                uo9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (uwc.w(pq7.v1(jxaVar.a).a2(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(km3.t(pq7.v1(jxaVar.a).a2(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(xo6.M0(2131745222, null));
                } else if (hh2.o0(jxaVar.a, dialog.id)) {
                    int i3 = jxaVar.a;
                    aVar.setTitle(px4.i(i3, pq7.v1(i3).N0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(xo6.M0(2131745222, null));
                } else {
                    aVar.setTitle(pq7.v1(jxaVar.a).N0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(xo6.M0(2131745202, null));
                }
                jxaVar.G2 = jxaVar.F2;
                g9b g9bVar = jxaVar.v2;
                if (g9bVar != null) {
                    g9bVar.d();
                }
                int[] iArr = new int[2];
                g9b g9bVar2 = new g9b(new tt4(0.0f));
                h9b h9bVar = new h9b(1000.0f);
                yx1 yx1Var = jxaVar.Z1;
                if (yx1Var != null && yx1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                h9bVar.b(f);
                h9bVar.a(1.0f);
                g9bVar2.m = h9bVar;
                jxaVar.v2 = g9bVar2;
                g9bVar2.b(new cwa(this, this.c, iArr, (byte) 1));
                jxaVar.v2.a(new dz0(this, (byte) 12));
                jxaVar.v2.h();
                if (atomicReference.get() != null) {
                    cn.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
