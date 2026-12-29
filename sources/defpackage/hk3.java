package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class hk3 implements View.OnClickListener {
    public final byte a;
    public final an3 b;

    public hk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void onClick(View view) {
        rl3 rl3Var;
        rl3 rl3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                an3 an3Var = this.b;
                an3Var.s5(true, false, true, false);
                an3Var.c0.b(true);
                nm.i3(new ck3(an3Var, (byte) 24), 100L);
                return;
            case 1:
                an3 an3Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", an3Var2.d3);
                an3Var2.presentFragment(new gq2(bundle));
                return;
            case 2:
                an3 an3Var3 = this.b;
                if (an3Var3.K0 && (rl3Var = an3Var3.I0) != null && !rl3Var.g()) {
                    an3Var3.Z4(true, true);
                    return;
                } else {
                    an3Var3.t5();
                    return;
                }
            case 3:
                an3 an3Var4 = this.b;
                if (an3Var4.K0 && (rl3Var2 = an3Var4.I0) != null && !rl3Var2.g()) {
                    an3Var4.Z4(true, true);
                    return;
                } else {
                    an3Var4.t5();
                    return;
                }
            case 4:
                an3 an3Var5 = this.b;
                ArrayList arrayList2 = an3Var5.N2;
                if (an3Var5.H2 != null && !arrayList2.isEmpty()) {
                    an3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(bn7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    an3Var5.H2.t(an3Var5, arrayList3, an3Var5.G1.getFieldText(), false, an3Var5.O2, an3Var5.P2, an3Var5.Q2, null);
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
                an3 an3Var6 = this.b;
                an3Var6.D0.setIsEditing(false);
                an3Var6.l5(false);
                return;
            case 8:
                an3 an3Var7 = this.b;
                an3Var7.showDialog(new dv8((e) an3Var7, 2, true));
                return;
            case 9:
                an3 an3Var8 = this.b;
                an3Var8.getContactsController().B();
                an3Var8.n5();
                return;
            case 10:
                this.b.M4(view);
                return;
            case 11:
                an3 an3Var9 = this.b;
                if (an3Var9.G3() && (arrayList = an3Var9.I2) != null && !arrayList.isEmpty() && an3Var9.getParentActivity() != null) {
                    bw6 bw6Var = (bw6) an3Var9.I2.get(0);
                    kl3 kl3Var = an3Var9.G1;
                    if (kl3Var != null) {
                        charSequence = kl3Var.getFieldText();
                    } else {
                        charSequence = bw6Var.a;
                    }
                    ArrayList arrayList4 = an3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((bw6) obj).a = charSequence;
                    }
                    PhotoViewer.s0().U1(null, an3Var9, an3Var9.getResourceProvider());
                    PhotoViewer.s0().D7 = true;
                    PhotoViewer.s0().E7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(an3Var9.I2);
                    boolean[] zArr = new boolean[an3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new em3(an3Var9, zArr), null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.i4 = true;
                    CheckBox checkBox = s0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = s0.S0;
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
                an3 an3Var10 = this.b;
                an3Var10.showDialog((dz0) qk.l(an3Var10.getParentActivity(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), null, new dk3(an3Var10, (byte) 1), new ck3(an3Var10, (byte) 6), false, false, an3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.z4();
                return;
            case 17:
                this.b.A4();
                return;
            case 18:
                an3 an3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                an3Var11.presentFragment(premiumPreviewFragment);
                nm.i3(new ck3(an3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.O4();
                return;
            case 20:
                this.b.q4();
                return;
            case 21:
                an3 an3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                an3Var12.presentFragment(premiumPreviewFragment2);
                nm.i3(new ck3(an3Var12, (byte) 3), 250L);
                return;
            case 22:
                an3 an3Var13 = this.b;
                an3Var13.presentFragment(new t81());
                nm.i3(new ck3(an3Var13, (byte) 1), 250L);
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
                an3 an3Var14 = this.b;
                f21.u(an3Var14.getParentActivity(), (String) an3Var14.getMessagesController().r4.G2.g);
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
