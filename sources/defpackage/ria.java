package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class ria implements kr7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final jja d;

    public ria(jja jjaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = jjaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        jja jjaVar = this.d;
        ub9 ub9Var = jjaVar.v1;
        hja hjaVar = jjaVar.C1;
        a aVar = jjaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = hjaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && fg7.s1(jjaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            hjaVar.f = fg7.s1(jjaVar.a).h4.l(-dialog.id);
            hjaVar.d = rgc.w(fg7.s1(jjaVar.a).X1(Long.valueOf(dialog.id)));
            hjaVar.e = rgc.x(fg7.s1(jjaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                hjaVar.f();
            }
            if (hjaVar.f != null) {
                or7.f(jjaVar.a).n(this, or7.t5);
            }
            if (z) {
                ub9Var.setVisibility(0);
                ub9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (rgc.w(fg7.s1(jjaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(bh3.t(fg7.s1(jjaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ue6.M0(2131745384, null));
                } else if (ae2.o0(jjaVar.a, dialog.id)) {
                    int i3 = jjaVar.a;
                    aVar.setTitle(qq4.j(i3, fg7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ue6.M0(2131745384, null));
                } else {
                    aVar.setTitle(fg7.s1(jjaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ue6.M0(2131745364, null));
                }
                jjaVar.D2 = jjaVar.C2;
                uua uuaVar = jjaVar.s2;
                if (uuaVar != null) {
                    uuaVar.d();
                }
                int[] iArr = new int[2];
                uua uuaVar2 = new uua(new vm4(0.0f));
                vua vuaVar = new vua(1000.0f);
                ov1 ov1Var = jjaVar.W1;
                if (ov1Var != null && ov1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                vuaVar.b(f);
                vuaVar.a(1.0f);
                uuaVar2.m = vuaVar;
                jjaVar.s2 = uuaVar2;
                uuaVar2.b(new bia(this, this.c, iArr, (byte) 1));
                jjaVar.s2.a(new tw0(this, (byte) 12));
                jjaVar.s2.h();
                if (atomicReference.get() != null) {
                    gl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
