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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l6a extends oy0 {
    public final d51 S1;
    public final k6a T1;
    public final p75 U1;
    public final o6a V1;
    public final Paint W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final HashSet Z1;
    public final HashSet a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final HashMap d2;
    public final ArrayList e2;
    public final ArrayList f2;
    public final LinkedHashMap g2;
    public final mm h2;
    public String i2;
    public f6a j2;
    public int k2;
    public final TLRPC.Chat l2;
    public byte m2;
    public zm0 n2;
    public int o2;
    public cn0 p2;
    public final wk7 q2;

    public l6a(e eVar, long j) {
        super(eVar, false);
        this.W1 = new Paint(1);
        this.X1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.Y1 = arrayList;
        this.Z1 = new HashSet();
        this.a2 = new HashSet();
        this.b2 = new ArrayList();
        this.c2 = new ArrayList();
        this.d2 = new HashMap();
        this.e2 = new ArrayList();
        this.f2 = new ArrayList();
        this.g2 = new LinkedHashMap();
        this.k2 = hl.M(134.0f);
        this.q2 = new wk7(this, (byte) 25);
        this.u0 = 0;
        this.l2 = ef7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.o1.getParent()).removeView(this.o1);
        ViewGroup viewGroup = this.b;
        v43 v43Var = v43.h;
        this.h2 = new mm(viewGroup, 0L, 350L, v43Var);
        o6a o6aVar = new o6a(getContext(), this.J0);
        this.V1 = o6aVar;
        o6aVar.setOnCloseClickListener(new g6a(this, (byte) 7));
        o6aVar.setText(K0());
        o6aVar.setCloseImageVisible(true);
        o6aVar.f.c(false, 0.0f);
        k6a k6aVar = new k6a(this, getContext(), this.J0);
        this.T1 = k6aVar;
        int i = xrb.h5;
        vsb.h(i, this.J0, k6aVar);
        k6aVar.setOnSearchTextChange(new i6a(this, (byte) 0));
        this.U1 = new p75(getContext(), this.J0);
        k1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.u0;
        viewGroup2.addView(o6aVar, rwe.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.u0;
        viewGroup3.addView(k6aVar, rwe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        dr0 dr0Var = new dr0(getContext(), this.J0, (ra9) null);
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(10.0f));
        vsb.h(i, this.J0, dr0Var);
        d51 d51Var = new d51(this.J0, getContext(), true);
        this.S1 = d51Var;
        d51Var.setOnClickListener(new h6a(this, (byte) 1));
        dr0Var.addView(d51Var, rwe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.u0;
        viewGroup4.addView(dr0Var, rwe.f(-2.0f, -1, 87, i4, 0, i4, 0));
        f6a f6aVar = this.j2;
        ra9 ra9Var = this.n1;
        f6aVar.n = arrayList;
        f6aVar.f = ra9Var;
        int i5 = this.u0;
        ra9Var.setPadding(i5, 0, i5, hl.M(60.0f));
        this.n1.j(new jc8(this, (byte) 19));
        this.n1.setOnItemClickListener(new pi9(this, (byte) 25));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43Var);
        lc3Var.C = false;
        lc3Var.m = false;
        this.n1.setItemAnimator(lc3Var);
        this.n1.i(new kr(this, (byte) 9));
        j1(false, true);
        b1(1, null, true);
        b1(3, null, true);
    }

    public static boolean c1(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (tn8.A(tL_help_country)) {
                String lowerCase = hl.J3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !jl9.s(" ", str, lowerCase)) {
                    String lowerCase2 = hl.J3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || jl9.s(" ", str, lowerCase2)) {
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
    public final void H() {
        super.H();
        hl.r(this.q2);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        f6a f6aVar = new f6a(this.J0, getContext(), true);
        this.j2 = f6aVar;
        return f6aVar;
    }

    @Override
    public final CharSequence K0() {
        byte b = this.m2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return xd6.M0(2131753273, null);
            }
            return xd6.M0(2131753588, null);
        }
        return xd6.M0(2131749461, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        k6a k6aVar;
        boolean z;
        this.o2 = i;
        o6a o6aVar = this.V1;
        o6aVar.setTranslationY(Math.max(i, (((o6aVar.getMeasuredHeight() - hl.m) - hl.M(40.0f)) / 2.0f) + hl.m));
        float translationY = o6aVar.getTranslationY() + o6aVar.getMeasuredHeight();
        this.T1.setTranslationY(translationY);
        this.n1.setTranslationY((k6aVar.getMeasuredHeight() + o6aVar.getMeasuredHeight()) - hl.M(16.0f));
        int v0 = xrb.v0(xrb.h5, this.J0);
        Paint paint = this.W1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        if (max < hl.m) {
            z = true;
        } else {
            z = false;
        }
        mm mmVar = this.h2;
        int V1 = hl.V1(mmVar.d(z), max, 0);
        RectF rectF = hl.P;
        rectF.set(this.u0, V1, this.b.getWidth() - this.u0, hl.M(14.0f) + this.b.getHeight());
        float M = (1.0f - mmVar.c) * hl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void Z0() {
        if (!TextUtils.isEmpty(this.i2)) {
            this.i2 = null;
            this.T1.setText("");
            hl.r(this.q2);
            ArrayList arrayList = this.b2;
            arrayList.clear();
            arrayList.addAll(on0.f(this.l2.id));
            j1(false, false);
            j1(true, true);
        }
    }

    @Override
    public final void a0(Configuration configuration) {
        i1(false, true);
    }

    public final void a1(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.d2;
            hashMap.putAll((Map) pair.first);
            this.e2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new yy2(this, (byte) 1));
        }
        if (this.m2 == 3) {
            j1(true, true);
            f1(true);
        }
    }

    public final void b1(int i, String str, boolean z) {
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        String country;
        TLRPC.Chat chat = this.l2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                j6a j6aVar = new j6a(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
                TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
                if (xd6.D0().B != null) {
                    country = xd6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tL_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tL_help_getCountriesList, new ye(j6aVar, (byte) 4));
                return;
            }
            long j = chat.id;
            i6a i6aVar = new i6a(this, (byte) 1);
            ef7 s1 = ef7.s1(wec.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(wec.t0);
            TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
            tL_contacts_search.q = str;
            tL_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tL_contacts_search, new za7(s1, j, i6aVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        j6a j6aVar2 = new j6a(this, z, (byte) 0);
        ef7 s12 = ef7.s1(wec.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(wec.t0);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = s12.h1(j2);
        if (str == null) {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsRecent();
        } else {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsSearch;
        if (str == null) {
            str = "";
        }
        tL_channelParticipantsSearch.q = str;
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 50;
        connectionsManager3.sendRequest(tL_channels_getParticipants, new ql(s12, j6aVar2, (byte) 2));
    }

    public final void d1(int i, ArrayList arrayList) {
        long j;
        this.m2 = i;
        this.i2 = null;
        HashSet hashSet = this.a2;
        hashSet.clear();
        HashSet hashSet2 = this.Z1;
        hashSet2.clear();
        ArrayList arrayList2 = this.b2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.g2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(on0.f(this.l2.id));
            }
        } else {
            arrayList2.addAll(this.c2);
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.TL_inputPeerChat) {
                    j = -((TLRPC.TL_inputPeerChat) tLObject).chat_id;
                } else {
                    j = 0;
                }
                if (tLObject instanceof TLRPC.TL_inputPeerChannel) {
                    j = -((TLRPC.TL_inputPeerChannel) tLObject).channel_id;
                }
                if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                }
                if (tLObject instanceof TLRPC.TL_help_country) {
                    j = ((TLRPC.TL_help_country) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        k6a k6aVar = this.T1;
        k6aVar.setText("");
        k6aVar.d.b(false);
        k6aVar.b(false, hashSet2, new g6a(this, (byte) 5), this.f2);
        k1();
        j1(false, true);
        this.V1.setText(K0());
        h1(false);
        f1(false);
    }

    @Override
    public final void dismiss() {
        zm0 zm0Var = this.n2;
        if (zm0Var != null) {
            zm0Var.run();
        }
    }

    public final void e1(boolean z) {
        dn0 dn0Var;
        HashSet hashSet = this.Z1;
        if (hashSet.size() != 0 || z) {
            byte b = this.m2;
            LinkedHashMap linkedHashMap = this.g2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.f2;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                            if (hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()))) {
                                arrayList.add(tL_help_country);
                            }
                        }
                        cn0 cn0Var = this.p2;
                        if (cn0Var != null) {
                            cn0Var.c.l1.F(0);
                            ao0 ao0Var = cn0Var.a;
                            ArrayList arrayList3 = ao0Var.Z1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            ao0Var.g1(false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        if (hashSet.contains(Long.valueOf(-chat.id))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                cn0 cn0Var2 = this.p2;
                if (cn0Var2 != null) {
                    cn0Var2.c.l1.F(0);
                    ao0 ao0Var2 = cn0Var2.a;
                    ArrayList arrayList5 = ao0Var2.X1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ao0Var2.g1(!dn0Var.d, true);
                    return;
                }
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            for (TLObject tLObject2 : linkedHashMap.values()) {
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    if (hashSet.contains(Long.valueOf(user.id))) {
                        arrayList6.add(user);
                    }
                }
            }
            cn0 cn0Var3 = this.p2;
            if (cn0Var3 != null) {
                cn0Var3.c.l1.F(0);
                ao0 ao0Var3 = cn0Var3.a;
                ArrayList arrayList7 = ao0Var3.Y1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = pn0.w;
                    ao0Var3.d2 = 0;
                } else {
                    int i3 = pn0.w;
                    ao0Var3.d2 = 1;
                }
                ao0Var3.i2 = 0;
                ao0Var3.g1(false, true);
                ao0Var3.f1(true);
                ao0Var3.X0();
            }
        }
    }

    public final void f1(boolean z) {
        ra9 ra9Var = this.n1;
        if (z) {
            g76 g76Var = new g76(getContext(), 2, 0.6f);
            g76Var.a = 1;
            g76Var.p = hl.M(38.0f);
            ra9Var.getLayoutManager().v0(g76Var);
            return;
        }
        ra9Var.y0(0);
    }

    public final void g1() {
        String M0;
        byte b = this.m2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = xd6.G((int) on0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = xd6.G((int) on0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = xd6.M0(2131753257, null);
        }
        cn0 cn0Var = this.p2;
        if (cn0Var != null) {
            new e31(cn0Var.c.c, cn0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void h1(boolean z) {
        String M0;
        d51 d51Var = this.S1;
        boolean z2 = false;
        d51Var.setShowZero(false);
        byte b = this.m2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = xd6.M0(2131745666, null);
            }
        } else {
            M0 = xd6.M0(2131753274, null);
        }
        d51Var.i(M0, z, true);
        HashSet hashSet = this.Z1;
        d51Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        d51Var.setEnabled(z2);
    }

    public final void i1(boolean z, boolean z2) {
        int i;
        f6a f6aVar;
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.m2 == 1) {
            String M0 = xd6.M0(2131749315, null);
            e6a e6aVar = new e6a(9, false);
            e6aVar.h = (byte) 1;
            e6aVar.i = 2131231880;
            e6aVar.f = M0;
            arrayList2.add(e6aVar);
        }
        e6a e6aVar2 = new e6a(10, false);
        p75 p75Var = this.U1;
        e6aVar2.p = p75Var;
        arrayList2.add(e6aVar2);
        byte b = this.m2;
        HashSet hashSet = this.Z1;
        if (b == 3) {
            ArrayList arrayList3 = this.e2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.d2.get(str)) {
                    if (TextUtils.isEmpty(this.i2) || c1(tL_help_country, hl.J3(this.i2).toLowerCase())) {
                        i += hl.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        e6a e6aVar3 = new e6a(6, true);
                        e6aVar3.e = tL_help_country;
                        e6aVar3.j = contains;
                        arrayList4.add(e6aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    e6a e6aVar4 = new e6a(7, false);
                    e6aVar4.f = upperCase;
                    arrayList2.add(e6aVar4);
                    arrayList2.addAll(arrayList4);
                    i = hl.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.b2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += hl.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(ig3.m(inputPeer)));
            e6a e6aVar5 = new e6a(3, true);
            e6aVar5.d = inputPeer;
            e6aVar5.c = null;
            e6aVar5.j = contains2;
            arrayList2.add(e6aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e6a(5, false));
            i += hl.M(150.0f);
        }
        int max = Math.max(0, ((int) (hl.q.y * 0.6f)) - i);
        e6a e6aVar6 = new e6a(-1, false);
        e6aVar6.k = max;
        arrayList2.add(e6aVar6);
        if (hashSet.size() > 0 && this.m2 != 3) {
            p75Var.a(xd6.M0(2131743277, null), new h6a(this, (byte) 0));
        } else if (z) {
            p75Var.setRightText(null);
        } else {
            si siVar = p75Var.b;
            siVar.c(null, false, true);
            siVar.setOnClickListener(null);
            siVar.setVisibility(0);
        }
        if (z2 && (f6aVar = this.j2) != null) {
            if (z) {
                f6aVar.E(arrayList, arrayList2);
            } else {
                f6aVar.f();
            }
        }
    }

    public final void j1(boolean z, boolean z2) {
        i1(z, z2);
        int i = 0;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i);
                if (childAt instanceof w6a) {
                    int S = RecyclerView.S(childAt) - 1;
                    if (S >= 0) {
                        ArrayList arrayList = this.Y1;
                        if (S < arrayList.size()) {
                            w6a w6aVar = (w6a) childAt;
                            w6aVar.c(((e6a) arrayList.get(S)).j, z);
                            w6aVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof n6a) {
                    n6a n6aVar = (n6a) childAt;
                    n6aVar.c(this.Z1.contains(Long.valueOf(n6aVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                h1(z);
                return;
            }
        }
    }

    public final void k1() {
        String str;
        String H;
        byte b = this.m2;
        p75 p75Var = this.U1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = xd6.G((int) on0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    p75Var.setLayerHeight(1);
                }
            } else {
                H = xd6.G((int) on0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                p75Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.l2;
            if (gd2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = xd6.H(',', str, Math.max(0, this.j2.F(chat) - 1));
            p75Var.setLayerHeight(32);
        }
        p75Var.setText(H);
    }
}
