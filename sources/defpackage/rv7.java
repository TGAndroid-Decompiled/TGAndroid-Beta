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
public final class rv7 extends lmc implements tw7 {
    public qv7 F;
    public int H;
    public final gm3 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet E = new HashSet();
    public final HashSet G = new HashSet();
    public int I = -1;

    public rv7(gm3 gm3Var) {
        this.e = gm3Var;
    }

    public static qd4 e0(String str) {
        qd4 qd4Var = new qd4("settings_".concat(str), str);
        qd4Var.d = true;
        return qd4Var;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(ykc.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(ykc.v(wi6.M0(2131747877, null)));
                qd4 e0 = e0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    od4 od4Var = new od4(interestCategory.title, valueOf, interestCategory.emoji);
                    od4Var.d = interestCategory.emoji_document_id;
                    e0.i.add(od4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        e0.j.add(valueOf);
                    }
                }
                e0.k = new nv7(this, (byte) 2);
                arrayList.add(pd4.i(e0));
                arrayList.add(ykc.E(wi6.M0(2131747876, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && kv7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.F == null) {
                qv7 qv7Var = new qv7(this, getParentActivity(), getResourceProvider());
                this.F = qv7Var;
                TextView[] textViewArr = {qv7Var.c, qv7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                }
                this.F.setPadding(bm.M(20.0f), bm.M(15.0f), bm.M(21.0f), bm.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = yv7.l(this.currentAccount);
            String H0 = qgc.H0(l);
            qv7 qv7Var2 = this.F;
            String concat = wi6.M0(2131747870, null).concat(" ");
            if (H0 == null) {
                str = l;
            } else {
                str = H0;
            }
            qv7Var2.a(concat, str, null, new v17(this, (byte) 4), false, null, null);
            this.F.updateColors();
            arrayList.add(ykc.j(10, this.F));
            ykc i4 = ykc.i(2, wi6.M0(2131747871, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(ykc.G(11, bm.M(14.0f)));
        }
        if (z) {
            arrayList.add(ykc.v(wi6.M0(2131747854, null)));
            qd4 e02 = e0("languages");
            su7.h0(e02, this.currentAccount, this.G);
            e02.k = new nv7(this, (byte) 3);
            arrayList.add(pd4.i(e02));
            arrayList.add(ykc.G(12, bm.M(14.0f)));
        }
        ykc i5 = ykc.i(1, wi6.M0(2131747879, null));
        i5.N(kv7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(ykc.E(wi6.M0(2131747878, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(ykc.v(wi6.M0(2131747884, null)));
            qd4 e03 = e0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                vj7 vj7Var = (vj7) obj2;
                e03.i.add(new od4(vj7Var.b, String.valueOf(vj7Var.a), null));
                if (this.E.contains(Integer.valueOf(vj7Var.a))) {
                    e03.j.add(String.valueOf(vj7Var.a));
                }
            }
            e03.k = new nv7(this, (byte) 4);
            arrayList.add(pd4.i(e03));
            arrayList.add(ykc.E(wi6.M0(2131747883, null)));
        }
        if (this.H > 0) {
            String M0 = wi6.M0(2131747882, null);
            String valueOf2 = String.valueOf(this.H);
            ykc ykcVar = new ykc(43);
            ykcVar.d = 3;
            ykcVar.m = M0;
            ykcVar.n = valueOf2;
            arrayList.add(ykcVar);
            arrayList.add(ykc.E(wi6.M0(2131747880, null)));
        }
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131747885, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        if (i == 3) {
            presentFragment(new yu7(new nv7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !kv7.e(i2).a;
            if (!pk7.u1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                pk7.u1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            kv7 e = kv7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = kv7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && kv7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(kv7.c(this.currentAccount));
                kv7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!pk7.u1(i3).a4.getBoolean("news_tr_answered", false)) {
                pk7.u1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            kv7 e2 = kv7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        } else {
            return;
        }
        this.f = true;
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        pv7 pv7Var = new pv7(this);
        pv7Var.m = false;
        pv7Var.C = true;
        pv7Var.o(a73.h);
        pv7Var.n(350L);
        zaVar.setItemAnimator(pv7Var);
        return this.fragmentView;
    }

    public final void d0() {
        this.f = true;
        this.a.g3.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(kv7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    vj7 vj7Var = (vj7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(vj7Var.a))) {
                        hashSet.add(Integer.valueOf(vj7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = kv7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(kv7.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.g3.O(true);
            }
        }
    }

    public final void f0(HashSet hashSet) {
        HashSet hashSet2 = this.G;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        kv7.o(this.currentAccount, hashSet2);
        this.n = true;
        d0();
    }

    public final void g0(String str) {
        if (str.equals(yv7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            d9f.b(this, sd4.P, yv7.l(this.currentAccount), new HashSet(hashSet), null, new nv7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        kv7.o(this.currentAccount, hashSet);
        this.n = true;
        d0();
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        int parseInt = Integer.parseInt(str);
        Integer valueOf = Integer.valueOf(parseInt);
        HashSet hashSet = this.E;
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
            hashSet2.add(Integer.valueOf(((vj7) obj).a));
        }
        kv7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        d0();
    }

    public final void i0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            kv7 e = kv7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (m0(tL_interestCategories) && (zaVar = this.a) != null) {
                zaVar.g3.O(true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = kv7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                }
            }
        }
    }

    public final void k0() {
        d9f.b(this, this.F.b, yv7.l(this.currentAccount), null, new nv7(this, (byte) 1), null);
    }

    public final void l0(String str) {
        int i = this.currentAccount;
        kv7 e = kv7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        d0();
    }

    public final boolean m0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.m0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = kv7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                vj7 vj7Var = (vj7) obj;
                if (kv7.i(vj7Var)) {
                    arrayList.add(vj7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(kv7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            vj7 vj7Var2 = (vj7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(vj7Var2.a))) {
                this.E.add(Integer.valueOf(vj7Var2.a));
            }
        }
        HashSet g = kv7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(kv7.c(this.currentAccount));
        }
        TLMethod_feed_getHiddenChannels tLMethod_feed_getHiddenChannels = new TLMethod_feed_getHiddenChannels();
        tLMethod_feed_getHiddenChannels.offset = "";
        tLMethod_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_feed_getHiddenChannels, new RequestDelegate(this) {
            public final rv7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final rv7 rv7Var = this.b;
                switch (b) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                rv7 rv7Var2 = rv7Var;
                                switch (b2) {
                                    case 0:
                                        rv7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        rv7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                rv7 rv7Var2 = rv7Var;
                                switch (b2) {
                                    case 0:
                                        rv7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        rv7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = kv7.f(this.currentAccount);
        if (f != null) {
            m0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TLMethod_feed_getSettings(), new jx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new RequestDelegate(this) {
            public final rv7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final rv7 rv7Var = this.b;
                switch (b) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                rv7 rv7Var2 = rv7Var;
                                switch (b2) {
                                    case 0:
                                        rv7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        rv7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                rv7 rv7Var2 = rv7Var;
                                switch (b2) {
                                    case 0:
                                        rv7Var2.i0(tLObject2);
                                        return;
                                    default:
                                        rv7Var2.j0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, xw7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        gm3 gm3Var;
        getNotificationCenter().n(this, xw7.R);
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
        if (z5 && (gm3Var = this.e) != null) {
            su7 su7Var = (su7) gm3Var.b;
            su7Var.p0 = null;
            ou7[] ou7VarArr = su7Var.b;
            su7Var.Z1(ou7VarArr[0]);
            su7Var.Z1(ou7VarArr[1]);
            su7Var.n0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        ov7 ov7Var = new ov7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
            tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setInterestCategories, new aj7(i, tLMethod_feed_setInterestCategories, ov7Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            kv7.l(i, ov7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            kv7.k(i, ov7Var);
        }
        ov7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i >= 0 && i != this.H) {
            cm7 cm7Var = new cm7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            bm.h3(cm7Var, j);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
