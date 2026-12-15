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
    public final nm3 b;

    public rj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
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
                nm3 nm3Var = this.b;
                nm3Var.l5(true, false, true, false);
                nm3Var.Z.b(true);
                bm.g3(new mj3(nm3Var, (byte) 24), 100L);
                return;
            case 1:
                nm3 nm3Var2 = this.b;
                if (nm3Var2.H0 && (cl3Var = nm3Var2.F0) != null && !cl3Var.g()) {
                    nm3Var2.S4(true, true);
                    return;
                } else {
                    nm3Var2.m5();
                    return;
                }
            case 2:
                nm3 nm3Var3 = this.b;
                if (nm3Var3.H0 && (cl3Var2 = nm3Var3.F0) != null && !cl3Var2.g()) {
                    nm3Var3.S4(true, true);
                    return;
                } else {
                    nm3Var3.m5();
                    return;
                }
            case 3:
                nm3 nm3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", nm3Var4.a3);
                nm3Var4.presentFragment(new tq2(bundle));
                return;
            case 4:
                nm3 nm3Var5 = this.b;
                ArrayList arrayList2 = nm3Var5.K2;
                if (nm3Var5.E2 != null && !arrayList2.isEmpty()) {
                    nm3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(vl7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    nm3Var5.E2.r(nm3Var5, arrayList3, nm3Var5.D1.getFieldText(), false, nm3Var5.L2, nm3Var5.M2, nm3Var5.N2, null);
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
                nm3 nm3Var6 = this.b;
                nm3Var6.A0.setIsEditing(false);
                nm3Var6.e5(false);
                return;
            case 8:
                nm3 nm3Var7 = this.b;
                nm3Var7.showDialog(new ot8((e) nm3Var7, 2, true));
                return;
            case 9:
                nm3 nm3Var8 = this.b;
                nm3Var8.getContactsController().B();
                nm3Var8.g5();
                return;
            case 10:
                this.b.F4(view);
                return;
            case 11:
                nm3 nm3Var9 = this.b;
                if (nm3Var9.z3() && (arrayList = nm3Var9.F2) != null && !arrayList.isEmpty() && nm3Var9.getParentActivity() != null) {
                    qu6 qu6Var = (qu6) nm3Var9.F2.get(0);
                    vk3 vk3Var = nm3Var9.D1;
                    if (vk3Var != null) {
                        charSequence = vk3Var.getFieldText();
                    } else {
                        charSequence = qu6Var.a;
                    }
                    ArrayList arrayList4 = nm3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((qu6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, nm3Var9, nm3Var9.getResourceProvider());
                    PhotoViewer.r0().w7 = true;
                    PhotoViewer.r0().x7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(nm3Var9.F2);
                    boolean[] zArr = new boolean[nm3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new ql3(nm3Var9, zArr), null);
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
                this.b.i4();
                return;
            case 13:
                this.b.n4();
                return;
            case 14:
                this.b.p4();
                return;
            case 15:
                nm3 nm3Var10 = this.b;
                nm3Var10.showDialog((vy0) dk.l(nm3Var10.getParentActivity(), fi6.M0(2131751197, null), fi6.M0(2131751202, null), null, new nj3(nm3Var10, (byte) 1), new mj3(nm3Var10, (byte) 6), false, false, nm3Var10.getResourceProvider()).a);
                return;
            case 16:
                this.b.s4();
                return;
            case 17:
                this.b.t4();
                return;
            case 18:
                nm3 nm3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                nm3Var11.presentFragment(premiumPreviewFragment);
                bm.g3(new mj3(nm3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.H4();
                return;
            case 20:
                this.b.j4();
                return;
            case 21:
                nm3 nm3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                nm3Var12.presentFragment(premiumPreviewFragment2);
                bm.g3(new mj3(nm3Var12, (byte) 3), 250L);
                return;
            case 22:
                nm3 nm3Var13 = this.b;
                nm3Var13.presentFragment(new l81());
                bm.g3(new mj3(nm3Var13, (byte) 1), 250L);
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
                nm3 nm3Var14 = this.b;
                v11.u(nm3Var14.getParentActivity(), nm3Var14.getMessagesController().n4.x2.f);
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
