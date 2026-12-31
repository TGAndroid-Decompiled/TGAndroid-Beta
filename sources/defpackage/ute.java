package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class ute extends mgf {
    public String h;
    public byte n;
    public boolean r;
    public String s;
    public String[] e = new String[0];
    public fcf[] f = new fcf[0];
    public final tte w = new tte(this, (byte) 1);

    public static String[] l0(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = dp3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        dp3.d(linkedHashMap, i);
        dp3.b(linkedHashMap);
        dp3.e(linkedHashMap);
        if (context != null) {
            dp3.c(linkedHashMap, context);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.values());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String i3 = LocalTranslate.i((String) obj);
            if (i3 != null && !arrayList.contains(i3)) {
                arrayList.add(i3);
            }
        }
        String[] strArr = cf6.a;
        for (int i4 = 0; i4 < 82; i4++) {
            String str = strArr[i4];
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String m0() {
        String i;
        int i2;
        String D0 = paf.D0();
        String A0 = paf.A0(paf.H0(D0, null, null));
        if (!LocalTranslate.g() || (i = LocalTranslate.i(D0)) == null) {
            return A0;
        }
        if (cf6.x(i) != null) {
            A0 = cf6.w(cf6.v(i), i);
        }
        if (cf6.d(cf6.u(i))) {
            long[] p = cf6.p(cf6.u(i));
            long j = p[1];
            if (j > 0) {
                i2 = Math.round((((float) p[0]) * 100.0f) / ((float) j));
            } else {
                i2 = 0;
            }
            return rf6.a0(null, null, 2131748367, A0, Integer.valueOf(i2));
        }
        long m = cf6.m(cf6.u(i));
        if (m > 0) {
            return rf6.a0(null, null, 2131748366, A0, pm.j0(m, false, false));
        }
        return A0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        String[] l0 = l0(context, this.currentAccount);
        this.e = l0;
        this.f = new fcf[l0.length];
        int i = 0;
        while (true) {
            String[] strArr = this.e;
            if (i < strArr.length) {
                String str = strArr[i];
                fcf[] fcfVarArr = this.f;
                Context context2 = context;
                fcf fcfVar = new fcf(context2, str, cf6.s(str), true, false);
                fcfVarArr[i] = fcfVar;
                fcfVar.setChecked(true);
                fcfVar.f0 = new av2(str, (byte) 9);
                fcfVar.setOnClickListener(new nea(fcfVar, (byte) 25));
                i++;
                context = context2;
            } else {
                n0(false);
                this.fragmentView = super.createView(context);
                this.a.z1();
                this.a.setSectionsDrawBackground(true);
                cf6.a(this.w);
                cf6.q();
                return this.fragmentView;
            }
        }
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        String format;
        boolean z2;
        boolean z3;
        boolean g = LocalTranslate.g();
        if (LocalTranslate.h()) {
            kgfVar.V();
            arrayList.add(aff.v(rf6.M0(2131748391, null)));
            aff y = aff.y(1, rf6.M0(2131744694, null));
            y.N(g);
            arrayList.add(y);
            aff y2 = aff.y(2, rf6.M0(2131744698, null));
            y2.N(!g);
            arrayList.add(y2);
            kgfVar.U();
            arrayList.add(aff.E(rf6.M0(2131748390, null)));
        }
        boolean equals = "disabled".equals((String) getMessagesController().r4.b3.g);
        if (!"disabled".equals((String) getMessagesController().r4.c3.g) && (g || !getMessagesController().R3())) {
            z = true;
        } else {
            z = false;
        }
        if (!equals || z) {
            kgfVar.V();
        }
        if (!equals) {
            aff i = aff.i(4, rf6.M0(2131744850, null));
            i.N(getMessagesController().o4.w());
            arrayList.add(i);
        }
        if (z) {
            aff i2 = aff.i(5, rf6.M0(2131744849, null));
            i2.N(getMessagesController().o4.y());
            if (!g && !getUserConfig().p()) {
                z3 = true;
            } else {
                z3 = false;
            }
            i2.u = z3;
            arrayList.add(i2);
        }
        if (!equals || z) {
            kgfVar.U();
            arrayList.add(aff.E(null));
        }
        kgfVar.V();
        String M0 = rf6.M0(2131743366, null);
        String valueOf = String.valueOf(m0());
        this.s = valueOf;
        arrayList.add(aff.f(M0, valueOf, 3));
        if (getMessagesController().o4.w() || getMessagesController().o4.y()) {
            String M02 = rf6.M0(2131751281, null);
            HashSet j0 = mi9.j0();
            if (j0.isEmpty()) {
                format = "";
            } else if (j0.size() == 1) {
                format = paf.A0(paf.H0((String) j0.iterator().next(), new boolean[1], null));
            } else if (j0.size() <= 2) {
                StringBuilder sb = new StringBuilder();
                Iterator it = j0.iterator();
                while (it.hasNext()) {
                    String A0 = paf.A0(paf.H0((String) it.next(), new boolean[1], null));
                    if (A0 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(A0);
                    }
                }
                format = sb.toString();
            } else {
                format = String.format(rf6.J0(j0.size(), "Languages"), Integer.valueOf(j0.size()));
            }
            arrayList.add(aff.f(M02, format, 6));
        }
        kgfVar.U();
        arrayList.add(aff.E(rf6.M0(2131743367, null)));
        this.r = cf6.c();
        if (g) {
            kgfVar.V();
            arrayList.add(aff.u(7, rf6.M0(2131748392, null)));
            int i3 = 0;
            while (true) {
                fcf[] fcfVarArr = this.f;
                if (i3 >= fcfVarArr.length) {
                    break;
                }
                fcf fcfVar = fcfVarArr[i3];
                if (i3 >= fcfVarArr.length - 1 && !this.r) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                fcfVar.setDivider(z2);
                arrayList.add(aff.j(i3 + 100, this.f[i3]));
                i3++;
            }
            if (this.r) {
                aff e = aff.e(8, rf6.M0(2131748395, null));
                e.s = true;
                arrayList.add(e);
            }
            kgfVar.U();
            arrayList.add(aff.E(null));
        }
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131748686, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        int i2 = ws7.F1;
        boolean z = false;
        switch (i) {
            case 1:
            case 2:
                if (i == 1) {
                    z = true;
                }
                if (z == LocalTranslate.g()) {
                    return;
                }
                gg7.g1().edit().putBoolean("translate_on_device", z).apply();
                cf6.n();
                if (!z) {
                    LocalTranslate.j();
                }
                getMessagesController().o4.K();
                break;
            case 3:
                presentFragment(new hcf(null));
                return;
            case 4:
                getMessagesController().o4.R(!getMessagesController().o4.w());
                ws7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 5:
                boolean y = getMessagesController().o4.y();
                boolean z2 = !y;
                if (!y && !LocalTranslate.g() && !getUserConfig().p()) {
                    showDialog(new gq8((e) this, 13, false));
                    return;
                }
                getMessagesController().o4.Q(z2);
                ws7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 6:
                presentFragment(new mi9());
                return;
            case 7:
            default:
                return;
            case 8:
                String[] strArr = cf6.a;
                LocalTranslate.j();
                File[] listFiles = cf6.f().listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        file.delete();
                    }
                }
                SharedPreferences.Editor edit = gg7.g1().edit();
                for (String str : gg7.g1().getAll().keySet()) {
                    if (str.startsWith("ltr_stamp_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                cf6.n();
                os2.v(null, 2131748394, j41.b0(this), 2131624068, 36);
                for (fcf fcfVar : this.f) {
                    fcfVar.e();
                }
                break;
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ute.k0():void");
    }

    public final void n0(boolean z) {
        float f;
        HashSet hashSet = new HashSet();
        Iterator it = mi9.j0().iterator();
        while (it.hasNext()) {
            String i = LocalTranslate.i((String) it.next());
            if (i != null) {
                hashSet.add(i);
            }
        }
        for (int i2 = 0; i2 < this.f.length; i2++) {
            String[] strArr = this.e;
            if (i2 < strArr.length) {
                if (hashSet.contains(strArr[i2])) {
                    f = 0.65f;
                } else {
                    f = 1.0f;
                }
                fcf[] fcfVarArr = this.f;
                if (z) {
                    fcfVarArr[i2].animate().alpha(f).setDuration(220L).start();
                } else {
                    fcfVarArr[i2].setAlpha(f);
                }
            } else {
                return;
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        cf6.m.remove(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        kgf kgfVar;
        super.onResume();
        za zaVar = this.a;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(false);
        }
        n0(true);
        pm.i3(new tte(this, (byte) 0), 300L);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            k0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
