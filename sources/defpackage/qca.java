package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class qca extends d01 {
    public final w61 R1;
    public final pca S1;
    public final kd5 T1;
    public final tca U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final sn g2;
    public String h2;
    public jca i2;
    public int j2;
    public final bxb k2;
    public byte l2;
    public yo0 m2;
    public int n2;
    public d57 o2;
    public final oca p2;

    public qca(e eVar, long j) {
        super(eVar, false);
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = nm.M(134.0f);
        this.p2 = new oca(this, (byte) 0);
        this.v0 = 0;
        this.k2 = mk7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        i63 i63Var = i63.h;
        this.g2 = new sn(viewGroup, 0L, 350L, i63Var);
        tca tcaVar = new tca(getContext(), this.K0);
        this.U1 = tcaVar;
        tcaVar.setOnCloseClickListener(new kca(this, (byte) 7));
        tcaVar.setText(F0());
        tcaVar.setCloseImageVisible(true);
        tcaVar.f.c(false, 0.0f);
        pca pcaVar = new pca(this, getContext(), this.K0);
        this.S1 = pcaVar;
        int i = yle.b5;
        ane.h(i, this.K0, pcaVar);
        pcaVar.setOnSearchTextChange(new mca(this, (byte) 0));
        this.T1 = new kd5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(tcaVar, euh.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(pcaVar, euh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ys0 ys0Var = new ys0(getContext(), this.K0, (ch9) null);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i, this.K0, ys0Var);
        w61 w61Var = new w61(this.K0, getContext(), true);
        this.R1 = w61Var;
        w61Var.setOnClickListener(new lca(this, (byte) 1));
        ys0Var.addView(w61Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(ys0Var, euh.f(-2.0f, -1, 87, i4, 0, i4, 0));
        jca jcaVar = this.i2;
        ch9 ch9Var = this.m1;
        jcaVar.n = arrayList;
        jcaVar.f = ch9Var;
        int i5 = this.v0;
        ch9Var.setPadding(i5, 0, i5, nm.M(60.0f));
        this.m1.l(new xd7(this, (byte) 25));
        this.m1.setOnItemClickListener(new w6a(this, (byte) 4));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63Var);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new ws(this, (byte) 13));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(nbd nbdVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (nu8.B(nbdVar)) {
                String lowerCase = nm.N3(nbdVar.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !y69.s(" ", str, lowerCase)) {
                    String lowerCase2 = nm.N3(nbdVar.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || y69.s(" ", str, lowerCase2)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void C() {
        super.C();
        nm.r(this.p2);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        jca jcaVar = new jca(this.K0, getContext(), true);
        this.i2 = jcaVar;
        return jcaVar;
    }

    @Override
    public final CharSequence F0() {
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return fj6.M0(2131753243, null);
            }
            return fj6.M0(2131753558, null);
        }
        return fj6.M0(2131749369, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        pca pcaVar;
        boolean z;
        this.n2 = i;
        tca tcaVar = this.U1;
        tcaVar.setTranslationY(Math.max(i, (((tcaVar.getMeasuredHeight() - nm.m) - nm.M(40.0f)) / 2.0f) + nm.m));
        float translationY = tcaVar.getTranslationY() + tcaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((pcaVar.getMeasuredHeight() + tcaVar.getMeasuredHeight()) - nm.M(16.0f));
        int u0 = yle.u0(yle.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        if (max < nm.m) {
            z = true;
        } else {
            z = false;
        }
        sn snVar = this.g2;
        int Y1 = nm.Y1(snVar.e(z), max, 0);
        RectF rectF = nm.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, nm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - snVar.c) * nm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.S1.setText("");
            nm.r(this.p2);
            ArrayList arrayList = this.a2;
            arrayList.clear();
            arrayList.addAll(mp0.f(this.k2.id));
            e1(false, false);
            e1(true, true);
        }
    }

    public final void V0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.c2;
            hashMap.putAll((Map) pair.first);
            this.d2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new k03(this, (byte) 1));
        }
        if (this.l2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    public final void W0(int i, String str, boolean z) {
        wwb wwbVar;
        String country;
        bxb bxbVar = this.k2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                nca ncaVar = new nca(this, z, (byte) 1);
                ?? connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                ?? tLMethod = new TLMethod();
                if (fj6.D0().B != null) {
                    country = fj6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tLMethod.lang_code = country;
                connectionsManager.sendRequest(tLMethod, new fg(ncaVar, (byte) 4));
                return;
            }
            long j = bxbVar.id;
            mca mcaVar = new mca(this, (byte) 1);
            mk7 w1 = mk7.w1(t9f.w0);
            ?? connectionsManager2 = ConnectionsManager.getInstance(t9f.w0);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.q = str;
            tLMethod2.limit = 50;
            connectionsManager2.sendRequest(tLMethod2, new eg7(w1, j, mcaVar, (byte) 1));
            return;
        }
        long j2 = bxbVar.id;
        nca ncaVar2 = new nca(this, z, (byte) 0);
        mk7 w12 = mk7.w1(t9f.w0);
        ?? connectionsManager3 = ConnectionsManager.getInstance(t9f.w0);
        ?? tLMethod3 = new TLMethod();
        tLMethod3.channel = w12.j1(j2);
        if (str == null) {
            wwbVar = new wwb((byte) 3);
        } else {
            wwbVar = new TLObject();
        }
        tLMethod3.filter = wwbVar;
        if (str == null) {
            str = "";
        }
        wwbVar.q = str;
        tLMethod3.offset = 0;
        tLMethod3.limit = 50;
        connectionsManager3.sendRequest(tLMethod3, new wm(w12, ncaVar2, (byte) 2));
    }

    @Override
    public final void X(Configuration configuration) {
        d1(false, true);
    }

    public final void Y0(int i, ArrayList arrayList) {
        long j;
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(mp0.f(this.k2.id));
            }
        } else {
            arrayList2.addAll(this.b2);
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof m8c) {
                    j = -((m8c) tLObject).chat_id;
                } else {
                    j = 0;
                }
                if (tLObject instanceof i8c) {
                    j = -((i8c) tLObject).channel_id;
                }
                if (tLObject instanceof bxb) {
                    j = -((bxb) tLObject).id;
                }
                if (tLObject instanceof k2d) {
                    j = ((k2d) tLObject).id;
                }
                if (tLObject instanceof nbd) {
                    j = ((nbd) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        pca pcaVar = this.S1;
        pcaVar.setText("");
        pcaVar.d.b(false);
        pcaVar.b(false, hashSet2, new kca(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        bp0 bp0Var;
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.e2;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            nbd nbdVar = (nbd) obj;
                            if (hashSet.contains(Long.valueOf(nbdVar.default_name.hashCode()))) {
                                arrayList.add(nbdVar);
                            }
                        }
                        d57 d57Var = this.o2;
                        if (d57Var != null) {
                            ((bp0) d57Var.d).k1.E(0);
                            yp0 yp0Var = (yp0) d57Var.b;
                            ArrayList arrayList3 = yp0Var.Y1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            yp0Var.b1(false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof bxb) {
                        bxb bxbVar = (bxb) tLObject;
                        if (hashSet.contains(Long.valueOf(-bxbVar.id))) {
                            arrayList4.add(bxbVar);
                        }
                    }
                }
                d57 d57Var2 = this.o2;
                if (d57Var2 != null) {
                    ((bp0) d57Var2.d).k1.E(0);
                    yp0 yp0Var2 = (yp0) d57Var2.b;
                    ArrayList arrayList5 = yp0Var2.W1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yp0Var2.b1(!bp0Var.d, true);
                    return;
                }
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            for (TLObject tLObject2 : linkedHashMap.values()) {
                if (tLObject2 instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject2;
                    if (hashSet.contains(Long.valueOf(k2dVar.id))) {
                        arrayList6.add(k2dVar);
                    }
                }
            }
            d57 d57Var3 = this.o2;
            if (d57Var3 != null) {
                ((bp0) d57Var3.d).k1.E(0);
                yp0 yp0Var3 = (yp0) d57Var3.b;
                ArrayList arrayList7 = yp0Var3.X1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = np0.w;
                    yp0Var3.c2 = 0;
                } else {
                    int i3 = np0.w;
                    yp0Var3.c2 = 1;
                }
                yp0Var3.h2 = 0;
                yp0Var3.b1(false, true);
                yp0Var3.a1(true);
                yp0Var3.S0();
            }
        }
    }

    public final void a1(boolean z) {
        ch9 ch9Var = this.m1;
        if (z) {
            zb6 zb6Var = new zb6(getContext(), 2, 0.6f);
            zb6Var.a = 1;
            zb6Var.p = nm.M(38.0f);
            ch9Var.getLayoutManager().v0(zb6Var);
            return;
        }
        ch9Var.B0(0);
    }

    public final void b1() {
        String M0;
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = fj6.G((int) mp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = fj6.G((int) mp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = fj6.M0(2131753227, null);
        }
        d57 d57Var = this.o2;
        if (d57Var != null) {
            new v41(((bp0) d57Var.d).c, (ule) d57Var.c).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void c1(boolean z) {
        String M0;
        w61 w61Var = this.R1;
        boolean z2 = false;
        w61Var.setShowZero(false);
        byte b = this.l2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = fj6.M0(2131745475, null);
            }
        } else {
            M0 = fj6.M0(2131753244, null);
        }
        w61Var.i(M0, z, true);
        HashSet hashSet = this.Y1;
        w61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        w61Var.setEnabled(z2);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        jca jcaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = fj6.M0(2131749211, null);
            ica icaVar = new ica(9, false);
            icaVar.h = (byte) 1;
            icaVar.i = 2131231886;
            icaVar.f = M0;
            arrayList2.add(icaVar);
        }
        ica icaVar2 = new ica(10, false);
        kd5 kd5Var = this.T1;
        icaVar2.p = kd5Var;
        arrayList2.add(icaVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (nbd nbdVar : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(nbdVar, nm.N3(this.h2).toLowerCase())) {
                        i += nm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(nbdVar.default_name.hashCode()));
                        ica icaVar3 = new ica(6, true);
                        icaVar3.e = nbdVar;
                        icaVar3.j = contains;
                        arrayList4.add(icaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    ica icaVar4 = new ica(7, false);
                    icaVar4.f = upperCase;
                    arrayList2.add(icaVar4);
                    arrayList2.addAll(arrayList4);
                    i = nm.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            g8c g8cVar = (g8c) obj2;
            i += nm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(gj3.m(g8cVar)));
            ica icaVar5 = new ica(3, true);
            icaVar5.d = g8cVar;
            icaVar5.c = null;
            icaVar5.j = contains2;
            arrayList2.add(icaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ica(5, false));
            i += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i);
        ica icaVar6 = new ica(-1, false);
        icaVar6.k = max;
        arrayList2.add(icaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            kd5Var.a(fj6.M0(2131743045, null), new lca(this, (byte) 0));
        } else if (z) {
            kd5Var.setRightText(null);
        } else {
            ck ckVar = kd5Var.b;
            ckVar.c(null, false, true);
            ckVar.setOnClickListener(null);
            ckVar.setVisibility(0);
        }
        if (z2 && (jcaVar = this.i2) != null) {
            if (z) {
                jcaVar.E(arrayList, arrayList2);
            } else {
                jcaVar.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        yo0 yo0Var = this.m2;
        if (yo0Var != null) {
            yo0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i);
                if (childAt instanceof bda) {
                    int U = RecyclerView.U(childAt) - 1;
                    if (U >= 0) {
                        ArrayList arrayList = this.X1;
                        if (U < arrayList.size()) {
                            bda bdaVar = (bda) childAt;
                            bdaVar.c(((ica) arrayList.get(U)).j, z);
                            bdaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof sca) {
                    sca scaVar = (sca) childAt;
                    scaVar.c(this.Y1.contains(Long.valueOf(scaVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                c1(z);
                return;
            }
        }
    }

    public final void f1() {
        String str;
        String H;
        byte b = this.l2;
        kd5 kd5Var = this.T1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = fj6.G((int) mp0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    kd5Var.setLayerHeight(1);
                }
            } else {
                H = fj6.G((int) mp0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                kd5Var.setLayerHeight(32);
            }
        } else {
            bxb bxbVar = this.k2;
            if (qe2.V(bxbVar)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = fj6.H(',', str, Math.max(0, this.i2.F(bxbVar) - 1));
            kd5Var.setLayerHeight(32);
        }
        kd5Var.setText(H);
    }
}
