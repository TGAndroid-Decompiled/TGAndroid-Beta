package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class en3 implements View.OnClickListener {
    public final byte a;
    public final zp3 b;

    public en3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onClick(View view) {
        oo3 oo3Var;
        oo3 oo3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                zp3 zp3Var = this.b;
                zp3Var.s5(true, false, true, false);
                zp3Var.c0.b(true);
                an.i3(new zm3(zp3Var, (byte) 24), 100L);
                return;
            case 1:
                zp3 zp3Var2 = this.b;
                if (zp3Var2.K0 && (oo3Var = zp3Var2.I0) != null && !oo3Var.g()) {
                    zp3Var2.Z4(true, true);
                    return;
                } else {
                    zp3Var2.t5();
                    return;
                }
            case 2:
                zp3 zp3Var3 = this.b;
                if (zp3Var3.K0 && (oo3Var2 = zp3Var3.I0) != null && !oo3Var2.g()) {
                    zp3Var3.Z4(true, true);
                    return;
                } else {
                    zp3Var3.t5();
                    return;
                }
            case 3:
                zp3 zp3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", zp3Var4.d3);
                zp3Var4.presentFragment(new us2(bundle));
                return;
            case 4:
                zp3 zp3Var5 = this.b;
                ArrayList arrayList2 = zp3Var5.N2;
                if (zp3Var5.H2 != null && !arrayList2.isEmpty()) {
                    zp3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(zs7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    zp3Var5.H2.s(zp3Var5, arrayList3, zp3Var5.G1.getFieldText(), false, zp3Var5.O2, zp3Var5.P2, zp3Var5.Q2, null);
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
                zp3 zp3Var6 = this.b;
                zp3Var6.D0.setIsEditing(false);
                zp3Var6.l5(false);
                return;
            case 8:
                zp3 zp3Var7 = this.b;
                zp3Var7.showDialog(new w19((e) zp3Var7, 2, true));
                return;
            case 9:
                zp3 zp3Var8 = this.b;
                zp3Var8.getContactsController().B();
                zp3Var8.n5();
                return;
            case 10:
                this.b.M4(view);
                return;
            case 11:
                zp3 zp3Var9 = this.b;
                if (zp3Var9.G3() && (arrayList = zp3Var9.I2) != null && !arrayList.isEmpty() && zp3Var9.getParentActivity() != null) {
                    t17 t17Var = (t17) zp3Var9.I2.get(0);
                    ho3 ho3Var = zp3Var9.G1;
                    if (ho3Var != null) {
                        charSequence = ho3Var.getFieldText();
                    } else {
                        charSequence = t17Var.a;
                    }
                    ArrayList arrayList4 = zp3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((t17) obj).a = charSequence;
                    }
                    PhotoViewer.s0().U1(null, zp3Var9, zp3Var9.getResourceProvider());
                    PhotoViewer.s0().z7 = true;
                    PhotoViewer.s0().A7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(zp3Var9.I2);
                    boolean[] zArr = new boolean[zp3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.s0().p1(arrayList5, 0, 0, false, new cp3(zp3Var9, zArr), null);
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
                zp3 zp3Var10 = this.b;
                zp3Var10.showDialog((d01) dl.l(zp3Var10.getParentActivity(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), null, new an3(zp3Var10, (byte) 1), new zm3(zp3Var10, (byte) 6), false, false, zp3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.z4();
                return;
            case 17:
                this.b.A4();
                return;
            case 18:
                zp3 zp3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                zp3Var11.presentFragment(premiumPreviewFragment);
                an.i3(new zm3(zp3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.O4();
                return;
            case 20:
                this.b.q4();
                return;
            case 21:
                zp3 zp3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                zp3Var12.presentFragment(premiumPreviewFragment2);
                an.i3(new zm3(zp3Var12, (byte) 3), 250L);
                return;
            case 22:
                zp3 zp3Var13 = this.b;
                zp3Var13.presentFragment(new x91());
                an.i3(new zm3(zp3Var13, (byte) 1), 250L);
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
                zp3 zp3Var14 = this.b;
                g31.u(zp3Var14.getParentActivity(), zp3Var14.getMessagesController().r4.F2.f);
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
