package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class lha implements hq7 {
    public final TLRPC.Dialog a;
    public final AtomicReference b;
    public final View c;
    public final dia d;

    public lha(dia diaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = diaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        float f;
        dia diaVar = this.d;
        ra9 ra9Var = diaVar.z1;
        bia biaVar = diaVar.G1;
        a aVar = diaVar.u2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = biaVar.f;
            AtomicReference atomicReference = this.b;
            if ((arrayList == null && ef7.s1(diaVar.a).h4.l(-dialog.id) != null) || atomicReference.get() == null) {
                z = true;
            } else {
                z = false;
            }
            biaVar.f = ef7.s1(diaVar.a).h4.l(-dialog.id);
            biaVar.d = jfc.w(ef7.s1(diaVar.a).X1(Long.valueOf(dialog.id)));
            biaVar.e = jfc.x(ef7.s1(diaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                biaVar.f();
            }
            if (biaVar.f != null) {
                lq7.f(diaVar.a).n(this, lq7.t5);
            }
            if (z) {
                ra9Var.setVisibility(0);
                ra9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (jfc.w(ef7.s1(diaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(ig3.t(ef7.s1(diaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(xd6.M0(2131745389, null));
                } else if (gd2.o0(diaVar.a, dialog.id)) {
                    int i3 = diaVar.a;
                    aVar.setTitle(up4.j(i3, ef7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(xd6.M0(2131745389, null));
                } else {
                    aVar.setTitle(ef7.s1(diaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(xd6.M0(2131745369, null));
                }
                diaVar.H2 = diaVar.G2;
                pta ptaVar = diaVar.w2;
                if (ptaVar != null) {
                    ptaVar.d();
                }
                int[] iArr = new int[2];
                pta ptaVar2 = new pta(new yl4(0.0f));
                qta qtaVar = new qta(1000.0f);
                cv1 cv1Var = diaVar.a2;
                if (cv1Var != null && cv1Var.b) {
                    f = 10.0f;
                } else {
                    f = 800.0f;
                }
                qtaVar.b(f);
                qtaVar.a(1.0f);
                ptaVar2.m = qtaVar;
                diaVar.w2 = ptaVar2;
                ptaVar2.b(new wga(this, this.c, iArr, (byte) 1));
                diaVar.w2.a(new iw0(this, (byte) 11));
                diaVar.w2.h();
                if (atomicReference.get() != null) {
                    hl.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
