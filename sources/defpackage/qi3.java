package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class qi3 implements View.OnClickListener {
    public final byte a;
    public final jl3 b;

    public qi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void onClick(View view) {
        bk3 bk3Var;
        bk3 bk3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                jl3 jl3Var = this.b;
                jl3Var.u5(true, false, true, false);
                jl3Var.c0.b(true);
                pm.i3(new li3(jl3Var, (byte) 24), 100L);
                return;
            case 1:
                jl3 jl3Var2 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", jl3Var2.d3);
                jl3Var2.presentFragment(new ro2(bundle));
                return;
            case 2:
                jl3 jl3Var3 = this.b;
                if (jl3Var3.K0 && (bk3Var = jl3Var3.I0) != null && !bk3Var.g()) {
                    jl3Var3.Z4(true, true);
                    return;
                } else {
                    jl3Var3.v5();
                    return;
                }
            case 3:
                jl3 jl3Var4 = this.b;
                if (jl3Var4.K0 && (bk3Var2 = jl3Var4.I0) != null && !bk3Var2.g()) {
                    jl3Var4.Z4(true, true);
                    return;
                } else {
                    jl3Var4.v5();
                    return;
                }
            case 4:
                jl3 jl3Var5 = this.b;
                ArrayList arrayList2 = jl3Var5.N2;
                if (jl3Var5.H2 != null && !arrayList2.isEmpty()) {
                    jl3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(vi7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    jl3Var5.H2.t(jl3Var5, arrayList3, jl3Var5.G1.getFieldText(), false, jl3Var5.O2, jl3Var5.P2, jl3Var5.Q2, null);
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
                jl3 jl3Var6 = this.b;
                jl3Var6.D0.setIsEditing(false);
                jl3Var6.m5(false);
                return;
            case 8:
                jl3 jl3Var7 = this.b;
                jl3Var7.showDialog(new gq8((e) jl3Var7, 2, true));
                return;
            case 9:
                jl3 jl3Var8 = this.b;
                jl3Var8.getContactsController().B();
                jl3Var8.o5();
                return;
            case 10:
                this.b.M4(view);
                return;
            case 11:
                jl3 jl3Var9 = this.b;
                if (jl3Var9.G3() && (arrayList = jl3Var9.I2) != null && !arrayList.isEmpty() && jl3Var9.getParentActivity() != null) {
                    ds6 ds6Var = (ds6) jl3Var9.I2.get(0);
                    uj3 uj3Var = jl3Var9.G1;
                    if (uj3Var != null) {
                        charSequence = uj3Var.getFieldText();
                    } else {
                        charSequence = ds6Var.a;
                    }
                    ArrayList arrayList4 = jl3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((ds6) obj).a = charSequence;
                    }
                    PhotoViewer.q0().U1(null, jl3Var9, jl3Var9.getResourceProvider());
                    PhotoViewer.q0().D7 = true;
                    PhotoViewer.q0().E7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(jl3Var9.I2);
                    boolean[] zArr = new boolean[jl3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.q0().p1(arrayList5, 0, 0, false, new ok3(jl3Var9, zArr), null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.i4 = true;
                    CheckBox checkBox = q0.R0;
                    if (checkBox != null) {
                        checkBox.setVisibility(8);
                    }
                    PhotoViewer.CounterView counterView = q0.S0;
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
                jl3 jl3Var10 = this.b;
                jl3Var10.showDialog((sy0) sk.l(jl3Var10.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), null, new mi3(jl3Var10, (byte) 1), new li3(jl3Var10, (byte) 6), false, false, jl3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.z4();
                return;
            case 17:
                this.b.A4();
                return;
            case 18:
                jl3 jl3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                jl3Var11.presentFragment(premiumPreviewFragment);
                pm.i3(new li3(jl3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.O4();
                return;
            case 20:
                this.b.q4();
                return;
            case 21:
                jl3 jl3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                jl3Var12.presentFragment(premiumPreviewFragment2);
                pm.i3(new li3(jl3Var12, (byte) 3), 250L);
                return;
            case 22:
                jl3 jl3Var13 = this.b;
                jl3Var13.presentFragment(new h81());
                pm.i3(new li3(jl3Var13, (byte) 1), 250L);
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
                jl3 jl3Var14 = this.b;
                j4h.u(jl3Var14.getParentActivity(), (String) jl3Var14.getMessagesController().r4.G2.g);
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
