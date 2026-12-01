package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class nia implements gr7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final fja d;

    public nia(fja fjaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = fjaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        fja fjaVar = this.d;
        qb9 qb9Var = fjaVar.v1;
        dja djaVar = fjaVar.C1;
        a aVar = fjaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = djaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && fg7.s1(fjaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            djaVar.f = fg7.s1(fjaVar.a).h4.l(-dialog.id);
            djaVar.d = lgc.w(fg7.s1(fjaVar.a).X1(Long.valueOf(dialog.id)));
            djaVar.e = lgc.x(fg7.s1(fjaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                djaVar.f();
            }
            if (djaVar.f != null) {
                kr7.f(fjaVar.a).n(this, kr7.t5);
            }
            if (z) {
                qb9Var.setVisibility(0);
                qb9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (lgc.w(fg7.s1(fjaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(bh3.t(fg7.s1(fjaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ue6.M0(2131745389, null));
                } else if (ae2.o0(fjaVar.a, dialog.id)) {
                    int i3 = fjaVar.a;
                    aVar.setTitle(qq4.j(i3, fg7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ue6.M0(2131745389, null));
                } else {
                    aVar.setTitle(fg7.s1(fjaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ue6.M0(2131745369, null));
                }
                fjaVar.D2 = fjaVar.C2;
                qua quaVar = fjaVar.s2;
                if (quaVar != null) {
                    quaVar.d();
                }
                int[] iArr = new int[2];
                qua quaVar2 = new qua(new vm4(0.0f));
                rua ruaVar = new rua(1000.0f);
                ov1 ov1Var = fjaVar.W1;
                if (ov1Var != null && ov1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                ruaVar.b(f);
                ruaVar.a(1.0f);
                quaVar2.m = ruaVar;
                fjaVar.s2 = quaVar2;
                quaVar2.b(new xha(this, this.c, iArr, (byte) 1));
                fjaVar.s2.a(new tw0(this, (byte) 12));
                fjaVar.s2.h();
                if (atomicReference.get() != null) {
                    gl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
