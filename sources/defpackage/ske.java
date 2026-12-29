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
public final class ske extends i8f {
    public String h;
    public byte n;
    public boolean r;
    public String s;
    public String[] e = new String[0];
    public y3f[] f = new y3f[0];
    public final rke w = new rke(this, (byte) 1);

    public static String[] m0(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = tq3.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tq3.d(linkedHashMap, i);
        tq3.b(linkedHashMap);
        tq3.e(linkedHashMap);
        if (context != null) {
            tq3.c(linkedHashMap, context);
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
        String[] strArr = qi6.a;
        for (int i4 = 0; i4 < 82; i4++) {
            String str = strArr[i4];
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String n0() {
        String i;
        int i2;
        String E0 = h2f.E0();
        String B0 = h2f.B0(h2f.H0(E0, null, null));
        if (!LocalTranslate.g() || (i = LocalTranslate.i(E0)) == null) {
            return B0;
        }
        if (qi6.x(i) != null) {
            B0 = qi6.w(qi6.v(i), i);
        }
        if (qi6.d(qi6.u(i))) {
            long[] p = qi6.p(qi6.u(i));
            long j = p[1];
            if (j > 0) {
                i2 = Math.round((((float) p[0]) * 100.0f) / ((float) j));
            } else {
                i2 = 0;
            }
            return fj6.a0(null, null, 2131748367, B0, Integer.valueOf(i2));
        }
        long m = qi6.m(qi6.u(i));
        if (m > 0) {
            return fj6.a0(null, null, 2131748366, B0, nm.j0(m, false, false));
        }
        return B0;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        String[] m0 = m0(context, this.currentAccount);
        this.e = m0;
        this.f = new y3f[m0.length];
        int i = 0;
        while (true) {
            String[] strArr = this.e;
            if (i < strArr.length) {
                String str = strArr[i];
                y3f[] y3fVarArr = this.f;
                Context context2 = context;
                y3f y3fVar = new y3f(context2, str, qi6.s(str), true, false);
                y3fVarArr[i] = y3fVar;
                y3fVar.setChecked(true);
                y3fVar.f0 = new ow2(str, (byte) 9);
                y3fVar.setOnClickListener(new yka(y3fVar, (byte) 25));
                i++;
                context = context2;
            } else {
                o0(false);
                this.fragmentView = super.createView(context);
                this.a.z1();
                this.a.setSectionsDrawBackground(true);
                qi6.a(this.w);
                qi6.q();
                return this.fragmentView;
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        boolean z;
        String format;
        boolean z2;
        boolean z3;
        boolean g = LocalTranslate.g();
        if (LocalTranslate.h()) {
            f8fVar.V();
            arrayList.add(v6f.v(fj6.M0(2131748391, null)));
            v6f y = v6f.y(1, fj6.M0(2131744696, null));
            y.N(g);
            arrayList.add(y);
            v6f y2 = v6f.y(2, fj6.M0(2131744700, null));
            y2.N(!g);
            arrayList.add(y2);
            f8fVar.U();
            arrayList.add(v6f.E(fj6.M0(2131748390, null)));
        }
        boolean equals = "disabled".equals((String) getMessagesController().r4.b3.g);
        if (!"disabled".equals((String) getMessagesController().r4.c3.g) && (g || !getMessagesController().R3())) {
            z = true;
        } else {
            z = false;
        }
        if (!equals || z) {
            f8fVar.V();
        }
        if (!equals) {
            v6f i = v6f.i(4, fj6.M0(2131744850, null));
            i.N(getMessagesController().o4.w());
            arrayList.add(i);
        }
        if (z) {
            v6f i2 = v6f.i(5, fj6.M0(2131744849, null));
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
            f8fVar.U();
            arrayList.add(v6f.E(null));
        }
        f8fVar.V();
        String M0 = fj6.M0(2131743368, null);
        String valueOf = String.valueOf(n0());
        this.s = valueOf;
        arrayList.add(v6f.f(M0, valueOf, 3));
        if (getMessagesController().o4.w() || getMessagesController().o4.y()) {
            String M02 = fj6.M0(2131751281, null);
            HashSet k0 = zn9.k0();
            if (k0.isEmpty()) {
                format = "";
            } else if (k0.size() == 1) {
                format = h2f.B0(h2f.H0((String) k0.iterator().next(), new boolean[1], null));
            } else if (k0.size() <= 2) {
                StringBuilder sb = new StringBuilder();
                Iterator it = k0.iterator();
                while (it.hasNext()) {
                    String B0 = h2f.B0(h2f.H0((String) it.next(), new boolean[1], null));
                    if (B0 != null) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(B0);
                    }
                }
                format = sb.toString();
            } else {
                format = String.format(fj6.J0(k0.size(), "Languages"), Integer.valueOf(k0.size()));
            }
            arrayList.add(v6f.f(M02, format, 6));
        }
        f8fVar.U();
        arrayList.add(v6f.E(fj6.M0(2131743369, null)));
        this.r = qi6.c();
        if (g) {
            f8fVar.V();
            arrayList.add(v6f.u(7, fj6.M0(2131748392, null)));
            int i3 = 0;
            while (true) {
                y3f[] y3fVarArr = this.f;
                if (i3 >= y3fVarArr.length) {
                    break;
                }
                y3f y3fVar = y3fVarArr[i3];
                if (i3 >= y3fVarArr.length - 1 && !this.r) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                y3fVar.setDivider(z2);
                arrayList.add(v6f.j(i3 + 100, this.f[i3]));
                i3++;
            }
            if (this.r) {
                v6f e = v6f.e(8, fj6.M0(2131748395, null));
                e.s = true;
                arrayList.add(e);
            }
            f8fVar.U();
            arrayList.add(v6f.E(null));
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131748686, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        int i2 = ex7.F1;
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
                mk7.g1().edit().putBoolean("translate_on_device", z).apply();
                qi6.n();
                if (!z) {
                    LocalTranslate.j();
                }
                getMessagesController().o4.K();
                break;
            case 3:
                presentFragment(new a4f(null));
                return;
            case 4:
                getMessagesController().o4.R(!getMessagesController().o4.w());
                ex7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 5:
                boolean y = getMessagesController().o4.y();
                boolean z2 = !y;
                if (!y && !LocalTranslate.g() && !getUserConfig().p()) {
                    showDialog(new dv8((e) this, 13, false));
                    return;
                }
                getMessagesController().o4.Q(z2);
                ex7.f(this.currentAccount).k(i2, new Object[0]);
                break;
            case 6:
                presentFragment(new zn9());
                return;
            case 7:
            default:
                return;
            case 8:
                String[] strArr = qi6.a;
                LocalTranslate.j();
                File[] listFiles = qi6.f().listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        file.delete();
                    }
                }
                SharedPreferences.Editor edit = mk7.g1().edit();
                for (String str : mk7.g1().getAll().keySet()) {
                    if (str.startsWith("ltr_stamp_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                qi6.n();
                eu2.v(null, 2131748394, v41.b0(this), 2131624068, 36);
                for (y3f y3fVar : this.f) {
                    y3fVar.e();
                }
                break;
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ske.l0():void");
    }

    public final void o0(boolean z) {
        float f;
        HashSet hashSet = new HashSet();
        Iterator it = zn9.k0().iterator();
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
                y3f[] y3fVarArr = this.f;
                if (z) {
                    y3fVarArr[i2].animate().alpha(f).setDuration(220L).start();
                } else {
                    y3fVarArr[i2].setAlpha(f);
                }
            } else {
                return;
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        qi6.m.remove(this.w);
        super.onFragmentDestroy();
    }

    @Override
    public final void onResume() {
        f8f f8fVar;
        super.onResume();
        xa xaVar = this.a;
        if (xaVar != null && (f8fVar = xaVar.j3) != null) {
            f8fVar.O(false);
        }
        o0(true);
        nm.i3(new rke(this, (byte) 0), 300L);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            l0();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
