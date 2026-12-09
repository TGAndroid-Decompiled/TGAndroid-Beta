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
public final class raa extends wz0 {
    public final l61 O1;
    public final qaa P1;
    public final bb5 Q1;
    public final uaa R1;
    public final Paint S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final HashSet V1;
    public final HashSet W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final HashMap Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public final gn d2;
    public String e2;
    public laa f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public ho0 j2;
    public int k2;
    public ko0 l2;
    public final va7 m2;

    public raa(e eVar, long j) {
        super(eVar, false);
        this.S1 = new Paint(1);
        this.T1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        this.V1 = new HashSet();
        this.W1 = new HashSet();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new HashMap();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new LinkedHashMap();
        this.g2 = bm.M(134.0f);
        this.m2 = new va7(this, (byte) 27);
        this.s0 = 0;
        this.h2 = xi7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        t63 t63Var = t63.h;
        this.d2 = new gn(viewGroup, 0L, 350L, t63Var);
        uaa uaaVar = new uaa(getContext(), this.H0);
        this.R1 = uaaVar;
        uaaVar.setOnCloseClickListener(new maa(this, (byte) 7));
        uaaVar.setText(E0());
        uaaVar.setCloseImageVisible(true);
        uaaVar.f.c(false, 0.0f);
        qaa qaaVar = new qaa(this, getContext(), this.H0);
        this.P1 = qaaVar;
        int i = nwb.h5;
        lxb.h(i, this.H0, qaaVar);
        qaaVar.setOnSearchTextChange(new oaa(this, (byte) 0));
        this.Q1 = new bb5(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(uaaVar, k1f.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(qaaVar, k1f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ls0 ls0Var = new ls0(getContext(), this.H0, (hf9) null);
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        lxb.h(i, this.H0, ls0Var);
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.O1 = l61Var;
        l61Var.setOnClickListener(new naa(this, (byte) 1));
        ls0Var.addView(l61Var, k1f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(ls0Var, k1f.f(-2.0f, -1, 87, i4, 0, i4, 0));
        laa laaVar = this.f2;
        hf9 hf9Var = this.j1;
        laaVar.n = arrayList;
        laaVar.f = hf9Var;
        int i5 = this.s0;
        hf9Var.setPadding(i5, 0, i5, bm.M(60.0f));
        this.j1.j(new no7(this, (byte) 22));
        this.j1.setOnItemClickListener(new qj9(this, (byte) 26));
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63Var);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        this.j1.i(new js(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (js8.A(tL_help_country)) {
                String lowerCase = bm.L3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !op9.t(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || op9.t(" ", str, lowerCase2)) {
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
    public final gf9 B0(hf9 hf9Var) {
        laa laaVar = new laa(this.H0, getContext(), true);
        this.f2 = laaVar;
        return laaVar;
    }

    @Override
    public final CharSequence E0() {
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return kh6.M0(2131753274, null);
            }
            return kh6.M0(2131753589, null);
        }
        return kh6.M0(2131749453, null);
    }

    @Override
    public final void F() {
        super.F();
        bm.r(this.m2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        qaa qaaVar;
        boolean z;
        this.k2 = i;
        uaa uaaVar = this.R1;
        uaaVar.setTranslationY(Math.max(i, (((uaaVar.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m));
        float translationY = uaaVar.getTranslationY() + uaaVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((qaaVar.getMeasuredHeight() + uaaVar.getMeasuredHeight()) - bm.M(16.0f));
        int w0 = nwb.w0(nwb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(w0);
        int max = Math.max(0, i);
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.d2;
        int X1 = bm.X1(gnVar.d(z), max, 0);
        RectF rectF = bm.P;
        rectF.set(this.s0, X1, this.b.getWidth() - this.s0, bm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.P1.setText("");
            bm.r(this.m2);
            ArrayList arrayList = this.X1;
            arrayList.clear();
            arrayList.addAll(wo0.f(this.h2.id));
            d1(false, false);
            d1(true, true);
        }
    }

    public final void U0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.Z1;
            hashMap.putAll((Map) pair.first);
            this.a2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new u03(this, (byte) 1));
        }
        if (this.i2 == 3) {
            d1(true, true);
            Z0(true);
        }
    }

    public final void V0(int i, String str, boolean z) {
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        String country;
        TLRPC.Chat chat = this.h2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                paa paaVar = new paa(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
                TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
                if (kh6.D0().B != null) {
                    country = kh6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tL_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tL_help_getCountriesList, new tf(paaVar, (byte) 4));
                return;
            }
            long j = chat.id;
            oaa oaaVar = new oaa(this, (byte) 1);
            xi7 s1 = xi7.s1(njc.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(njc.t0);
            TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
            tL_contacts_search.q = str;
            tL_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tL_contacts_search, new pe7(s1, j, oaaVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        paa paaVar2 = new paa(this, z, (byte) 0);
        xi7 s12 = xi7.s1(njc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(njc.t0);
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
        connectionsManager3.sendRequest(tL_channels_getParticipants, new km(s12, paaVar2, (byte) 2));
    }

    @Override
    public final void W(Configuration configuration) {
        c1(false, true);
    }

    public final void X0(int i, ArrayList arrayList) {
        long j;
        this.i2 = i;
        this.e2 = null;
        HashSet hashSet = this.W1;
        hashSet.clear();
        HashSet hashSet2 = this.V1;
        hashSet2.clear();
        ArrayList arrayList2 = this.X1;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.c2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(wo0.f(this.h2.id));
            }
        } else {
            arrayList2.addAll(this.Y1);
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
        qaa qaaVar = this.P1;
        qaaVar.setText("");
        qaaVar.d.b(false);
        qaaVar.b(false, hashSet2, new maa(this, (byte) 5), this.b2);
        e1();
        d1(false, true);
        this.R1.setText(E0());
        b1(false);
        Z0(false);
    }

    public final void Y0(boolean z) {
        lo0 lo0Var;
        HashSet hashSet = this.V1;
        if (hashSet.size() != 0 || z) {
            byte b = this.i2;
            LinkedHashMap linkedHashMap = this.c2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.b2;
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
                        ko0 ko0Var = this.l2;
                        if (ko0Var != null) {
                            ko0Var.c.h1.E(0);
                            ip0 ip0Var = ko0Var.a;
                            ArrayList arrayList3 = ip0Var.V1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            ip0Var.a1(false, true);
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
                ko0 ko0Var2 = this.l2;
                if (ko0Var2 != null) {
                    ko0Var2.c.h1.E(0);
                    ip0 ip0Var2 = ko0Var2.a;
                    ArrayList arrayList5 = ip0Var2.T1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ip0Var2.a1(!lo0Var.d, true);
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
            ko0 ko0Var3 = this.l2;
            if (ko0Var3 != null) {
                ko0Var3.c.h1.E(0);
                ip0 ip0Var3 = ko0Var3.a;
                ArrayList arrayList7 = ip0Var3.U1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = xo0.w;
                    ip0Var3.Z1 = 0;
                } else {
                    int i3 = xo0.w;
                    ip0Var3.Z1 = 1;
                }
                ip0Var3.e2 = 0;
                ip0Var3.a1(false, true);
                ip0Var3.Z0(true);
                ip0Var3.R0();
            }
        }
    }

    public final void Z0(boolean z) {
        hf9 hf9Var = this.j1;
        if (z) {
            ta6 ta6Var = new ta6(getContext(), 2, 0.6f);
            ta6Var.a = 1;
            ta6Var.p = bm.M(38.0f);
            hf9Var.getLayoutManager().v0(ta6Var);
            return;
        }
        hf9Var.z0(0);
    }

    public final void a1() {
        String M0;
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = kh6.G((int) wo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = kh6.G((int) wo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = kh6.M0(2131753258, null);
        }
        ko0 ko0Var = this.l2;
        if (ko0Var != null) {
            new m41(ko0Var.c.c, ko0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void b1(boolean z) {
        String M0;
        l61 l61Var = this.O1;
        boolean z2 = false;
        l61Var.setShowZero(false);
        byte b = this.i2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = kh6.M0(2131745610, null);
            }
        } else {
            M0 = kh6.M0(2131753275, null);
        }
        l61Var.i(M0, z, true);
        HashSet hashSet = this.V1;
        l61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        l61Var.setEnabled(z2);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        laa laaVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = kh6.M0(2131749307, null);
            kaa kaaVar = new kaa(9, false);
            kaaVar.h = (byte) 1;
            kaaVar.i = 2131231881;
            kaaVar.f = M0;
            arrayList2.add(kaaVar);
        }
        kaa kaaVar2 = new kaa(10, false);
        bb5 bb5Var = this.Q1;
        kaaVar2.p = bb5Var;
        arrayList2.add(kaaVar2);
        byte b = this.i2;
        HashSet hashSet = this.V1;
        if (b == 3) {
            ArrayList arrayList3 = this.a2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.Z1.get(str)) {
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, bm.L3(this.e2).toLowerCase())) {
                        i += bm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        kaa kaaVar3 = new kaa(6, true);
                        kaaVar3.e = tL_help_country;
                        kaaVar3.j = contains;
                        arrayList4.add(kaaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    kaa kaaVar4 = new kaa(7, false);
                    kaaVar4.f = upperCase;
                    arrayList2.add(kaaVar4);
                    arrayList2.addAll(arrayList4);
                    i = bm.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.X1;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += bm.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(gi3.m(inputPeer)));
            kaa kaaVar5 = new kaa(3, true);
            kaaVar5.d = inputPeer;
            kaaVar5.c = null;
            kaaVar5.j = contains2;
            arrayList2.add(kaaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new kaa(5, false));
            i += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i);
        kaa kaaVar6 = new kaa(-1, false);
        kaaVar6.k = max;
        arrayList2.add(kaaVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            bb5Var.a(kh6.M0(2131743218, null), new naa(this, (byte) 0));
        } else if (z) {
            bb5Var.setRightText(null);
        } else {
            mj mjVar = bb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
        if (z2 && (laaVar = this.f2) != null) {
            if (z) {
                laaVar.E(arrayList, arrayList2);
            } else {
                laaVar.f();
            }
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i < hf9Var.getChildCount()) {
                View childAt = hf9Var.getChildAt(i);
                if (childAt instanceof cba) {
                    int S = RecyclerView.S(childAt) - 1;
                    if (S >= 0) {
                        ArrayList arrayList = this.U1;
                        if (S < arrayList.size()) {
                            cba cbaVar = (cba) childAt;
                            cbaVar.c(((kaa) arrayList.get(S)).j, z);
                            cbaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof taa) {
                    taa taaVar = (taa) childAt;
                    taaVar.c(this.V1.contains(Long.valueOf(taaVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                b1(z);
                return;
            }
        }
    }

    @Override
    public final void dismiss() {
        ho0 ho0Var = this.j2;
        if (ho0Var != null) {
            ho0Var.run();
        }
    }

    public final void e1() {
        String str;
        String H;
        byte b = this.i2;
        bb5 bb5Var = this.Q1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = kh6.G((int) wo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    bb5Var.setLayerHeight(1);
                }
            } else {
                H = kh6.G((int) wo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                bb5Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.h2;
            if (we2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = kh6.H(',', str, Math.max(0, this.f2.F(chat) - 1));
            bb5Var.setLayerHeight(32);
        }
        bb5Var.setText(H);
    }
}
