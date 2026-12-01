package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class qia implements jr7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final ija d;

    public qia(ija ijaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = ijaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        ija ijaVar = this.d;
        tb9 tb9Var = ijaVar.v1;
        gja gjaVar = ijaVar.C1;
        a aVar = ijaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = gjaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && fg7.s1(ijaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            gjaVar.f = fg7.s1(ijaVar.a).h4.l(-dialog.id);
            gjaVar.d = ogc.w(fg7.s1(ijaVar.a).X1(Long.valueOf(dialog.id)));
            gjaVar.e = ogc.x(fg7.s1(ijaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                gjaVar.f();
            }
            if (gjaVar.f != null) {
                nr7.f(ijaVar.a).n(this, nr7.t5);
            }
            if (z) {
                tb9Var.setVisibility(0);
                tb9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (ogc.w(fg7.s1(ijaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(bh3.t(fg7.s1(ijaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(ve6.M0(2131745389, null));
                } else if (ae2.o0(ijaVar.a, dialog.id)) {
                    int i3 = ijaVar.a;
                    aVar.setTitle(rq4.j(i3, fg7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(ve6.M0(2131745389, null));
                } else {
                    aVar.setTitle(fg7.s1(ijaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(ve6.M0(2131745369, null));
                }
                ijaVar.D2 = ijaVar.C2;
                tua tuaVar = ijaVar.s2;
                if (tuaVar != null) {
                    tuaVar.d();
                }
                int[] iArr = new int[2];
                tua tuaVar2 = new tua(new wm4(0.0f));
                uua uuaVar = new uua(1000.0f);
                ov1 ov1Var = ijaVar.W1;
                if (ov1Var != null && ov1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                uuaVar.b(f);
                uuaVar.a(1.0f);
                tuaVar2.m = uuaVar;
                ijaVar.s2 = tuaVar2;
                tuaVar2.b(new aia(this, this.c, iArr, (byte) 1));
                ijaVar.s2.a(new tw0(this, (byte) 12));
                ijaVar.s2.h();
                if (atomicReference.get() != null) {
                    gl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
