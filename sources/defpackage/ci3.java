package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class ci3 implements View.OnClickListener {
    public final byte a;
    public final yk3 b;

    public ci3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void onClick(View view) {
        nj3 nj3Var;
        nj3 nj3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                yk3 yk3Var = this.b;
                yk3Var.k5(true, false, true, false);
                yk3Var.Z.b(true);
                gl.e3(new wh3(yk3Var, (byte) 24), 100L);
                return;
            case 1:
                yk3 yk3Var2 = this.b;
                if (yk3Var2.H0 && (nj3Var = yk3Var2.F0) != null && !nj3Var.g()) {
                    yk3Var2.R4(true, true);
                    return;
                } else {
                    yk3Var2.l5();
                    return;
                }
            case 2:
                yk3 yk3Var3 = this.b;
                if (yk3Var3.H0 && (nj3Var2 = yk3Var3.F0) != null && !nj3Var2.g()) {
                    yk3Var3.R4(true, true);
                    return;
                } else {
                    yk3Var3.l5();
                    return;
                }
            case 3:
                yk3 yk3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", yk3Var4.a3);
                yk3Var4.presentFragment(new lp2(bundle));
                return;
            case 4:
                yk3 yk3Var5 = this.b;
                ArrayList arrayList2 = yk3Var5.K2;
                if (yk3Var5.E2 != null && !arrayList2.isEmpty()) {
                    yk3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(ui7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    yk3Var5.E2.q(yk3Var5, arrayList3, yk3Var5.D1.getFieldText(), false, yk3Var5.L2, yk3Var5.M2, yk3Var5.N2, null);
                    return;
                }
                return;
            case 5:
                this.b.A3(true);
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                yk3 yk3Var6 = this.b;
                yk3Var6.A0.setIsEditing(false);
                yk3Var6.d5(false);
                return;
            case 8:
                yk3 yk3Var7 = this.b;
                yk3Var7.showDialog(new op8((e) yk3Var7, 2, true));
                return;
            case 9:
                yk3 yk3Var8 = this.b;
                yk3Var8.getContactsController().B();
                yk3Var8.f5();
                return;
            case 10:
                this.b.E4(view);
                return;
            case 11:
                yk3 yk3Var9 = this.b;
                if (yk3Var9.z3() && (arrayList = yk3Var9.F2) != null && !arrayList.isEmpty() && yk3Var9.getParentActivity() != null) {
                    rr6 rr6Var = (rr6) yk3Var9.F2.get(0);
                    gj3 gj3Var = yk3Var9.D1;
                    if (gj3Var != null) {
                        charSequence = gj3Var.getFieldText();
                    } else {
                        charSequence = rr6Var.a;
                    }
                    ArrayList arrayList4 = yk3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((rr6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, yk3Var9, yk3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(yk3Var9.F2);
                    boolean[] zArr = new boolean[yk3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new bk3(yk3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.f4 = true;
                    CheckBox checkBox = r0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.P0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                this.b.h4();
                return;
            case 13:
                this.b.m4();
                return;
            case 14:
                this.b.o4();
                return;
            case 15:
                yk3 yk3Var10 = this.b;
                yk3Var10.showDialog((yx0) ij.l(yk3Var10.getParentActivity(), ue6.M0(2131751195, null), ue6.M0(2131751200, null), null, new xh3(yk3Var10, (byte) 1), new wh3(yk3Var10, (byte) 6), false, false, yk3Var10.getResourceProvider()).a);
                return;
            case 16:
                this.b.r4();
                return;
            case 17:
                this.b.s4();
                return;
            case 18:
                yk3 yk3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                yk3Var11.presentFragment(premiumPreviewFragment);
                gl.e3(new wh3(yk3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.i4();
                return;
            case 20:
                this.b.G4();
                return;
            case 21:
                yk3 yk3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                yk3Var12.presentFragment(premiumPreviewFragment2);
                gl.e3(new wh3(yk3Var12, (byte) 3), 250L);
                return;
            case 22:
                yk3 yk3Var13 = this.b;
                yk3Var13.presentFragment(new l71());
                gl.e3(new wh3(yk3Var13, (byte) 1), 250L);
                return;
            case 23:
                this.b.F4();
                return;
            case 24:
                this.b.v4();
                return;
            case 25:
                this.b.j4();
                return;
            case 26:
                yk3 yk3Var14 = this.b;
                y01.u(yk3Var14.getParentActivity(), yk3Var14.getMessagesController().l4.x2.f);
                return;
            case 27:
                this.b.k4();
                return;
            default:
                this.b.P3();
                return;
        }
    }
}
