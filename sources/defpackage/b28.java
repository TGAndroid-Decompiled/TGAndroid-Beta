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
public final class b28 extends uuc implements f38 {
    public a28 I;
    public int K;
    public final ei3 e;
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

    public b28(ei3 ei3Var) {
        this.e = ei3Var;
    }

    public static ki4 l0(String str) {
        ki4 ki4Var = new ki4("settings_".concat(str), str);
        ki4Var.d = true;
        return ki4Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        z18 z18Var = new z18(this);
        z18Var.m = false;
        z18Var.C = true;
        z18Var.o(m93.h);
        z18Var.n(350L);
        zaVar.setItemAnimator(z18Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(u18.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    vp7 vp7Var = (vp7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(vp7Var.a))) {
                        hashSet.add(Integer.valueOf(vp7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = u18.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(u18.c(this.currentAccount));
                }
            }
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        }
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(htc.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(htc.v(xo6.M0(2131747846, null)));
                ki4 l0 = l0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_feed.InterestCategory interestCategory = (TL_feed.InterestCategory) obj;
                    String valueOf = String.valueOf(interestCategory.id);
                    ii4 ii4Var = new ii4(interestCategory.title, valueOf, interestCategory.emoji);
                    ii4Var.d = interestCategory.emoji_document_id;
                    l0.i.add(ii4Var);
                    if (this.s.contains(Integer.valueOf(interestCategory.id))) {
                        l0.j.add(valueOf);
                    }
                }
                l0.k = new x18(this, (byte) 2);
                arrayList.add(ji4.i(l0));
                arrayList.add(htc.E(xo6.M0(2131747845, null)));
            }
        }
        boolean p = getUserConfig().p();
        if (p && u18.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (p) {
            if (this.I == null) {
                a28 a28Var = new a28(this, getParentActivity(), getResourceProvider());
                this.I = a28Var;
                TextView[] textViewArr = {a28Var.c, a28Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(cn.o());
                }
                this.I.setPadding(cn.M(20.0f), cn.M(15.0f), cn.M(21.0f), cn.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = j28.l(this.currentAccount);
            String H0 = voc.H0(l);
            a28 a28Var2 = this.I;
            String concat = xo6.M0(2131747839, null).concat(" ");
            if (H0 == null) {
                str = l;
            } else {
                str = H0;
            }
            a28Var2.a(concat, str, null, new jx6(this, (byte) 5), false, null, null);
            this.I.updateColors();
            arrayList.add(htc.j(10, this.I));
            htc i4 = htc.i(2, xo6.M0(2131747840, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(htc.G(11, cn.M(14.0f)));
        }
        if (z) {
            arrayList.add(htc.v(xo6.M0(2131747823, null)));
            ki4 l02 = l0("languages");
            c18.o0(l02, this.currentAccount, this.J);
            l02.k = new x18(this, (byte) 3);
            arrayList.add(ji4.i(l02));
            arrayList.add(htc.G(12, cn.M(14.0f)));
        }
        htc i5 = htc.i(1, xo6.M0(2131747848, null));
        i5.N(u18.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(htc.E(xo6.M0(2131747847, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(htc.v(xo6.M0(2131747853, null)));
            ki4 l03 = l0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                vp7 vp7Var = (vp7) obj2;
                l03.i.add(new ii4(vp7Var.b, String.valueOf(vp7Var.a), null));
                if (this.H.contains(Integer.valueOf(vp7Var.a))) {
                    l03.j.add(String.valueOf(vp7Var.a));
                }
            }
            l03.k = new x18(this, (byte) 4);
            arrayList.add(ji4.i(l03));
            arrayList.add(htc.E(xo6.M0(2131747852, null)));
        }
        if (this.K > 0) {
            String M0 = xo6.M0(2131747851, null);
            String valueOf2 = String.valueOf(this.K);
            htc htcVar = new htc(43);
            htcVar.d = 3;
            htcVar.m = M0;
            htcVar.n = valueOf2;
            arrayList.add(htcVar);
            arrayList.add(htc.E(xo6.M0(2131747849, null)));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131747854, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        int i = htcVar.d;
        if (i == 3) {
            presentFragment(new i18(new x18(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !u18.e(i2).a;
            if (!pq7.v1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                pq7.v1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            u18 e = u18.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = u18.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && u18.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(u18.c(this.currentAccount));
                u18.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!pq7.v1(i3).d4.getBoolean("news_tr_answered", false)) {
                pq7.v1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            u18 e2 = u18.e(i3);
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
    public final boolean j0(htc htcVar, View view) {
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
        u18.o(this.currentAccount, hashSet2);
        this.n = true;
        k0();
    }

    public final void n0(String str) {
        if (str.equals(j28.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            ejf.b(this, mi4.S, j28.l(this.currentAccount), new HashSet(hashSet), null, new x18(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        u18.o(this.currentAccount, hashSet);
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
            hashSet2.add(Integer.valueOf(((vp7) obj).a));
        }
        u18.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        k0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = u18.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList U0 = getMessagesController().U0();
            int size = U0.size();
            int i = 0;
            while (i < size) {
                Object obj = U0.get(i);
                i++;
                vp7 vp7Var = (vp7) obj;
                if (u18.i(vp7Var)) {
                    arrayList.add(vp7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(u18.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            vp7 vp7Var2 = (vp7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(vp7Var2.a))) {
                this.H.add(Integer.valueOf(vp7Var2.a));
            }
        }
        HashSet g = u18.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(u18.c(this.currentAccount));
        }
        TLMethod_feed_getHiddenChannels tLMethod_feed_getHiddenChannels = new TLMethod_feed_getHiddenChannels();
        tLMethod_feed_getHiddenChannels.offset = "";
        tLMethod_feed_getHiddenChannels.limit = 1;
        getConnectionsManager().sendRequest(tLMethod_feed_getHiddenChannels, new RequestDelegate(this) {
            public final b28 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final b28 b28Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        b28Var2.p0(tLObject2);
                                        return;
                                    default:
                                        b28Var2.q0(tLObject2);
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
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        b28Var2.p0(tLObject2);
                                        return;
                                    default:
                                        b28Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        TL_feed.TL_interestCategories f = u18.f(this.currentAccount);
        if (f != null) {
            t0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new TLMethod_feed_getSettings(), new az0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod_feed_getInterestCategories(), new RequestDelegate(this) {
            public final b28 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final b28 b28Var = this.b;
                switch (b) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        b28Var2.p0(tLObject2);
                                        return;
                                    default:
                                        b28Var2.q0(tLObject2);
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
                                b28 b28Var2 = b28Var;
                                switch (b2) {
                                    case 0:
                                        b28Var2.p0(tLObject2);
                                        return;
                                    default:
                                        b28Var2.q0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, j38.R);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        ei3 ei3Var;
        getNotificationCenter().n(this, j38.R);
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
        if (z5 && (ei3Var = this.e) != null) {
            c18 c18Var = (c18) ei3Var.a;
            c18Var.s0 = null;
            y08[] y08VarArr = c18Var.b;
            c18Var.g2(y08VarArr[0]);
            c18Var.g2(y08VarArr[1]);
            c18Var.u0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        y18 y18Var = new y18(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = new TLMethod_feed_setInterestCategories();
            tLMethod_feed_setInterestCategories.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setInterestCategories, new ap7(i, tLMethod_feed_setInterestCategories, y18Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            u18.l(i, y18Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            u18.k(i, y18Var);
        }
        y18Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i >= 0 && i != this.K) {
            ds7 ds7Var = new ds7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            cn.h3(ds7Var, j);
        }
    }

    public final void p0(TLObject tLObject) {
        za zaVar;
        if (tLObject instanceof TL_feed.TL_interestCategories) {
            TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
            int i = this.currentAccount;
            u18 e = u18.e(i);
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
                ArrayList arrayList2 = u18.e(i2).g;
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
        ejf.b(this, this.I.b, j28.l(this.currentAccount), null, new x18(this, (byte) 1), null);
    }

    public final void s0(String str) {
        int i = this.currentAccount;
        u18 e = u18.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        k0();
    }

    public final boolean t0(org.telegram.tgnet.tl.TL_feed.TL_interestCategories r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b28.t0(org.telegram.tgnet.tl.TL_feed$TL_interestCategories):boolean");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
