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
public final class mu7 extends vjc implements ov7 {
    public lu7 F;
    public int H;
    public final yl4 e;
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

    public mu7(yl4 yl4Var) {
        this.e = yl4Var;
    }

    public static td4 f0(String str) {
        td4 td4Var = new td4("settings_".concat(str), str);
        td4Var.d = true;
        return td4Var;
    }

    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(iic.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(iic.v(ii6.M0(2131747926, null)));
                td4 f0 = f0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    rd4 rd4Var = new rd4(interestCategory.title, valueOf, interestCategory.emoji);
                    rd4Var.d = interestCategory.emoji_document_id;
                    f0.i.add(rd4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        f0.j.add(valueOf);
                    }
                }
                f0.k = new iu7(this, (byte) 2);
                arrayList.add(sd4.i(f0));
                arrayList.add(iic.E(ii6.M0(2131747925, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && fu7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.F == null) {
                lu7 lu7Var = new lu7(this, getParentActivity(), getResourceProvider());
                this.F = lu7Var;
                TextView[] textViewArr = {lu7Var.c, lu7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(bm.o());
                }
                this.F.setPadding(bm.M(20.0f), bm.M(15.0f), bm.M(21.0f), bm.M(4.0f));
                this.F.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = tu7.l(this.currentAccount);
            String A0 = zdc.A0(zdc.F0(l, null, null, true));
            lu7 lu7Var2 = this.F;
            String concat = ii6.M0(2131747919, null).concat(" ");
            if (A0 == null) {
                str = l;
            } else {
                str = A0;
            }
            lu7Var2.a(concat, str, null, new ec7(this, (byte) 3), false, null, null);
            this.F.updateColors();
            arrayList.add(iic.j(10, this.F));
            iic i4 = iic.i(2, ii6.M0(2131747920, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(iic.G(11, bm.M(14.0f)));
        }
        if (z) {
            arrayList.add(iic.v(ii6.M0(2131747903, null)));
            td4 f02 = f0("languages");
            nt7.i0(f02, this.currentAccount, this.G);
            f02.k = new iu7(this, (byte) 3);
            arrayList.add(sd4.i(f02));
            arrayList.add(iic.G(12, bm.M(14.0f)));
        }
        iic i5 = iic.i(1, ii6.M0(2131747928, null));
        i5.N(fu7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(iic.E(ii6.M0(2131747927, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(iic.v(ii6.M0(2131747933, null)));
            td4 f03 = f0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ri7 ri7Var = (ri7) obj2;
                f03.i.add(new rd4(ri7Var.b, String.valueOf(ri7Var.a), null));
                if (this.E.contains(Integer.valueOf(ri7Var.a))) {
                    f03.j.add(String.valueOf(ri7Var.a));
                }
            }
            f03.k = new iu7(this, (byte) 4);
            arrayList.add(sd4.i(f03));
            arrayList.add(iic.E(ii6.M0(2131747932, null)));
        }
        if (this.H > 0) {
            String M0 = ii6.M0(2131747931, null);
            String valueOf2 = String.valueOf(this.H);
            iic iicVar = new iic(43);
            iicVar.d = 3;
            iicVar.m = M0;
            iicVar.n = valueOf2;
            arrayList.add(iicVar);
            arrayList.add(iic.E(ii6.M0(2131747929, null)));
        }
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131747934, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        int i = iicVar.d;
        if (i == 3) {
            presentFragment(new tt7(new iu7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !fu7.e(i2).a;
            if (!mj7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                mj7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            fu7 e = fu7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = fu7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && fu7.g(this.currentAccount) == null) {
                HashSet hashSet = this.G;
                hashSet.clear();
                hashSet.addAll(fu7.c(this.currentAccount));
                fu7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!mj7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                mj7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
            }
            fu7 e2 = fu7.e(i3);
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
        za zaVar = this.a;
        ku7 ku7Var = new ku7(this);
        ku7Var.m = false;
        ku7Var.C = true;
        ku7Var.o(f73.h);
        ku7Var.n(350L);
        zaVar.setItemAnimator(ku7Var);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(fu7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ri7 ri7Var = (ri7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(ri7Var.a))) {
                        hashSet.add(Integer.valueOf(ri7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.G;
                hashSet3.clear();
                HashSet g = fu7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(fu7.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.h3.O(true);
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
        fu7.o(this.currentAccount, hashSet2);
        this.n = true;
        e0();
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        if (str.equals(tu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.G;
        if (equals) {
            w5f.b(this, vd4.P, tu7.l(this.currentAccount), new HashSet(hashSet), null, new iu7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        fu7.o(this.currentAccount, hashSet);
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
            hashSet2.add(Integer.valueOf(((ri7) obj).a));
        }
        fu7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        e0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            fu7 e = fu7.e(i);
            e.i = true;
            e.h = tL_interestCategories;
            e.r(i);
            if (n0(tL_interestCategories) && (zaVar = this.a) != null) {
                zaVar.h3.O(true);
            }
        }
    }

    public final void k0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = fu7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.H) {
                this.H = i;
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
            }
        }
    }

    public final void l0() {
        w5f.b(this, this.F.b, tu7.l(this.currentAccount), null, new iu7(this, (byte) 1), null);
    }

    public final void m0(String str) {
        int i = this.currentAccount;
        fu7 e = fu7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        e0();
    }

    public final boolean n0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu7.n0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = fu7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                ri7 ri7Var = (ri7) obj;
                if (fu7.i(ri7Var)) {
                    arrayList.add(ri7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(fu7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ri7 ri7Var2 = (ri7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(ri7Var2.a))) {
                this.E.add(Integer.valueOf(ri7Var2.a));
            }
        }
        HashSet g = fu7.g(this.currentAccount);
        HashSet hashSet2 = this.G;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(fu7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) {
            public final mu7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final mu7 mu7Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b2) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b2) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = fu7.f(this.currentAccount);
        if (f != null) {
            n0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new nx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) {
            public final mu7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final mu7 mu7Var = this.b;
                switch (b) {
                    case 0:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b2) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        bm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                mu7 mu7Var2 = mu7Var;
                                switch (b2) {
                                    case 0:
                                        mu7Var2.j0(tLObject2);
                                        return;
                                    default:
                                        mu7Var2.k0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, sv7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        yl4 yl4Var;
        getNotificationCenter().n(this, sv7.R);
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
        if (z5 && (yl4Var = this.e) != null) {
            nt7 nt7Var = (nt7) yl4Var.b;
            nt7Var.n0 = null;
            jt7[] jt7VarArr = nt7Var.b;
            nt7Var.Z1(jt7VarArr[0]);
            nt7Var.Z1(jt7VarArr[1]);
            nt7Var.q0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        ju7 ju7Var = new ju7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new xh7(i, tL_feed_setInterestCategories, ju7Var, (byte) 12));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            fu7.l(i, ju7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            fu7.k(i, ju7Var);
        }
        ju7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.I;
        this.I = -1;
        if (i >= 0 && i != this.H) {
            ki7 ki7Var = new ki7(this, i, (byte) 5);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            bm.g3(ki7Var, j);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
