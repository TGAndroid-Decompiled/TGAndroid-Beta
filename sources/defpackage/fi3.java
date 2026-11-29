package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class fi3 implements View.OnClickListener {
    public final byte a;
    public final bl3 b;

    public fi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void onClick(View view) {
        pj3 pj3Var;
        pj3 pj3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                bl3 bl3Var = this.b;
                bl3Var.k5(true, false, true, false);
                bl3Var.Z.b(true);
                hm.d3(new ai3(bl3Var, (byte) 24), 100L);
                return;
            case 1:
                bl3 bl3Var2 = this.b;
                if (bl3Var2.H0 && (pj3Var = bl3Var2.F0) != null && !pj3Var.g()) {
                    bl3Var2.R4(true, true);
                    return;
                } else {
                    bl3Var2.l5();
                    return;
                }
            case 2:
                bl3 bl3Var3 = this.b;
                if (bl3Var3.H0 && (pj3Var2 = bl3Var3.F0) != null && !pj3Var2.g()) {
                    bl3Var3.R4(true, true);
                    return;
                } else {
                    bl3Var3.l5();
                    return;
                }
            case 3:
                bl3 bl3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bl3Var4.a3);
                bl3Var4.presentFragment(new op2(bundle));
                return;
            case 4:
                bl3 bl3Var5 = this.b;
                ArrayList arrayList2 = bl3Var5.K2;
                if (bl3Var5.E2 != null && !arrayList2.isEmpty()) {
                    bl3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(mh7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    bl3Var5.E2.q(bl3Var5, arrayList3, bl3Var5.D1.getFieldText(), false, bl3Var5.L2, bl3Var5.M2, bl3Var5.N2, null);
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
                bl3 bl3Var6 = this.b;
                bl3Var6.A0.setIsEditing(false);
                bl3Var6.d5(false);
                return;
            case 8:
                bl3 bl3Var7 = this.b;
                bl3Var7.showDialog(new jn8((e) bl3Var7, 2, true));
                return;
            case 9:
                bl3 bl3Var8 = this.b;
                bl3Var8.getContactsController().B();
                bl3Var8.f5();
                return;
            case 10:
                this.b.E4(view);
                return;
            case 11:
                bl3 bl3Var9 = this.b;
                if (bl3Var9.z3() && (arrayList = bl3Var9.F2) != null && !arrayList.isEmpty() && bl3Var9.getParentActivity() != null) {
                    lq6 lq6Var = (lq6) bl3Var9.F2.get(0);
                    ij3 ij3Var = bl3Var9.D1;
                    if (ij3Var != null) {
                        charSequence = ij3Var.getFieldText();
                    } else {
                        charSequence = lq6Var.a;
                    }
                    ArrayList arrayList4 = bl3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((lq6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, bl3Var9, bl3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(bl3Var9.F2);
                    boolean[] zArr = new boolean[bl3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new dk3(bl3Var9, zArr), null);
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
                bl3 bl3Var10 = this.b;
                bl3Var10.showDialog((my0) jk.l(bl3Var10.getParentActivity(), nd6.M0(2131751171, null), nd6.M0(2131751176, null), null, new bi3(bl3Var10, (byte) 1), new ai3(bl3Var10, (byte) 6), false, false, bl3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.r4();
                return;
            case 17:
                this.b.s4();
                return;
            case 18:
                bl3 bl3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                bl3Var11.presentFragment(premiumPreviewFragment);
                hm.d3(new ai3(bl3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.i4();
                return;
            case 20:
                this.b.G4();
                return;
            case 21:
                bl3 bl3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                bl3Var12.presentFragment(premiumPreviewFragment2);
                hm.d3(new ai3(bl3Var12, (byte) 3), 250L);
                return;
            case 22:
                bl3 bl3Var13 = this.b;
                bl3Var13.presentFragment(new z71());
                hm.d3(new ai3(bl3Var13, (byte) 1), 250L);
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
                bl3 bl3Var14 = this.b;
                m11.u(bl3Var14.getParentActivity(), bl3Var14.getMessagesController().m4.w2.f);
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
