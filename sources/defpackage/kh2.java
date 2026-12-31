package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class kh2 extends mgf {
    public final p39 e;
    public final long f;
    public final bif h;
    public String n;
    public woa r;
    public boolean s = false;

    public kh2(p39 p39Var, long j, bif bifVar) {
        this.e = p39Var;
        this.f = j;
        this.h = bifVar;
        jh2 jh2Var = new jh2(this, (byte) 0);
        if (p39Var.a) {
            jh2Var.run();
        } else {
            ((ArrayList) p39Var.d).add(jh2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        voa E = this.simpleActionBar.E();
        getResourceProvider();
        woa a = E.a(0, 2131232517);
        a.O();
        a.H0 = new n30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        this.r.setContentDescription(rf6.M0(2131745365, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            aff c = aff.c(1, 2131232068, rf6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(aff.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(aff.v(rf6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = (ArrayList) this.e.e;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            iqb iqbVar = (iqb) obj;
            if (iqbVar != null && !gd2.n0(iqbVar)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    String lowerCase2 = iqbVar.title.toLowerCase();
                    String N32 = pm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !dd8.t(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = iqbVar.id;
                aff affVar = new aff(11);
                affVar.x = true;
                affVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                affVar.N(z);
                arrayList.add(affVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            aff c2 = aff.c(2, 2131232104, rf6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(aff.E(null));
        woa woaVar = this.r;
        if (woaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            woaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131751154, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        bif bifVar = this.h;
        if (i == 1) {
            bifVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences g1 = gg7.g1();
            boolean z = n21.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).apply();
        } else if (affVar.a == 12) {
            finishFragment();
            bifVar.a(getMessagesController().O0(Long.valueOf(-affVar.y)));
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

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            p39 p39Var = this.e;
            p39Var.a = false;
            ((ArrayList) p39Var.d).add(new jh2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
