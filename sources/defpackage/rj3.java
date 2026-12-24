package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class rj3 implements View.OnClickListener {
    public final byte a;
    public final om3 b;

    public rj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void onClick(View view) {
        cl3 cl3Var;
        cl3 cl3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                om3 om3Var = this.b;
                om3Var.l5(true, false, true, false);
                om3Var.Z.b(true);
                bm.h3(new mj3(om3Var, (byte) 24), 100L);
                return;
            case 1:
                om3 om3Var2 = this.b;
                if (om3Var2.H0 && (cl3Var = om3Var2.F0) != null && !cl3Var.g()) {
                    om3Var2.S4(true, true);
                    return;
                } else {
                    om3Var2.m5();
                    return;
                }
            case 2:
                om3 om3Var3 = this.b;
                if (om3Var3.H0 && (cl3Var2 = om3Var3.F0) != null && !cl3Var2.g()) {
                    om3Var3.S4(true, true);
                    return;
                } else {
                    om3Var3.m5();
                    return;
                }
            case 3:
                om3 om3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", om3Var4.a3);
                om3Var4.presentFragment(new rq2(bundle));
                return;
            case 4:
                om3 om3Var5 = this.b;
                ArrayList arrayList2 = om3Var5.K2;
                if (om3Var5.E2 != null && !arrayList2.isEmpty()) {
                    om3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(dn7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    om3Var5.E2.r(om3Var5, arrayList3, om3Var5.D1.getFieldText(), false, om3Var5.L2, om3Var5.M2, om3Var5.N2, null);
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
                om3 om3Var6 = this.b;
                om3Var6.A0.setIsEditing(false);
                om3Var6.e5(false);
                return;
            case 8:
                om3 om3Var7 = this.b;
                om3Var7.showDialog(new lv8((e) om3Var7, 2, true));
                return;
            case 9:
                om3 om3Var8 = this.b;
                om3Var8.getContactsController().B();
                om3Var8.g5();
                return;
            case 10:
                this.b.F4(view);
                return;
            case 11:
                om3 om3Var9 = this.b;
                if (om3Var9.z3() && (arrayList = om3Var9.F2) != null && !arrayList.isEmpty() && om3Var9.getParentActivity() != null) {
                    xv6 xv6Var = (xv6) om3Var9.F2.get(0);
                    vk3 vk3Var = om3Var9.D1;
                    if (vk3Var != null) {
                        charSequence = vk3Var.getFieldText();
                    } else {
                        charSequence = xv6Var.a;
                    }
                    ArrayList arrayList4 = om3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((xv6) obj).a = charSequence;
                    }
                    PhotoViewer.s0().U1(null, om3Var9, om3Var9.getResourceProvider());
                    PhotoViewer.s0().w7 = true;
                    PhotoViewer.s0().x7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(om3Var9.F2);
                    boolean[] zArr = new boolean[om3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new ql3(om3Var9, zArr), null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.f4 = true;
                    CheckBox checkBox = s0.O0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = s0.P0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                this.b.i4();
                return;
            case 13:
                this.b.n4();
                return;
            case 14:
                this.b.p4();
                return;
            case 15:
                om3 om3Var10 = this.b;
                om3Var10.showDialog((ry0) dk.l(om3Var10.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), null, new nj3(om3Var10, (byte) 1), new mj3(om3Var10, (byte) 6), false, false, om3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.s4();
                return;
            case 17:
                this.b.t4();
                return;
            case 18:
                om3 om3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                om3Var11.presentFragment(premiumPreviewFragment);
                bm.h3(new mj3(om3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.H4();
                return;
            case 20:
                this.b.j4();
                return;
            case 21:
                om3 om3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                om3Var12.presentFragment(premiumPreviewFragment2);
                bm.h3(new mj3(om3Var12, (byte) 3), 250L);
                return;
            case 22:
                om3 om3Var13 = this.b;
                om3Var13.presentFragment(new i81());
                bm.h3(new mj3(om3Var13, (byte) 1), 250L);
                return;
            case 23:
                this.b.G4();
                return;
            case 24:
                this.b.w4();
                return;
            case 25:
                this.b.k4();
                return;
            case 26:
                om3 om3Var14 = this.b;
                s11.u(om3Var14.getParentActivity(), om3Var14.getMessagesController().n4.D2.f);
                return;
            case 27:
                this.b.l4();
                return;
            default:
                this.b.Q3();
                return;
        }
    }
}
