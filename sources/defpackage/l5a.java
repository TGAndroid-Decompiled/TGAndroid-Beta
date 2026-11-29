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
public final class l5a extends nz0 {
    public final c61 S1;
    public final k5a T1;
    public final h75 U1;
    public final o5a V1;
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
    public final mn h2;
    public String i2;
    public f5a j2;
    public int k2;
    public final TLRPC.Chat l2;
    public byte m2;
    public zn0 n2;
    public int o2;
    public co0 p2;
    public final pk7 q2;

    public l5a(e eVar, long j) {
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
        this.k2 = hm.L(134.0f);
        this.q2 = new pk7(this, (byte) 25);
        this.u0 = 0;
        this.l2 = ye7.t1(this.a).N0(Long.valueOf(-j));
        ((ViewGroup) this.o1.getParent()).removeView(this.o1);
        ViewGroup viewGroup = this.b;
        r53 r53Var = r53.h;
        this.h2 = new mn(viewGroup, 0L, 350L, r53Var);
        o5a o5aVar = new o5a(getContext(), this.J0);
        this.V1 = o5aVar;
        o5aVar.setOnCloseClickListener(new g5a(this, (byte) 7));
        o5aVar.setText(K0());
        o5aVar.setCloseImageVisible(true);
        o5aVar.f.c(false, 0.0f);
        k5a k5aVar = new k5a(this, getContext(), this.J0);
        this.T1 = k5aVar;
        int i = brb.h5;
        asb.h(i, this.J0, k5aVar);
        k5aVar.setOnSearchTextChange(new i5a(this, (byte) 0));
        this.U1 = new h75(getContext(), this.J0);
        k1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.u0;
        viewGroup2.addView(o5aVar, dve.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.u0;
        viewGroup3.addView(k5aVar, dve.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ds0 ds0Var = new ds0(getContext(), this.J0, (u99) null);
        ds0Var.setClickable(true);
        ds0Var.setOrientation(1);
        ds0Var.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(10.0f));
        asb.h(i, this.J0, ds0Var);
        c61 c61Var = new c61(this.J0, getContext(), true);
        this.S1 = c61Var;
        c61Var.setOnClickListener(new h5a(this, (byte) 1));
        ds0Var.addView(c61Var, dve.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.u0;
        viewGroup4.addView(ds0Var, dve.f(-2.0f, -1, 87, i4, 0, i4, 0));
        f5a f5aVar = this.j2;
        u99 u99Var = this.n1;
        f5aVar.n = arrayList;
        f5aVar.f = u99Var;
        int i5 = this.u0;
        u99Var.setPadding(i5, 0, i5, hm.L(60.0f));
        this.n1.j(new ur7(this, (byte) 19));
        this.n1.setOnItemClickListener(new y89(this, (byte) 28));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53Var);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        this.n1.i(new ks(this, (byte) 9));
        j1(false, true);
        b1(1, null, true);
        b1(3, null, true);
    }

    public static boolean c1(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (um8.A(tL_help_country)) {
                String lowerCase = hm.I3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !mk9.t(" ", str, lowerCase)) {
                    String lowerCase2 = hm.I3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || mk9.t(" ", str, lowerCase2)) {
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
        hm.r(this.q2);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        f5a f5aVar = new f5a(this.J0, getContext(), true);
        this.j2 = f5aVar;
        return f5aVar;
    }

    @Override
    public final CharSequence K0() {
        byte b = this.m2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return nd6.M0(2131753249, null);
            }
            return nd6.M0(2131753564, null);
        }
        return nd6.M0(2131749437, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        k5a k5aVar;
        boolean z;
        this.o2 = i;
        o5a o5aVar = this.V1;
        o5aVar.setTranslationY(Math.max(i, (((o5aVar.getMeasuredHeight() - hm.m) - hm.L(40.0f)) / 2.0f) + hm.m));
        float translationY = o5aVar.getTranslationY() + o5aVar.getMeasuredHeight();
        this.T1.setTranslationY(translationY);
        this.n1.setTranslationY((k5aVar.getMeasuredHeight() + o5aVar.getMeasuredHeight()) - hm.L(16.0f));
        int v0 = brb.v0(brb.h5, this.J0);
        Paint paint = this.W1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        if (max < hm.m) {
            z = true;
        } else {
            z = false;
        }
        mn mnVar = this.h2;
        int U1 = hm.U1(mnVar.d(z), max, 0);
        RectF rectF = hm.P;
        rectF.set(this.u0, U1, this.b.getWidth() - this.u0, hm.L(14.0f) + this.b.getHeight());
        float L = (1.0f - mnVar.c) * hm.L(14.0f);
        canvas.drawRoundRect(rectF, L, L, paint);
    }

    public final void Z0() {
        if (!TextUtils.isEmpty(this.i2)) {
            this.i2 = null;
            this.T1.setText("");
            hm.r(this.q2);
            ArrayList arrayList = this.b2;
            arrayList.clear();
            arrayList.addAll(oo0.f(this.l2.id));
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
            Map.EL.forEach(hashMap, new tz2(this, (byte) 1));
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
                j5a j5aVar = new j5a(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aec.t0);
                TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
                if (nd6.D0().B != null) {
                    country = nd6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tL_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tL_help_getCountriesList, new zf(j5aVar, (byte) 4));
                return;
            }
            long j = chat.id;
            i5a i5aVar = new i5a(this, (byte) 1);
            ye7 t1 = ye7.t1(aec.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(aec.t0);
            TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
            tL_contacts_search.q = str;
            tL_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tL_contacts_search, new ta7(t1, j, i5aVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        j5a j5aVar2 = new j5a(this, z, (byte) 0);
        ye7 t12 = ye7.t1(aec.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(aec.t0);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = t12.i1(j2);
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
        connectionsManager3.sendRequest(tL_channels_getParticipants, new qm(t12, j5aVar2, (byte) 2));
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
                arrayList2.addAll(oo0.f(this.l2.id));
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
        k5a k5aVar = this.T1;
        k5aVar.setText("");
        k5aVar.d.b(false);
        k5aVar.b(false, hashSet2, new g5a(this, (byte) 5), this.f2);
        k1();
        j1(false, true);
        this.V1.setText(K0());
        h1(false);
        f1(false);
    }

    @Override
    public final void dismiss() {
        zn0 zn0Var = this.n2;
        if (zn0Var != null) {
            zn0Var.run();
        }
    }

    public final void e1(boolean z) {
        do0 do0Var;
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
                        co0 co0Var = this.p2;
                        if (co0Var != null) {
                            co0Var.c.l1.F(0);
                            ap0 ap0Var = co0Var.a;
                            ArrayList arrayList3 = ap0Var.Z1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            ap0Var.g1(false, true);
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
                co0 co0Var2 = this.p2;
                if (co0Var2 != null) {
                    co0Var2.c.l1.F(0);
                    ap0 ap0Var2 = co0Var2.a;
                    ArrayList arrayList5 = ap0Var2.X1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ap0Var2.g1(!do0Var.d, true);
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
            co0 co0Var3 = this.p2;
            if (co0Var3 != null) {
                co0Var3.c.l1.F(0);
                ap0 ap0Var3 = co0Var3.a;
                ArrayList arrayList7 = ap0Var3.Y1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = po0.w;
                    ap0Var3.d2 = 0;
                } else {
                    int i3 = po0.w;
                    ap0Var3.d2 = 1;
                }
                ap0Var3.i2 = 0;
                ap0Var3.g1(false, true);
                ap0Var3.f1(true);
                ap0Var3.X0();
            }
        }
    }

    public final void f1(boolean z) {
        u99 u99Var = this.n1;
        if (z) {
            x66 x66Var = new x66(getContext(), 2, 0.6f);
            x66Var.a = 1;
            x66Var.p = hm.L(38.0f);
            u99Var.getLayoutManager().v0(x66Var);
            return;
        }
        u99Var.x0(0);
    }

    public final void g1() {
        String M0;
        byte b = this.m2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = nd6.G((int) oo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = nd6.G((int) oo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = nd6.M0(2131753233, null);
        }
        co0 co0Var = this.p2;
        if (co0Var != null) {
            new d41(co0Var.c.c, co0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void h1(boolean z) {
        String M0;
        c61 c61Var = this.S1;
        boolean z2 = false;
        c61Var.setShowZero(false);
        byte b = this.m2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = nd6.M0(2131745642, null);
            }
        } else {
            M0 = nd6.M0(2131753250, null);
        }
        c61Var.i(M0, z, true);
        HashSet hashSet = this.Z1;
        c61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        c61Var.setEnabled(z2);
    }

    public final void i1(boolean z, boolean z2) {
        int i;
        f5a f5aVar;
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.m2 == 1) {
            String M0 = nd6.M0(2131749291, null);
            e5a e5aVar = new e5a(9, false);
            e5aVar.h = (byte) 1;
            e5aVar.i = 2131231878;
            e5aVar.f = M0;
            arrayList2.add(e5aVar);
        }
        e5a e5aVar2 = new e5a(10, false);
        h75 h75Var = this.U1;
        e5aVar2.p = h75Var;
        arrayList2.add(e5aVar2);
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
                    if (TextUtils.isEmpty(this.i2) || c1(tL_help_country, hm.I3(this.i2).toLowerCase())) {
                        i += hm.L(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        e5a e5aVar3 = new e5a(6, true);
                        e5aVar3.e = tL_help_country;
                        e5aVar3.j = contains;
                        arrayList4.add(e5aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    e5a e5aVar4 = new e5a(7, false);
                    e5aVar4.f = upperCase;
                    arrayList2.add(e5aVar4);
                    arrayList2.addAll(arrayList4);
                    i = hm.L(32.0f) + i;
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
            i += hm.L(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(fh3.m(inputPeer)));
            e5a e5aVar5 = new e5a(3, true);
            e5aVar5.d = inputPeer;
            e5aVar5.c = null;
            e5aVar5.j = contains2;
            arrayList2.add(e5aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e5a(5, false));
            i += hm.L(150.0f);
        }
        int max = Math.max(0, ((int) (hm.q.y * 0.6f)) - i);
        e5a e5aVar6 = new e5a(-1, false);
        e5aVar6.k = max;
        arrayList2.add(e5aVar6);
        if (hashSet.size() > 0 && this.m2 != 3) {
            h75Var.a(nd6.M0(2131743253, null), new h5a(this, (byte) 0));
        } else if (z) {
            h75Var.setRightText(null);
        } else {
            sj sjVar = h75Var.b;
            sjVar.c(null, false, true);
            sjVar.setOnClickListener(null);
            sjVar.setVisibility(0);
        }
        if (z2 && (f5aVar = this.j2) != null) {
            if (z) {
                f5aVar.E(arrayList, arrayList2);
            } else {
                f5aVar.f();
            }
        }
    }

    public final void j1(boolean z, boolean z2) {
        i1(z, z2);
        int i = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i < u99Var.getChildCount()) {
                View childAt = u99Var.getChildAt(i);
                if (childAt instanceof w5a) {
                    int S = RecyclerView.S(childAt) - 1;
                    if (S >= 0) {
                        ArrayList arrayList = this.Y1;
                        if (S < arrayList.size()) {
                            w5a w5aVar = (w5a) childAt;
                            w5aVar.c(((e5a) arrayList.get(S)).j, z);
                            w5aVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof n5a) {
                    n5a n5aVar = (n5a) childAt;
                    n5aVar.c(this.Z1.contains(Long.valueOf(n5aVar.getCountry().default_name.hashCode())), true);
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
        h75 h75Var = this.U1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = nd6.G((int) oo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    h75Var.setLayerHeight(1);
                }
            } else {
                H = nd6.G((int) oo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                h75Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.l2;
            if (de2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = nd6.H(',', str, Math.max(0, this.j2.F(chat) - 1));
            h75Var.setLayerHeight(32);
        }
        h75Var.setText(H);
    }
}
