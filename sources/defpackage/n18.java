package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tlgen.TLMethod_feed_getHiddenChannels;
import org.telegram.tlgen.TLMethod_feed_getInterestCategories;
import org.telegram.tlgen.TLMethod_feed_getSettings;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
public final class n18 extends ltc implements r28 {
    public m18 I;
    public int K;
    public final ci3 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet H = new HashSet();
    public final HashSet J = new HashSet();
    public int L = -1;

    public n18(ci3 ci3Var) {
        this.e = ci3Var;
    }

    public static ii4 l0(String str) {
        ii4 ii4Var = new ii4("settings_".concat(str), str);
        ii4Var.d = true;
        return ii4Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        l18 l18Var = new l18(this);
        l18Var.m = false;
        l18Var.C = true;
        l18Var.o(k93.h);
        l18Var.n(350L);
        zaVar.setItemAnimator(l18Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(g18.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ip7 ip7Var = (ip7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(ip7Var.a))) {
                        hashSet.add(Integer.valueOf(ip7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = g18.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(g18.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(yrc.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(yrc.v(uo6.M0(2131747849, null)));
                ii4 l0 = l0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    gi4 gi4Var = new gi4(interestCategory.title, valueOf, interestCategory.emoji);
                    gi4Var.d = interestCategory.emoji_document_id;
                    l0.i.add(gi4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        l0.j.add(valueOf);
                    }
                }
                l0.k = new j18(this, (byte) 2);
                arrayList.add(hi4.i(l0));
                arrayList.add(yrc.E(uo6.M0(2131747848, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && g18.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.I == null) {
                m18 m18Var = new m18(this, getParentActivity(), getResourceProvider());
                this.I = m18Var;
                TextView[] textViewArr = {m18Var.c, m18Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(cn.o());
                }
                this.I.setPadding(cn.M(20.0f), cn.M(15.0f), cn.M(21.0f), cn.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = w18.l(this.currentAccount);
            String H0 = onc.H0(l);
            m18 m18Var2 = this.I;
            String concat = uo6.M0(2131747842, null).concat(" ");
            if (H0 == null) {
                str = l;
            } else {
                str = H0;
            }
            m18Var2.a(concat, str, null, new tw6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(yrc.j(10, this.I));
            yrc i4 = yrc.i(2, uo6.M0(2131747843, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(yrc.G(11, cn.M(14.0f)));
        }
        if (z) {
            arrayList.add(yrc.v(uo6.M0(2131747826, null)));
            ii4 l02 = l0("languages");
            o08.o0(l02, this.currentAccount, this.J);
            l02.k = new j18(this, (byte) 3);
            arrayList.add(hi4.i(l02));
            arrayList.add(yrc.G(12, cn.M(14.0f)));
        }
        yrc i5 = yrc.i(1, uo6.M0(2131747851, null));
        i5.N(g18.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(yrc.E(uo6.M0(2131747850, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(yrc.v(uo6.M0(2131747856, null)));
            ii4 l03 = l0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ip7 ip7Var = (ip7) obj2;
                l03.i.add(new gi4(ip7Var.b, String.valueOf(ip7Var.a), null));
                if (this.H.contains(Integer.valueOf(ip7Var.a))) {
                    l03.j.add(String.valueOf(ip7Var.a));
                }
            }
            l03.k = new j18(this, (byte) 4);
            arrayList.add(hi4.i(l03));
            arrayList.add(yrc.E(uo6.M0(2131747855, null)));
        }
        if (this.K > 0) {
            String M0 = uo6.M0(2131747854, null);
            String valueOf2 = String.valueOf(this.K);
            yrc yrcVar = new yrc(43);
            yrcVar.d = 3;
            yrcVar.m = M0;
            yrcVar.n = valueOf2;
            arrayList.add(yrcVar);
            arrayList.add(yrc.E(uo6.M0(2131747852, null)));
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131747857, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        if (i == 3) {
            presentFragment(new u08(new j18(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !g18.e(i2).a;
            if (!cq7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                cq7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            g18 e = g18.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = g18.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && g18.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(g18.c(this.currentAccount));
                g18.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!cq7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                cq7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            g18 e2 = g18.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        } else {
            return;
        }
        this.f = true;
        this.a.j3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void k0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final void m0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        g18.o(this.currentAccount, hashSet2);
        this.n = true;
        k0();
    }

    public final void n0(String str) {
        if (str.equals(w18.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            whf.b(this, ki4.S, w18.l(this.currentAccount), new HashSet(hashSet), null, new j18(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        g18.o(this.currentAccount, hashSet);
        this.n = true;
        k0();
    }

    public final void o0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.H;
        if (hashSet.contains(valueOf) && hashSet.size() == 1) {
            return;
        }
        if (!hashSet.remove(Integer.valueOf(parseInt))) {
            hashSet.add(Integer.valueOf(parseInt));
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet2.add(Integer.valueOf(((ip7) obj).a));
        }
        g18.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        k0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = g18.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                ip7 ip7Var = (ip7) obj;
                if (g18.i(ip7Var)) {
                    arrayList.add(ip7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(g18.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ip7 ip7Var2 = (ip7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(ip7Var2.a))) {
                this.H.add(Integer.valueOf(ip7Var2.a));
            }
        }
        HashSet g = g18.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(g18.c(this.currentAccount));
        }
        TLMethod_feed_getHiddenChannels tLMethod_feed_getHiddenChannels = new TLMethod_feed_getHiddenChannels();
        tLMethod_feed_getHiddenChannels.offset = "";
        tLMethod_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_feed_getHiddenChannels, new RequestDelegate(this) {
            public final n18 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final n18 n18Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                n18 n18Var2 = n18Var;
                                switch (b2) {
                                    case 0:
                                        n18Var2.p0(tLObject2);
                                        return;
                                    default:
                                        n18Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                n18 n18Var2 = n18Var;
                                switch (b2) {
                                    case 0:
                                        n18Var2.p0(tLObject2);
                                        return;
                                    default:
                                        n18Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = g18.f(this.currentAccount);
        if (f != null) {
            t0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TLMethod_feed_getSettings(), new zy0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new RequestDelegate(this) {
            public final n18 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final n18 n18Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                n18 n18Var2 = n18Var;
                                switch (b2) {
                                    case 0:
                                        n18Var2.p0(tLObject2);
                                        return;
                                    default:
                                        n18Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                n18 n18Var2 = n18Var;
                                switch (b2) {
                                    case 0:
                                        n18Var2.p0(tLObject2);
                                        return;
                                    default:
                                        n18Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, v28.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        ci3 ci3Var;
        getNotificationCenter().n(this, v28.R);
        super.onFragmentDestroy();
        boolean z3 = this.x;
        HashSet hashSet = this.s;
        if (z3 && !hashSet.isEmpty() && !hashSet.equals(this.w)) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.h;
        boolean z5 = this.f;
        if (!z5 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z5 && (ci3Var = this.e) != null) {
            o08 o08Var = (o08) ci3Var.a;
            o08Var.s0 = null;
            k08[] k08VarArr = o08Var.b;
            o08Var.g2(k08VarArr[0]);
            o08Var.g2(k08VarArr[1]);
            o08Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        k18 k18Var = new k18(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
            tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setInterestCategories, new no7(i, tLMethod_feed_setInterestCategories, k18Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            g18.l(i, k18Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            g18.k(i, k18Var);
        }
        k18Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i >= 0 && i != this.K) {
            pr7 pr7Var = new pr7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            cn.h3(pr7Var, j);
        }
    }

    public final void p0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            g18 e = g18.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (t0(tL_interestCategories) && (zaVar = this.a) != null) {
                zaVar.j3.O(true);
            }
        }
    }

    public final void q0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g18.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
            }
        }
    }

    public final void r0() {
        whf.b(this, this.I.b, w18.l(this.currentAccount), null, new j18(this, (byte) 1), null);
    }

    public final void s0(String str) {
        int i = this.currentAccount;
        g18 e = g18.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        k0();
    }

    public final boolean t0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n18.t0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
