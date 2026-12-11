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
public final class lt7 extends thc implements nu7 {
    public kt7 F;
    public int H;
    public final fj4 e;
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

    public lt7(fj4 fj4Var) {
        this.e = fj4Var;
    }

    public static cd4 f0(String str) {
        cd4 cd4Var = new cd4("settings_".concat(str), str);
        cd4Var.d = true;
        return cd4Var;
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(ggc.F(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(ggc.v(jh6.M0(2131747942, null)));
                cd4 f0 = f0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    ad4 ad4Var = new ad4(interestCategory.title, valueOf, interestCategory.emoji);
                    ad4Var.d = interestCategory.emoji_document_id;
                    f0.i.add(ad4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        f0.j.add(valueOf);
                    }
                }
                f0.k = new ht7(this, (byte) 2);
                arrayList.add(bd4.i(f0));
                arrayList.add(ggc.D(jh6.M0(2131747941, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && et7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.F == null) {
                kt7 kt7Var = new kt7(this, getParentActivity(), getResourceProvider());
                this.F = kt7Var;
                TextView[] textViewArr = {kt7Var.c, kt7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(am.o());
                }
                this.F.setPadding(am.M(20.0f), am.M(15.0f), am.M(21.0f), am.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = tt7.l(this.currentAccount);
            String A0 = xbc.A0(xbc.F0(l, null, null, true));
            kt7 kt7Var2 = this.F;
            String concat = jh6.M0(2131747935, null).concat(" ");
            if (A0 == null) {
                str = l;
            } else {
                str = A0;
            }
            kt7Var2.a(concat, str, null, new fb7(this, (byte) 3), false, null, null);
            this.F.updateColors();
            arrayList.add(ggc.j(10, this.F));
            ggc i4 = ggc.i(2, jh6.M0(2131747936, null));
            i4.M(z);
            arrayList.add(i4);
            arrayList.add(ggc.F(11, am.M(14.0f)));
        }
        if (z) {
            arrayList.add(ggc.v(jh6.M0(2131747919, null)));
            cd4 f02 = f0("languages");
            ms7.i0(f02, this.currentAccount, this.G);
            f02.k = new ht7(this, (byte) 3);
            arrayList.add(bd4.i(f02));
            arrayList.add(ggc.F(12, am.M(14.0f)));
        }
        ggc i5 = ggc.i(1, jh6.M0(2131747944, null));
        i5.M(et7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(ggc.D(jh6.M0(2131747943, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(ggc.v(jh6.M0(2131747949, null)));
            cd4 f03 = f0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                qh7 qh7Var = (qh7) obj2;
                f03.i.add(new ad4(qh7Var.b, String.valueOf(qh7Var.a), null));
                if (this.E.contains(Integer.valueOf(qh7Var.a))) {
                    f03.j.add(String.valueOf(qh7Var.a));
                }
            }
            f03.k = new ht7(this, (byte) 4);
            arrayList.add(bd4.i(f03));
            arrayList.add(ggc.D(jh6.M0(2131747948, null)));
        }
        if (this.H > 0) {
            String M0 = jh6.M0(2131747947, null);
            String valueOf2 = String.valueOf(this.H);
            ggc ggcVar = new ggc(43);
            ggcVar.d = 3;
            ggcVar.m = M0;
            ggcVar.n = valueOf2;
            arrayList.add(ggcVar);
            arrayList.add(ggc.D(jh6.M0(2131747945, null)));
        }
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131747950, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        if (i == 3) {
            presentFragment(new ss7(new ht7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !et7.e(i2).a;
            if (!li7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                li7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            et7 e = et7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = et7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && et7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(et7.c(this.currentAccount));
                et7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!li7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                li7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            et7 e2 = et7.e(i3);
            e2.d = z3;
            e2.q(i3);
            this.n = true;
        } else {
            return;
        }
        this.f = true;
        this.a.h3.O(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        ya yaVar = this.a;
        jt7 jt7Var = new jt7(this);
        jt7Var.m = false;
        jt7Var.C = true;
        jt7Var.o(r63.h);
        jt7Var.n(350L);
        yaVar.setItemAnimator(jt7Var);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(et7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    qh7 qh7Var = (qh7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(qh7Var.a))) {
                        hashSet.add(Integer.valueOf(qh7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = et7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(et7.c(this.currentAccount));
                }
            }
            ya yaVar = this.a;
            if (yaVar != null) {
                yaVar.h3.O(true);
            }
        }
    }

    public final void e0() {
        this.f = true;
        this.a.h3.O(true);
    }

    public final void g0(HashSet hashSet) {
        HashSet hashSet2 = this.G;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        et7.o(this.currentAccount, hashSet2);
        this.n = true;
        e0();
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        if (str.equals(tt7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            p3f.b(this, ed4.P, tt7.l(this.currentAccount), new HashSet(hashSet), null, new ht7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        et7.o(this.currentAccount, hashSet);
        this.n = true;
        e0();
    }

    public final void i0(String str) {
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
            hashSet2.add(Integer.valueOf(((qh7) obj).a));
        }
        et7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        e0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        ya yaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            et7 e = et7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (n0(tL_interestCategories) && (yaVar = this.a) != null) {
                yaVar.h3.O(true);
            }
        }
    }

    public final void k0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = et7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
            }
        }
    }

    public final void l0() {
        p3f.b(this, this.F.b, tt7.l(this.currentAccount), null, new ht7(this, (byte) 1), null);
    }

    public final void m0(String str) {
        int i = this.currentAccount;
        et7 e = et7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        e0();
    }

    public final boolean n0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt7.n0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = et7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                qh7 qh7Var = (qh7) obj;
                if (et7.i(qh7Var)) {
                    arrayList.add(qh7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(et7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            qh7 qh7Var2 = (qh7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(qh7Var2.a))) {
                this.E.add(Integer.valueOf(qh7Var2.a));
            }
        }
        HashSet g = et7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(et7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) {
            public final lt7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final lt7 lt7Var = this.b;
                switch (b) {
                    case 0:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                lt7 lt7Var2 = lt7Var;
                                switch (b2) {
                                    case 0:
                                        lt7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        lt7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                lt7 lt7Var2 = lt7Var;
                                switch (b2) {
                                    case 0:
                                        lt7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        lt7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = et7.f(this.currentAccount);
        if (f != null) {
            n0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) {
            public final lt7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final lt7 lt7Var = this.b;
                switch (b) {
                    case 0:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                lt7 lt7Var2 = lt7Var;
                                switch (b2) {
                                    case 0:
                                        lt7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        lt7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                lt7 lt7Var2 = lt7Var;
                                switch (b2) {
                                    case 0:
                                        lt7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        lt7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, ru7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        fj4 fj4Var;
        getNotificationCenter().n(this, ru7.R);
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
        if (z5 && (fj4Var = this.e) != null) {
            ms7 ms7Var = (ms7) fj4Var.b;
            ms7Var.n0 = null;
            is7[] is7VarArr = ms7Var.b;
            ms7Var.a2(is7VarArr[0]);
            ms7Var.a2(is7VarArr[1]);
            ms7Var.q0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        it7 it7Var = new it7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new wg7(i, tL_feed_setInterestCategories, it7Var, (byte) 12));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            et7.l(i, it7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            et7.k(i, it7Var);
        }
        it7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i >= 0 && i != this.H) {
            jh7 jh7Var = new jh7(this, i, (byte) 5);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            am.g3(jh7Var, j);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
