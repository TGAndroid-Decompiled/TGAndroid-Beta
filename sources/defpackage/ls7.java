package defpackage;

import android.content.Context;
import android.text.TextUtils;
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
public final class ls7 extends chc implements nt7 {
    public ks7 G;
    public int I;
    public final qj4 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean x;
    public final ArrayList r = new ArrayList();
    public final HashSet s = new HashSet();
    public final HashSet w = new HashSet();
    public final ArrayList y = new ArrayList();
    public final HashSet E = new HashSet();
    public final ArrayList F = new ArrayList();
    public final HashSet H = new HashSet();
    public int J = -1;

    public ls7(qj4 qj4Var) {
        this.e = qj4Var;
    }

    public static vc4 e0(String str) {
        vc4 vc4Var = new vc4("settings_".concat(str), str);
        vc4Var.d = true;
        return vc4Var;
    }

    @Override
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        String str;
        cq1.p(2131747958, null, arrayList);
        int i = 0;
        if (!this.x) {
            arrayList.add(rfc.E(pl.M(121.0f)));
        } else {
            vc4 e0 = e0("interests");
            ArrayList arrayList2 = this.r;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                String valueOf = String.valueOf(interestCategory.id);
                tc4 tc4Var = new tc4(interestCategory.title, valueOf, interestCategory.emoji);
                tc4Var.d = interestCategory.emoji_document_id;
                e0.i.add(tc4Var);
                if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                    e0.j.add(valueOf);
                }
            }
            e0.k = new hs7(this, (byte) 2);
            arrayList.add(uc4.i(e0));
        }
        arrayList.add(rfc.D(ag6.M0(2131747957, null)));
        boolean p = getUserConfig().p();
        if (p && es7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList3 = this.F;
        arrayList3.clear();
        arrayList3.addAll(lr7.Q1(this.currentAccount));
        if (p) {
            if (this.G == null) {
                ks7 ks7Var = new ks7(this, getParentActivity(), getResourceProvider());
                this.G = ks7Var;
                TextView[] textViewArr = {ks7Var.c, ks7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(pl.o());
                }
                this.G.setPadding(pl.M(20.0f), pl.M(15.0f), pl.M(21.0f), pl.M(4.0f));
                this.G.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = ts7.l(this.currentAccount);
            String G0 = dbc.G0(l);
            ks7 ks7Var2 = this.G;
            String concat = ag6.M0(2131747951, null).concat(" ");
            if (G0 == null) {
                str = l;
            } else {
                str = G0;
            }
            ks7Var2.a(concat, str, null, new is7(this, (byte) 0), false, null, null);
            this.G.updateColors();
            arrayList.add(rfc.k(this.G));
            rfc i4 = rfc.i(2, ag6.M0(2131747952, null));
            i4.M(z);
            arrayList.add(i4);
            arrayList.add(rfc.E(pl.M(14.0f)));
        }
        if (z) {
            arrayList.add(rfc.v(ag6.M0(2131747935, null)));
            vc4 e02 = e0("languages");
            lr7.h0(e02, this.currentAccount, this.H);
            e02.k = new hs7(this, (byte) 3);
            arrayList.add(uc4.i(e02));
            arrayList.add(rfc.E(pl.M(14.0f)));
        }
        rfc i5 = rfc.i(1, ag6.M0(2131747960, null));
        i5.M(es7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(rfc.D(ag6.M0(2131747959, null)));
        ArrayList arrayList4 = this.y;
        if (!arrayList4.isEmpty()) {
            arrayList.add(rfc.v(ag6.M0(2131747965, null)));
            vc4 e03 = e0("folders");
            int size2 = arrayList4.size();
            while (i < size2) {
                Object obj2 = arrayList4.get(i);
                i++;
                qg7 qg7Var = (qg7) obj2;
                e03.i.add(new tc4(qg7Var.b, String.valueOf(qg7Var.a), null));
                if (this.E.contains(Integer.valueOf(qg7Var.a))) {
                    e03.j.add(String.valueOf(qg7Var.a));
                }
            }
            e03.k = new hs7(this, (byte) 4);
            arrayList.add(uc4.i(e03));
            arrayList.add(rfc.D(ag6.M0(2131747964, null)));
        }
        if (this.I > 0) {
            String M0 = ag6.M0(2131747963, null);
            String valueOf2 = String.valueOf(this.I);
            rfc rfcVar = new rfc(43);
            rfcVar.d = 3;
            rfcVar.m = M0;
            rfcVar.n = valueOf2;
            arrayList.add(rfcVar);
            arrayList.add(rfc.D(ag6.M0(2131747961, null)));
        }
    }

    @Override
    public final CharSequence a0() {
        return ag6.M0(2131747966, null);
    }

    @Override
    public final void b0(rfc rfcVar, View view) {
        int i = rfcVar.d;
        if (i == 3) {
            presentFragment(new sr7(new hs7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !es7.e(i2).a;
            if (!kh7.s1(i2).a4.getBoolean("news_src_archive_answered", false)) {
                kh7.s1(i2).a4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            es7 e = es7.e(i2);
            e.a = z;
            e.o(i2);
            this.h = true;
        } else {
            HashSet hashSet = this.H;
            if (i == 2) {
                boolean z2 = es7.e(this.currentAccount).d;
                boolean z3 = !z2;
                if (!z2 && es7.f(this.currentAccount) == null) {
                    hashSet.clear();
                    hashSet.addAll(es7.c(this.currentAccount));
                    es7.m(this.currentAccount, hashSet);
                }
                int i3 = this.currentAccount;
                if (!kh7.s1(i3).a4.getBoolean("news_tr_answered", false)) {
                    kh7.s1(i3).a4.edit().putBoolean("news_tr_answered", true).apply();
                }
                es7 e2 = es7.e(i3);
                e2.d = z3;
                e2.o(i3);
                this.n = true;
            } else {
                if (i >= 3000) {
                    ArrayList arrayList = this.F;
                    if (i < arrayList.size() + 3000) {
                        String str = (String) arrayList.get(i - 3000);
                        if (!hashSet.remove(str)) {
                            hashSet.add(str);
                        }
                        es7.m(this.currentAccount, hashSet);
                        this.n = true;
                    }
                }
                if (i >= 2000) {
                    ArrayList arrayList2 = this.y;
                    if (i < arrayList2.size() + 2000) {
                        int i4 = ((qg7) arrayList2.get(i - 2000)).a;
                        Integer valueOf = Integer.valueOf(i4);
                        HashSet hashSet2 = this.E;
                        if (!hashSet2.contains(valueOf) || hashSet2.size() != 1) {
                            if (!hashSet2.remove(Integer.valueOf(i4))) {
                                hashSet2.add(Integer.valueOf(i4));
                            }
                            j0();
                        } else {
                            return;
                        }
                    }
                }
                if (i >= 1000) {
                    ArrayList arrayList3 = this.r;
                    if (i < arrayList3.size() + 1000) {
                        int i5 = ((TL_feed.InterestCategory) arrayList3.get(i - 1000)).id;
                        Integer valueOf2 = Integer.valueOf(i5);
                        HashSet hashSet3 = this.s;
                        if (!hashSet3.remove(valueOf2)) {
                            hashSet3.add(Integer.valueOf(i5));
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        this.f = true;
        this.a.g3.O(true);
    }

    @Override
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    public final void d0() {
        this.f = true;
        this.a.g3.O(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.R) {
            if (!this.h) {
                HashSet hashSet = this.E;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(es7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    qg7 qg7Var = (qg7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(qg7Var.a))) {
                        hashSet.add(Integer.valueOf(qg7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.H;
                hashSet3.clear();
                HashSet f = es7.f(this.currentAccount);
                if (f != null) {
                    hashSet3.addAll(f);
                } else {
                    hashSet3.addAll(es7.c(this.currentAccount));
                }
            }
            wa waVar = this.a;
            if (waVar != null) {
                waVar.g3.O(true);
            }
        }
    }

    public final void f0(HashSet hashSet) {
        HashSet hashSet2 = this.H;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        es7.m(this.currentAccount, hashSet2);
        this.n = true;
        d0();
    }

    public final void g0(String str) {
        if (str.equals(ts7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.H;
        if (equals) {
            z2f.b(this, xc4.P, ts7.l(this.currentAccount), new HashSet(hashSet), null, new hs7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        es7.m(this.currentAccount, hashSet);
        this.n = true;
        d0();
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject) {
        if (tLObject instanceof TL_feed.HiddenChannels) {
            int i = ((TL_feed.HiddenChannels) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = es7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.I) {
                this.I = i;
                wa waVar = this.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
            }
        }
    }

    public final void i0() {
        z2f.b(this, this.G.b, ts7.l(this.currentAccount), null, new hs7(this, (byte) 1), null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet.add(Integer.valueOf(((qg7) obj).a));
        }
        es7.l(this.currentAccount, hashSet, this.E);
        this.h = true;
    }

    public final void k0(String str) {
        int i = this.currentAccount;
        es7 e = es7.e(i);
        e.e = str;
        e.o(i);
        this.n = true;
        d0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = es7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList T0 = getMessagesController().T0();
            int size = T0.size();
            int i = 0;
            while (i < size) {
                Object obj = T0.get(i);
                i++;
                qg7 qg7Var = (qg7) obj;
                if (qg7Var != null && !qg7Var.d() && !qg7Var.p) {
                    arrayList.add(qg7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(es7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            qg7 qg7Var2 = (qg7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(qg7Var2.a))) {
                this.E.add(Integer.valueOf(qg7Var2.a));
            }
        }
        HashSet f = es7.f(this.currentAccount);
        HashSet hashSet2 = this.H;
        if (f != null) {
            hashSet2.addAll(f);
        } else {
            hashSet2.addAll(es7.c(this.currentAccount));
        }
        TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
        tL_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new RequestDelegate(this) {
            public final ls7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final ls7 ls7Var = this.b;
                switch (b) {
                    case 0:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                ls7 ls7Var2 = ls7Var;
                                switch (b2) {
                                    case 0:
                                        HashSet hashSet3 = ls7Var2.s;
                                        ArrayList arrayList2 = ls7Var2.r;
                                        HashSet hashSet4 = ls7Var2.w;
                                        if (tLObject2 instanceof TL_feed.TL_interestCategories) {
                                            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject2;
                                            ArrayList h = es7.h(tL_interestCategories.categories);
                                            HashSet hashSet5 = new HashSet(tL_interestCategories.selected);
                                            boolean z = false;
                                            if (h.size() == arrayList2.size()) {
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < h.size()) {
                                                        if (((TL_feed.InterestCategory) h.get(i3)).id == ((TL_feed.InterestCategory) arrayList2.get(i3)).id && TextUtils.equals(((TL_feed.InterestCategory) h.get(i3)).title, ((TL_feed.InterestCategory) arrayList2.get(i3)).title)) {
                                                            i3++;
                                                        }
                                                    } else {
                                                        z = true;
                                                    }
                                                }
                                            }
                                            boolean equals = hashSet3.equals(hashSet4);
                                            if (!z || !ls7Var2.x || (equals && !hashSet5.equals(hashSet4))) {
                                                arrayList2.clear();
                                                arrayList2.addAll(h);
                                                if (equals) {
                                                    hashSet3.clear();
                                                    hashSet3.addAll(hashSet5);
                                                }
                                                hashSet4.clear();
                                                hashSet4.addAll(hashSet5);
                                                ls7Var2.x = true;
                                                wa waVar = ls7Var2.a;
                                                if (waVar != null) {
                                                    waVar.g3.O(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ls7Var2.h0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                ls7 ls7Var2 = ls7Var;
                                switch (b2) {
                                    case 0:
                                        HashSet hashSet3 = ls7Var2.s;
                                        ArrayList arrayList2 = ls7Var2.r;
                                        HashSet hashSet4 = ls7Var2.w;
                                        if (tLObject2 instanceof TL_feed.TL_interestCategories) {
                                            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject2;
                                            ArrayList h = es7.h(tL_interestCategories.categories);
                                            HashSet hashSet5 = new HashSet(tL_interestCategories.selected);
                                            boolean z = false;
                                            if (h.size() == arrayList2.size()) {
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < h.size()) {
                                                        if (((TL_feed.InterestCategory) h.get(i3)).id == ((TL_feed.InterestCategory) arrayList2.get(i3)).id && TextUtils.equals(((TL_feed.InterestCategory) h.get(i3)).title, ((TL_feed.InterestCategory) arrayList2.get(i3)).title)) {
                                                            i3++;
                                                        }
                                                    } else {
                                                        z = true;
                                                    }
                                                }
                                            }
                                            boolean equals = hashSet3.equals(hashSet4);
                                            if (!z || !ls7Var2.x || (equals && !hashSet5.equals(hashSet4))) {
                                                arrayList2.clear();
                                                arrayList2.addAll(h);
                                                if (equals) {
                                                    hashSet3.clear();
                                                    hashSet3.addAll(hashSet5);
                                                }
                                                hashSet4.clear();
                                                hashSet4.addAll(hashSet5);
                                                ls7Var2.x = true;
                                                wa waVar = ls7Var2.a;
                                                if (waVar != null) {
                                                    waVar.g3.O(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ls7Var2.h0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TL_feed.TL_feed_getSettings(), new dx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TL_feed.TL_feed_getInterestCategories(), new RequestDelegate(this) {
            public final ls7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final ls7 ls7Var = this.b;
                switch (b) {
                    case 0:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                ls7 ls7Var2 = ls7Var;
                                switch (b2) {
                                    case 0:
                                        HashSet hashSet3 = ls7Var2.s;
                                        ArrayList arrayList2 = ls7Var2.r;
                                        HashSet hashSet4 = ls7Var2.w;
                                        if (tLObject2 instanceof TL_feed.TL_interestCategories) {
                                            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject2;
                                            ArrayList h = es7.h(tL_interestCategories.categories);
                                            HashSet hashSet5 = new HashSet(tL_interestCategories.selected);
                                            boolean z = false;
                                            if (h.size() == arrayList2.size()) {
                                                int i32 = 0;
                                                while (true) {
                                                    if (i32 < h.size()) {
                                                        if (((TL_feed.InterestCategory) h.get(i32)).id == ((TL_feed.InterestCategory) arrayList2.get(i32)).id && TextUtils.equals(((TL_feed.InterestCategory) h.get(i32)).title, ((TL_feed.InterestCategory) arrayList2.get(i32)).title)) {
                                                            i32++;
                                                        }
                                                    } else {
                                                        z = true;
                                                    }
                                                }
                                            }
                                            boolean equals = hashSet3.equals(hashSet4);
                                            if (!z || !ls7Var2.x || (equals && !hashSet5.equals(hashSet4))) {
                                                arrayList2.clear();
                                                arrayList2.addAll(h);
                                                if (equals) {
                                                    hashSet3.clear();
                                                    hashSet3.addAll(hashSet5);
                                                }
                                                hashSet4.clear();
                                                hashSet4.addAll(hashSet5);
                                                ls7Var2.x = true;
                                                wa waVar = ls7Var2.a;
                                                if (waVar != null) {
                                                    waVar.g3.O(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ls7Var2.h0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                ls7 ls7Var2 = ls7Var;
                                switch (b2) {
                                    case 0:
                                        HashSet hashSet3 = ls7Var2.s;
                                        ArrayList arrayList2 = ls7Var2.r;
                                        HashSet hashSet4 = ls7Var2.w;
                                        if (tLObject2 instanceof TL_feed.TL_interestCategories) {
                                            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject2;
                                            ArrayList h = es7.h(tL_interestCategories.categories);
                                            HashSet hashSet5 = new HashSet(tL_interestCategories.selected);
                                            boolean z = false;
                                            if (h.size() == arrayList2.size()) {
                                                int i32 = 0;
                                                while (true) {
                                                    if (i32 < h.size()) {
                                                        if (((TL_feed.InterestCategory) h.get(i32)).id == ((TL_feed.InterestCategory) arrayList2.get(i32)).id && TextUtils.equals(((TL_feed.InterestCategory) h.get(i32)).title, ((TL_feed.InterestCategory) arrayList2.get(i32)).title)) {
                                                            i32++;
                                                        }
                                                    } else {
                                                        z = true;
                                                    }
                                                }
                                            }
                                            boolean equals = hashSet3.equals(hashSet4);
                                            if (!z || !ls7Var2.x || (equals && !hashSet5.equals(hashSet4))) {
                                                arrayList2.clear();
                                                arrayList2.addAll(h);
                                                if (equals) {
                                                    hashSet3.clear();
                                                    hashSet3.addAll(hashSet5);
                                                }
                                                hashSet4.clear();
                                                hashSet4.addAll(hashSet5);
                                                ls7Var2.x = true;
                                                wa waVar = ls7Var2.a;
                                                if (waVar != null) {
                                                    waVar.g3.O(true);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ls7Var2.h0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, rt7.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        qj4 qj4Var;
        getNotificationCenter().n(this, rt7.R);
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
        if (z5 && (qj4Var = this.e) != null) {
            lr7 lr7Var = (lr7) qj4Var.b;
            lr7Var.n0 = null;
            hr7[] hr7VarArr = lr7Var.b;
            lr7Var.T1(hr7VarArr[0]);
            lr7Var.T1(hr7VarArr[1]);
            lr7Var.n0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        js7 js7Var = new js7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = new TL_feed.TL_feed_setInterestCategories();
            tL_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setInterestCategories, new p55(js7Var, (byte) 16));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            es7.j(i, js7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            es7.i(i, js7Var);
        }
        js7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.J;
        this.J = -1;
        if (i >= 0 && i != this.I) {
            yi7 yi7Var = new yi7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            pl.f3(yi7Var, j);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
