package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qu7 extends q4f implements uv7 {
    public pu7 I;
    public int K;
    public final p77 e;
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

    public qu7(p77 p77Var) {
        this.e = p77Var;
    }

    public static ke4 m0(String str) {
        ke4 ke4Var = new ke4("settings_".concat(str), str);
        ke4Var.d = true;
        return ke4Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        xa xaVar = this.a;
        ou7 ou7Var = new ou7(this);
        ou7Var.m = false;
        ou7Var.C = true;
        ou7Var.o(h63.h);
        ou7Var.n(350L);
        xaVar.setItemAnimator(ou7Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.W3) {
            xa xaVar = this.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
            }
        } else if (i == yv7.R) {
            if (!this.h) {
                HashSet hashSet = this.H;
                hashSet.clear();
                HashSet hashSet2 = new HashSet(ju7.e(this.currentAccount).b);
                ArrayList arrayList = this.y;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ni7 ni7Var = (ni7) obj;
                    if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(ni7Var.a))) {
                        hashSet.add(Integer.valueOf(ni7Var.a));
                    }
                }
            }
            if (!this.n) {
                HashSet hashSet3 = this.J;
                hashSet3.clear();
                HashSet g = ju7.g(this.currentAccount);
                if (g != null) {
                    hashSet3.addAll(g);
                } else {
                    hashSet3.addAll(ju7.c(this.currentAccount));
                }
            }
            xa xaVar2 = this.a;
            if (xaVar2 != null) {
                xaVar2.j3.O(true);
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        String str;
        int i = 0;
        arrayList.add(d3f.G(13, 0));
        if (this.x) {
            ArrayList arrayList2 = this.r;
            if (!arrayList2.isEmpty()) {
                arrayList.add(d3f.v(ki6.M0(2131747849, null)));
                ke4 m0 = m0("interests");
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    f8d f8dVar = (f8d) obj;
                    String valueOf = String.valueOf(f8dVar.id);
                    ie4 ie4Var = new ie4(f8dVar.title, valueOf, f8dVar.emoji);
                    ie4Var.d = f8dVar.emoji_document_id;
                    m0.i.add(ie4Var);
                    if (this.s.contains(Integer.valueOf(f8dVar.id))) {
                        m0.j.add(valueOf);
                    }
                }
                m0.k = new mu7(this, (byte) 2);
                arrayList.add(je4.i(m0));
                arrayList.add(d3f.E(ki6.M0(2131747848, null)));
            }
        }
        boolean L3 = getMessagesController().L3();
        if (L3 && ju7.e(this.currentAccount).d) {
            z = true;
        } else {
            z = false;
        }
        if (L3) {
            if (this.I == null) {
                pu7 pu7Var = new pu7(this, getParentActivity(), getResourceProvider());
                this.I = pu7Var;
                TextView[] textViewArr = {pu7Var.c, pu7Var.d};
                for (int i3 = 0; i3 < 2; i3++) {
                    TextView textView = textViewArr[i3];
                    textView.setTextSize(1, 15.0f);
                    textView.setTypeface(nm.o());
                }
                this.I.setPadding(nm.M(20.0f), nm.M(15.0f), nm.M(21.0f), nm.M(4.0f));
                this.I.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            }
            String l = zu7.l(this.currentAccount);
            String H0 = yye.H0(l);
            pu7 pu7Var2 = this.I;
            String concat = ki6.M0(2131747842, null).concat(" ");
            if (H0 == null) {
                str = l;
            } else {
                str = H0;
            }
            pu7Var2.a(concat, str, null, new hq6(this, (byte) 6), false, null, null);
            this.I.updateColors();
            arrayList.add(d3f.j(10, this.I));
            d3f i4 = d3f.i(2, ki6.M0(2131747843, null));
            i4.N(z);
            arrayList.add(i4);
            arrayList.add(d3f.G(11, nm.M(14.0f)));
        }
        if (z) {
            arrayList.add(d3f.v(ki6.M0(2131747826, null)));
            ke4 m02 = m0("languages");
            st7.p0(m02, this.currentAccount, this.J);
            m02.k = new mu7(this, (byte) 3);
            arrayList.add(je4.i(m02));
            arrayList.add(d3f.G(12, nm.M(14.0f)));
        }
        d3f i5 = d3f.i(1, ki6.M0(2131747851, null));
        i5.N(ju7.e(this.currentAccount).a);
        arrayList.add(i5);
        arrayList.add(d3f.E(ki6.M0(2131747850, null)));
        ArrayList arrayList3 = this.y;
        if (!arrayList3.isEmpty()) {
            arrayList.add(d3f.v(ki6.M0(2131747856, null)));
            ke4 m03 = m0("folders");
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ni7 ni7Var = (ni7) obj2;
                m03.i.add(new ie4(ni7Var.b, String.valueOf(ni7Var.a), null));
                if (this.H.contains(Integer.valueOf(ni7Var.a))) {
                    m03.j.add(String.valueOf(ni7Var.a));
                }
            }
            m03.k = new mu7(this, (byte) 4);
            arrayList.add(je4.i(m03));
            arrayList.add(d3f.E(ki6.M0(2131747855, null)));
        }
        if (this.K > 0) {
            String M0 = ki6.M0(2131747854, null);
            String valueOf2 = String.valueOf(this.K);
            d3f d3fVar = new d3f(43);
            d3fVar.d = 3;
            d3fVar.m = M0;
            d3fVar.n = valueOf2;
            arrayList.add(d3fVar);
            arrayList.add(d3f.E(ki6.M0(2131747852, null)));
        }
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131747857, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        if (i == 3) {
            presentFragment(new yt7(new mu7(this, (byte) 5)));
            return;
        }
        if (i == 1) {
            int i2 = this.currentAccount;
            boolean z = !ju7.e(i2).a;
            if (!gj7.w1(i2).d4.getBoolean("news_src_archive_answered", false)) {
                gj7.w1(i2).d4.edit().putBoolean("news_src_archive_answered", true).apply();
            }
            ju7 e = ju7.e(i2);
            e.a = z;
            e.q(i2);
            this.h = true;
        } else if (i == 2) {
            boolean z2 = ju7.e(this.currentAccount).d;
            boolean z3 = !z2;
            if (!z2 && ju7.g(this.currentAccount) == null) {
                HashSet hashSet = this.J;
                hashSet.clear();
                hashSet.addAll(ju7.c(this.currentAccount));
                ju7.o(this.currentAccount, hashSet);
            }
            int i3 = this.currentAccount;
            if (!gj7.w1(i3).d4.getBoolean("news_tr_answered", false)) {
                gj7.w1(i3).d4.edit().putBoolean("news_tr_answered", true).apply();
            }
            ju7 e2 = ju7.e(i3);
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
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0() {
        this.f = true;
        this.a.j3.O(true);
    }

    public final void n0(HashSet hashSet) {
        HashSet hashSet2 = this.J;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
        ju7.o(this.currentAccount, hashSet2);
        this.n = true;
        l0();
    }

    public final void o0(String str) {
        if (str.equals(zu7.l(this.currentAccount))) {
            return;
        }
        boolean equals = "more".equals(str);
        HashSet hashSet = this.J;
        if (equals) {
            gth.b(this, me4.S, zu7.l(this.currentAccount), new HashSet(hashSet), null, new mu7(this, (byte) 0));
            return;
        }
        if (!hashSet.remove(str)) {
            hashSet.add(str);
        }
        ju7.o(this.currentAccount, hashSet);
        this.n = true;
        l0();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList d = ju7.d(this.currentAccount);
        ArrayList arrayList = this.y;
        arrayList.addAll(d);
        if (arrayList.isEmpty()) {
            ArrayList V0 = getMessagesController().V0();
            int size = V0.size();
            int i = 0;
            while (i < size) {
                Object obj = V0.get(i);
                i++;
                ni7 ni7Var = (ni7) obj;
                if (ju7.i(ni7Var)) {
                    arrayList.add(ni7Var);
                }
            }
        }
        HashSet hashSet = new HashSet(ju7.e(this.currentAccount).b);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ni7 ni7Var2 = (ni7) obj2;
            if (hashSet.isEmpty() || hashSet.contains(Integer.valueOf(ni7Var2.a))) {
                this.H.add(Integer.valueOf(ni7Var2.a));
            }
        }
        HashSet g = ju7.g(this.currentAccount);
        HashSet hashSet2 = this.J;
        if (g != null) {
            hashSet2.addAll(g);
        } else {
            hashSet2.addAll(ju7.c(this.currentAccount));
        }
        ?? tLMethod = new TLMethod();
        tLMethod.offset = "";
        tLMethod.limit = 1;
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate(this) {
            public final qu7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final qu7 qu7Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                qu7 qu7Var2 = qu7Var;
                                switch (b2) {
                                    case 0:
                                        qu7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        qu7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                qu7 qu7Var2 = qu7Var;
                                switch (b2) {
                                    case 0:
                                        qu7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        qu7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        d8d f = ju7.f(this.currentAccount);
        if (f != null) {
            u0(f);
        }
        int i3 = this.currentAccount;
        ConnectionsManager.getInstance(i3).sendRequest(new hkd((byte) 23), new vx0(i3, (byte) 3));
        getConnectionsManager().sendRequest(new TLMethod<>(), new RequestDelegate(this) {
            public final qu7 b;

            {
                this.b = this;
            }

            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b = r2;
                final qu7 qu7Var = this.b;
                switch (b) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                qu7 qu7Var2 = qu7Var;
                                switch (b2) {
                                    case 0:
                                        qu7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        qu7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TLObject tLObject2 = tLObject;
                                qu7 qu7Var2 = qu7Var;
                                switch (b2) {
                                    case 0:
                                        qu7Var2.q0(tLObject2);
                                        return;
                                    default:
                                        qu7Var2.r0(tLObject2);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        getNotificationCenter().a(this, yv7.R);
        getNotificationCenter().a(this, yv7.W3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        boolean z;
        boolean z2;
        p77 p77Var;
        getNotificationCenter().n(this, yv7.R);
        getNotificationCenter().n(this, yv7.W3);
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
        if (z5 && (p77Var = this.e) != null) {
            st7 st7Var = (st7) p77Var.b;
            st7Var.s0 = null;
            ot7[] ot7VarArr = st7Var.b;
            st7Var.g2(ot7VarArr[0]);
            st7Var.g2(ot7VarArr[1]);
            st7Var.v0();
        }
        int i = this.currentAccount;
        int[] iArr = {1};
        nu7 nu7Var = new nu7(new boolean[]{false}, iArr, z2, this.e, z4);
        if (z) {
            iArr[0] = 2;
            mud mudVar = new mud();
            mudVar.category_ids.addAll(hashSet);
            ConnectionsManager.getInstance(i).sendRequest(mudVar, new uh7(i, mudVar, nu7Var, (byte) 11));
        }
        if (z4) {
            iArr[0] = iArr[0] + 1;
            ju7.l(i, nu7Var);
        }
        if (this.n) {
            iArr[0] = iArr[0] + 1;
            ju7.k(i, nu7Var);
        }
        nu7Var.a(Boolean.TRUE);
    }

    @Override
    public final void onResume() {
        long j;
        super.onResume();
        int i = this.L;
        this.L = -1;
        if (i >= 0 && i != this.K) {
            sk7 sk7Var = new sk7(this, i, (byte) 4);
            if (i == 0) {
                j = 320;
            } else {
                j = 0;
            }
            nm.i3(sk7Var, j);
        }
    }

    public final void p0(String str) {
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
            hashSet2.add(Integer.valueOf(((ni7) obj).a));
        }
        ju7.n(this.currentAccount, hashSet2, hashSet);
        this.h = true;
        l0();
    }

    public final void q0(TLObject tLObject) {
        xa xaVar;
        if (tLObject instanceof d8d) {
            d8d d8dVar = (d8d) tLObject;
            int i = this.currentAccount;
            ju7 e = ju7.e(i);
            e.i = true;
            e.h = d8dVar;
            e.r(i);
            if (u0(d8dVar) && (xaVar = this.a) != null) {
                xaVar.j3.O(true);
            }
        }
    }

    public final void r0(TLObject tLObject) {
        if (tLObject instanceof b8d) {
            int i = ((b8d) tLObject).count;
            if (i == 0) {
                int i2 = this.currentAccount;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = ju7.e(i2).g;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            }
            if (i != this.K) {
                this.K = i;
                xa xaVar = this.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
            }
        }
    }

    public final void s0() {
        gth.b(this, this.I.b, zu7.l(this.currentAccount), null, new mu7(this, (byte) 1), null);
    }

    public final void t0(String str) {
        int i = this.currentAccount;
        ju7 e = ju7.e(i);
        e.e = str;
        e.q(i);
        this.n = true;
        l0();
    }

    public final boolean u0(defpackage.d8d r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu7.u0(d8d):boolean");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
