package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class gm3 implements View.OnClickListener {
    public final byte a;
    public final bp3 b;

    public gm3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void onClick(View view) {
        qn3 qn3Var;
        qn3 qn3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                bp3 bp3Var = this.b;
                bp3Var.t5(true, false, true, false);
                bp3Var.c0.b(true);
                cm.g3(new bm3(bp3Var, (byte) 24), 100L);
                return;
            case 1:
                bp3 bp3Var2 = this.b;
                if (bp3Var2.K0 && (qn3Var = bp3Var2.I0) != null && !qn3Var.g()) {
                    bp3Var2.Z4(true, true);
                    return;
                } else {
                    bp3Var2.u5();
                    return;
                }
            case 2:
                bp3 bp3Var3 = this.b;
                if (bp3Var3.K0 && (qn3Var2 = bp3Var3.I0) != null && !qn3Var2.g()) {
                    bp3Var3.Z4(true, true);
                    return;
                } else {
                    bp3Var3.u5();
                    return;
                }
            case 3:
                bp3 bp3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", bp3Var4.d3);
                bp3Var4.presentFragment(new yr2(bundle));
                return;
            case 4:
                bp3 bp3Var5 = this.b;
                ArrayList arrayList2 = bp3Var5.N2;
                if (bp3Var5.H2 != null && !arrayList2.isEmpty()) {
                    bp3Var5.R2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(rr7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    bp3Var5.H2.t(bp3Var5, arrayList3, bp3Var5.G1.getFieldText(), false, bp3Var5.O2, bp3Var5.P2, bp3Var5.Q2, null);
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
                bp3 bp3Var6 = this.b;
                bp3Var6.D0.setIsEditing(false);
                bp3Var6.l5(false);
                return;
            case 8:
                bp3 bp3Var7 = this.b;
                bp3Var7.showDialog(new m09((e) bp3Var7, 2, true));
                return;
            case 9:
                bp3 bp3Var8 = this.b;
                bp3Var8.getContactsController().B();
                bp3Var8.n5();
                return;
            case 10:
                this.b.M4(view);
                return;
            case 11:
                bp3 bp3Var9 = this.b;
                if (bp3Var9.G3() && (arrayList = bp3Var9.I2) != null && !arrayList.isEmpty() && bp3Var9.getParentActivity() != null) {
                    p07 p07Var = (p07) bp3Var9.I2.get(0);
                    jn3 jn3Var = bp3Var9.G1;
                    if (jn3Var != null) {
                        charSequence = jn3Var.getFieldText();
                    } else {
                        charSequence = p07Var.a;
                    }
                    ArrayList arrayList4 = bp3Var9.I2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((p07) obj).a = charSequence;
                    }
                    PhotoViewer.q0().T1(null, bp3Var9, bp3Var9.getResourceProvider());
                    PhotoViewer.q0().z7 = true;
                    PhotoViewer.q0().A7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(bp3Var9.I2);
                    boolean[] zArr = new boolean[bp3Var9.I2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.q0().o1(arrayList5, 0, 0, false, new eo3(bp3Var9, zArr), null);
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
                bp3 bp3Var10 = this.b;
                bp3Var10.showDialog((jz0) ek.l(bp3Var10.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), null, new cm3(bp3Var10, (byte) 1), new bm3(bp3Var10, (byte) 6), false, false, bp3Var10.getResourceProvider()).b);
                return;
            case 16:
                this.b.z4();
                return;
            case 17:
                this.b.A4();
                return;
            case 18:
                bp3 bp3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.n0 = true;
                bp3Var11.presentFragment(premiumPreviewFragment);
                cm.g3(new bm3(bp3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.O4();
                return;
            case 20:
                this.b.q4();
                return;
            case 21:
                bp3 bp3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.n0 = true;
                bp3Var12.presentFragment(premiumPreviewFragment2);
                cm.g3(new bm3(bp3Var12, (byte) 3), 250L);
                return;
            case 22:
                bp3 bp3Var13 = this.b;
                bp3Var13.presentFragment(new c91());
                cm.g3(new bm3(bp3Var13, (byte) 1), 250L);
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
                bp3 bp3Var14 = this.b;
                l21.u(bp3Var14.getParentActivity(), bp3Var14.getMessagesController().q4.y2.f);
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
