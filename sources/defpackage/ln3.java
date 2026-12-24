package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class ln3 implements View.OnClickListener {
    public final byte a;
    public final gq3 b;

    public ln3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void onClick(View view) {
        vo3 vo3Var;
        vo3 vo3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                gq3 gq3Var = this.b;
                gq3Var.s5(true, false, true, false);
                gq3Var.c0.b(true);
                cn.h3(new gn3(gq3Var, (byte) 24), 100L);
                return;
            case 1:
                gq3 gq3Var2 = this.b;
                if (gq3Var2.K0 && (vo3Var = gq3Var2.I0) != null && !vo3Var.g()) {
                    gq3Var2.Z4(true, true);
                    return;
                } else {
                    gq3Var2.t5();
                    return;
                }
            case 2:
                gq3 gq3Var3 = this.b;
                if (gq3Var3.K0 && (vo3Var2 = gq3Var3.I0) != null && !vo3Var2.g()) {
                    gq3Var3.Z4(true, true);
                    return;
                } else {
                    gq3Var3.t5();
                    return;
                }
            case 3:
                gq3 gq3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", gq3Var4.d3);
                gq3Var4.presentFragment(new ct2(bundle));
                return;
            case 4:
                gq3 gq3Var5 = this.b;
                ArrayList arrayList2 = gq3Var5.N2;
                if (gq3Var5.H2 != null && !arrayList2.isEmpty()) {
                    gq3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(dt7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    gq3Var5.H2.t(gq3Var5, arrayList3, gq3Var5.G1.getFieldText(), false, gq3Var5.O2, gq3Var5.P2, gq3Var5.Q2, null);
                    return;
                }
                return;
            case 5:
                this.b.H3(true);
                return;
            case 6:
                this.b.finishPreviewFragment();
                return;
            case 7:
                gq3 gq3Var6 = this.b;
                gq3Var6.D0.setIsEditing(false);
                gq3Var6.l5(false);
                return;
            case 8:
                gq3 gq3Var7 = this.b;
                gq3Var7.showDialog(new z19((e) gq3Var7, 2, true));
                return;
            case 9:
                gq3 gq3Var8 = this.b;
                gq3Var8.getContactsController().B();
                gq3Var8.n5();
                return;
            case 10:
                this.b.M4(view);
                return;
            case 11:
                gq3 gq3Var9 = this.b;
                if (gq3Var9.G3() && (arrayList = gq3Var9.I2) != null && !arrayList.isEmpty() && gq3Var9.getParentActivity() != null) {
                    a27 a27Var = (a27) gq3Var9.I2.get(0);
                    oo3 oo3Var = gq3Var9.G1;
                    if (oo3Var != null) {
                        charSequence = oo3Var.getFieldText();
                    } else {
                        charSequence = a27Var.a;
                    }
                    ArrayList arrayList4 = gq3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((a27) obj).a = charSequence;
                    }
                    PhotoViewer.r0().U1(null, gq3Var9, gq3Var9.getResourceProvider());
                    PhotoViewer.r0().z7 = true;
                    PhotoViewer.r0().A7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(gq3Var9.I2);
                    boolean[] zArr = new boolean[gq3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().p1(arrayList5, 0, 0, false, new jp3(gq3Var9, zArr), null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.i4 = true;
                    CheckBox checkBox = r0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = r0.S0;
                    if (counterView != null) {
                        counterView.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                this.b.p4();
                return;
            case 13:
                this.b.u4();
                return;
            case 14:
                this.b.w4();
                return;
            case 15:
                gq3 gq3Var10 = this.b;
                gq3Var10.showDialog((i01) el.l(gq3Var10.getParentActivity(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), null, new hn3(gq3Var10, (byte) 1), new gn3(gq3Var10, (byte) 6), false, false, gq3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.z4();
                return;
            case 17:
                this.b.A4();
                return;
            case 18:
                gq3 gq3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                gq3Var11.presentFragment(premiumPreviewFragment);
                cn.h3(new gn3(gq3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.O4();
                return;
            case 20:
                this.b.q4();
                return;
            case 21:
                gq3 gq3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                gq3Var12.presentFragment(premiumPreviewFragment2);
                cn.h3(new gn3(gq3Var12, (byte) 3), 250L);
                return;
            case 22:
                gq3 gq3Var13 = this.b;
                gq3Var13.presentFragment(new da1());
                cn.h3(new gn3(gq3Var13, (byte) 1), 250L);
                return;
            case 23:
                this.b.N4();
                return;
            case 24:
                this.b.D4();
                return;
            case 25:
                this.b.r4();
                return;
            case 26:
                gq3 gq3Var14 = this.b;
                m31.u(gq3Var14.getParentActivity(), gq3Var14.getMessagesController().r4.D2.f);
                return;
            case 27:
                this.b.s4();
                return;
            default:
                this.b.X3();
                return;
        }
    }
}
