package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class fga implements ap7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final xga d;

    public fga(xga xgaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = xgaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        xga xgaVar = this.d;
        l99 l99Var = xgaVar.z1;
        vga vgaVar = xgaVar.G1;
        a aVar = xgaVar.u2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = vgaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && ce7.s1(xgaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            vgaVar.f = ce7.s1(xgaVar.a).h4.l(-dialog.id);
            vgaVar.d = cec.w(ce7.s1(xgaVar.a).X1(Long.valueOf(dialog.id)));
            vgaVar.e = cec.x(ce7.s1(xgaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                vgaVar.f();
            }
            if (vgaVar.f != null) {
                ep7.f(xgaVar.a).n(this, ep7.t5);
            }
            if (z) {
                l99Var.setVisibility(0);
                l99Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (cec.w(ce7.s1(xgaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(fg3.t(ce7.s1(xgaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(sc6.M0(2131745389, null));
                } else if (fd2.o0(xgaVar.a, dialog.id)) {
                    int i3 = xgaVar.a;
                    aVar.setTitle(pp4.j(i3, ce7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(sc6.M0(2131745389, null));
                } else {
                    aVar.setTitle(ce7.s1(xgaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(sc6.M0(2131745369, null));
                }
                xgaVar.H2 = xgaVar.G2;
                hsa hsaVar = xgaVar.w2;
                if (hsaVar != null) {
                    hsaVar.d();
                }
                int[] iArr = new int[2];
                hsa hsaVar2 = new hsa(new tl4(0.0f));
                isa isaVar = new isa(1000.0f);
                cv1 cv1Var = xgaVar.a2;
                if (cv1Var != null && cv1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                isaVar.b(f);
                isaVar.a(1.0f);
                hsaVar2.m = isaVar;
                xgaVar.w2 = hsaVar2;
                hsaVar2.b(new qfa(this, this.c, iArr, (byte) 1));
                xgaVar.w2.a(new iw0(this, (byte) 11));
                xgaVar.w2.h();
                if (atomicReference.get() != null) {
                    gl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
