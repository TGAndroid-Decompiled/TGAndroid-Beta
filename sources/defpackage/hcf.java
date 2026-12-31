package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class hcf extends mgf {
    public String e;
    public String f;
    public ArrayList r;
    public String[] h = new String[0];
    public fcf[] n = new fcf[0];
    public final u8f s = new u8f(this, (byte) 8);

    public hcf(String str) {
        this.e = str;
    }

    @Override
    public final View createView(Context context) {
        Context context2;
        boolean z;
        setHasOwnBackground(true);
        if (LocalTranslate.g()) {
            String[] l0 = ute.l0(context, this.currentAccount);
            this.h = l0;
            this.n = new fcf[l0.length];
            String i = LocalTranslate.i(paf.D0());
            int i2 = 0;
            while (true) {
                String[] strArr = this.h;
                if (i2 >= strArr.length) {
                    break;
                }
                String str = strArr[i2];
                fcf[] fcfVarArr = this.n;
                String[] u = cf6.u(str);
                if (i2 < this.h.length - 1) {
                    z = true;
                } else {
                    z = false;
                }
                Context context3 = context;
                fcf fcfVar = new fcf(context3, str, u, z, true);
                fcfVarArr[i2] = fcfVar;
                fcfVar.setChecked(str.equals(i));
                fcfVar.f0 = new gcf(this, str, (byte) 0);
                fcfVar.h0 = new mwe(this, fcfVar, (byte) 19);
                fcfVar.setOnClickListener(new kpe(this, str, (byte) 7));
                i2++;
                context = context3;
            }
            context2 = context;
            cf6.a(this.s);
            cf6.q();
        } else {
            context2 = context;
            this.r = ecf.p();
        }
        this.fragmentView = super.createView(context2);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        kgfVar.V();
        int i = 0;
        if (this.n.length > 0) {
            while (true) {
                fcf[] fcfVarArr = this.n;
                if (i >= fcfVarArr.length) {
                    break;
                }
                arrayList.add(aff.j(i + 100, fcfVarArr[i]));
                i++;
            }
        } else if (this.r != null) {
            String D0 = paf.D0();
            while (i < this.r.size()) {
                xbf xbfVar = (xbf) this.r.get(i);
                String str = xbfVar.b;
                String str2 = xbfVar.c;
                aff affVar = new aff(10);
                affVar.d = i + 100;
                affVar.m = str;
                affVar.o = str2;
                affVar.N(TextUtils.equals(xbfVar.a, D0));
                arrayList.add(affVar);
                i++;
            }
        }
        kgfVar.U();
        if (this.n.length > 0) {
            arrayList.add(aff.E(rf6.M0(2131748368, null)));
        } else {
            arrayList.add(aff.E(null));
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131743366, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        int i;
        ArrayList arrayList = this.r;
        if (arrayList != null && (i = affVar.d) >= 100 && i - 100 < arrayList.size()) {
            paf.P0(((xbf) this.r.get(affVar.d - 100)).a);
            this.a.j3.O(true);
            finishFragment();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0(String str) {
        fcf[] fcfVarArr;
        paf.P0(str);
        String i = LocalTranslate.i(paf.D0());
        for (fcf fcfVar : this.n) {
            fcfVar.setChecked(fcfVar.a.equals(i));
        }
        String[] u = cf6.u(str);
        if (cf6.b(u)) {
            this.f = null;
            finishFragment();
            return;
        }
        this.f = str;
        cf6.g(u, new li9(this, str, (byte) 27));
        for (fcf fcfVar2 : this.n) {
            fcfVar2.e();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        cf6.m.remove(this.s);
        super.onFragmentDestroy();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        int i;
        int J1;
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.e != null && this.a != null) {
            int i2 = -1;
            int i3 = 0;
            while (true) {
                String[] strArr = this.h;
                if (i3 >= strArr.length) {
                    break;
                }
                if (strArr[i3].equals(this.e)) {
                    i2 = i3;
                }
                i3++;
            }
            this.e = null;
            if (i2 >= 0 && (J1 = this.a.J1((i = i2 + 100))) >= 0) {
                if (this.a.getLayoutManager() instanceof l86) {
                    ((l86) this.a.getLayoutManager()).g1(J1, pm.M(120.0f));
                }
                pm.i3(new y9f(this, i, (byte) 2), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
