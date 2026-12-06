package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class bj3 implements View.OnClickListener {
    public final byte a;
    public final xl3 b;

    public bj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void onClick(View view) {
        mk3 mk3Var;
        mk3 mk3Var2;
        ArrayList arrayList;
        CharSequence charSequence;
        int i = 0;
        switch (this.a) {
            case 0:
                xl3 xl3Var = this.b;
                xl3Var.k5(true, false, true, false);
                xl3Var.Z.b(true);
                ul.f3(new vi3(xl3Var, (byte) 24), 100L);
                return;
            case 1:
                xl3 xl3Var2 = this.b;
                if (xl3Var2.H0 && (mk3Var = xl3Var2.F0) != null && !mk3Var.g()) {
                    xl3Var2.R4(true, true);
                    return;
                } else {
                    xl3Var2.l5();
                    return;
                }
            case 2:
                xl3 xl3Var3 = this.b;
                if (xl3Var3.H0 && (mk3Var2 = xl3Var3.F0) != null && !mk3Var2.g()) {
                    xl3Var3.R4(true, true);
                    return;
                } else {
                    xl3Var3.l5();
                    return;
                }
            case 3:
                xl3 xl3Var4 = this.b;
                Bundle bundle = new Bundle();
                bundle.putLong("community_id", xl3Var4.a3);
                xl3Var4.presentFragment(new dq2(bundle));
                return;
            case 4:
                xl3 xl3Var5 = this.b;
                ArrayList arrayList2 = xl3Var5.K2;
                if (xl3Var5.E2 != null && !arrayList2.isEmpty()) {
                    xl3Var5.O2 = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        arrayList3.add(fk7.a(((Long) arrayList2.get(i)).longValue(), 0L));
                        i++;
                    }
                    xl3Var5.E2.s(xl3Var5, arrayList3, xl3Var5.D1.getFieldText(), false, xl3Var5.L2, xl3Var5.M2, xl3Var5.N2, null);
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
                xl3 xl3Var6 = this.b;
                xl3Var6.A0.setIsEditing(false);
                xl3Var6.d5(false);
                return;
            case 8:
                xl3 xl3Var7 = this.b;
                xl3Var7.showDialog(new tr8((e) xl3Var7, 2, true));
                return;
            case 9:
                xl3 xl3Var8 = this.b;
                xl3Var8.getContactsController().B();
                xl3Var8.f5();
                return;
            case 10:
                this.b.E4(view);
                return;
            case 11:
                xl3 xl3Var9 = this.b;
                if (xl3Var9.y3() && (arrayList = xl3Var9.F2) != null && !arrayList.isEmpty() && xl3Var9.getParentActivity() != null) {
                    ct6 ct6Var = (ct6) xl3Var9.F2.get(0);
                    fk3 fk3Var = xl3Var9.D1;
                    if (fk3Var != null) {
                        charSequence = fk3Var.getFieldText();
                    } else {
                        charSequence = ct6Var.a;
                    }
                    ArrayList arrayList4 = xl3Var9.F2;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj = arrayList4.get(i);
                        i++;
                        ((ct6) obj).a = charSequence;
                    }
                    PhotoViewer.r0().T1(null, xl3Var9, xl3Var9.getResourceProvider());
                    PhotoViewer.r0().v7 = true;
                    PhotoViewer.r0().w7 = charSequence;
                    ArrayList arrayList5 = new ArrayList(xl3Var9.F2);
                    boolean[] zArr = new boolean[xl3Var9.F2.size()];
                    Arrays.fill(zArr, true);
                    PhotoViewer.r0().o1(arrayList5, 0, 0, false, new al3(xl3Var9, zArr), null);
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
                xl3 xl3Var10 = this.b;
                xl3Var10.showDialog((qy0) xj.l(xl3Var10.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), null, new wi3(xl3Var10, (byte) 1), new vi3(xl3Var10, (byte) 6), false, false, xl3Var10.getResourceProvider()).a);
                return;
            case 16:
                this.b.r4();
                return;
            case 17:
                this.b.s4();
                return;
            case 18:
                xl3 xl3Var11 = this.b;
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment.k0 = true;
                xl3Var11.presentFragment(premiumPreviewFragment);
                ul.f3(new vi3(xl3Var11, (byte) 20), 250L);
                return;
            case 19:
                this.b.G4();
                return;
            case 20:
                this.b.i4();
                return;
            case 21:
                xl3 xl3Var12 = this.b;
                PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, "dialogs_hint");
                premiumPreviewFragment2.k0 = true;
                xl3Var12.presentFragment(premiumPreviewFragment2);
                ul.f3(new vi3(xl3Var12, (byte) 3), 250L);
                return;
            case 22:
                xl3 xl3Var13 = this.b;
                xl3Var13.presentFragment(new d81());
                ul.f3(new vi3(xl3Var13, (byte) 1), 250L);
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
                xl3 xl3Var14 = this.b;
                q11.u(xl3Var14.getParentActivity(), xl3Var14.getMessagesController().n4.z2.f);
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
