package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class ih3 implements View.OnClickListener {
    public final byte a;
    public final gk3 b;

    public ih3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void onClick(View view) {
        ui3 ui3Var;
        ui3 ui3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                gk3 gk3Var = this.b;
                gk3Var.j5(true, false, true, false);
                gk3Var.Z.b(true);
                hl.e3(new dh3(gk3Var, (byte) 24), 100L);
                return;
            case 1:
                gk3 gk3Var2 = this.b;
                if (gk3Var2.H0 && (ui3Var = gk3Var2.F0) != null && !ui3Var.g()) {
                    gk3Var2.Q4(true, true);
                    return;
                } else {
                    gk3Var2.k5();
                    return;
                }
            case 2:
                gk3 gk3Var3 = this.b;
                if (gk3Var3.H0 && (ui3Var2 = gk3Var3.F0) != null && !ui3Var2.g()) {
                    gk3Var3.Q4(true, true);
                    return;
                } else {
                    gk3Var3.k5();
                    return;
                }
            case 3:
                gk3 gk3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gk3Var4.a3);
                gk3Var4.presentFragment(new so2(bundle));
                return;
            case 4:
                gk3 gk3Var5 = this.b;
                ArrayList arrayList2 = gk3Var5.K2;
                if (gk3Var5.E2 != null && !arrayList2.isEmpty()) {
                    gk3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(th7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    gk3Var5.E2.q(gk3Var5, arrayList3, gk3Var5.D1.getFieldText(), false, gk3Var5.L2, gk3Var5.M2, gk3Var5.N2, null);
                    return;
                }
                return;
            case 5:
                this.b.z3(true);
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                gk3 gk3Var6 = this.b;
                gk3Var6.A0.setIsEditing(false);
                gk3Var6.c5(false);
                return;
            case 8:
                gk3 gk3Var7 = this.b;
                gk3Var7.showDialog(new io8((e) gk3Var7, 2, true));
                return;
            case 9:
                gk3 gk3Var8 = this.b;
                gk3Var8.getContactsController().B();
                gk3Var8.e5();
                return;
            case 10:
                this.b.D4(view);
                return;
            case 11:
                gk3 gk3Var9 = this.b;
                if (gk3Var9.y3() && (arrayList = gk3Var9.F2) != null && !arrayList.isEmpty() && gk3Var9.getParentActivity() != null) {
                    uq6 uq6Var = (uq6) gk3Var9.F2.get(0);
                    ni3 ni3Var = gk3Var9.D1;
                    if (ni3Var != null) {
                        charSequence = ni3Var.getFieldText();
                    } else {
                        charSequence = uq6Var.a;
                    }
                    ArrayList arrayList4 = gk3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((uq6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, gk3Var9, gk3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(gk3Var9.F2);
                    boolean[] zArr = new boolean[gk3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new ij3(gk3Var9, zArr), null);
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
                this.b.g4();
                return;
            case 13:
                this.b.l4();
                return;
            case 14:
                this.b.n4();
                return;
            case 15:
                gk3 gk3Var10 = this.b;
                gk3Var10.showDialog((nx0) jj.l(gk3Var10.getParentActivity(), xd6.M0(2131751195, null), xd6.M0(2131751200, null), null, new eh3(gk3Var10, (byte) 1), new dh3(gk3Var10, (byte) 6), false, false, gk3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.q4();
                return;
            case 17:
                this.b.r4();
                return;
            case 18:
                gk3 gk3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                gk3Var11.presentFragment(premiumPreviewFragment);
                hl.e3(new dh3(gk3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.h4();
                return;
            case 20:
                this.b.F4();
                return;
            case 21:
                gk3 gk3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                gk3Var12.presentFragment(premiumPreviewFragment2);
                hl.e3(new dh3(gk3Var12, (byte) 3), 250L);
                return;
            case 22:
                gk3 gk3Var13 = this.b;
                gk3Var13.presentFragment(new a71());
                hl.e3(new dh3(gk3Var13, (byte) 1), 250L);
                return;
            case 23:
                this.b.E4();
                return;
            case 24:
                this.b.u4();
                return;
            case 25:
                this.b.i4();
                return;
            case 26:
                gk3 gk3Var14 = this.b;
                n01.u(gk3Var14.getParentActivity(), gk3Var14.getMessagesController().l4.x2.f);
                return;
            case 27:
                this.b.j4();
                return;
            default:
                this.b.O3();
                return;
        }
    }
}
