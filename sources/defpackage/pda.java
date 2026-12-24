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
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.ui.ActionBar.e;
public final class pda extends sz0 {
    public final l61 O1;
    public final oda P1;
    public final ec5 Q1;
    public final sda R1;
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
    public jda f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public go0 j2;
    public int k2;
    public jo0 l2;
    public final ke7 m2;

    public pda(e eVar, long j) {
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
        this.m2 = new ke7(this, (byte) 26);
        this.s0 = 0;
        this.h2 = pk7.u1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        a73 a73Var = a73.h;
        this.d2 = new gn(viewGroup, 0L, 350L, a73Var);
        sda sdaVar = new sda(getContext(), this.H0);
        this.R1 = sdaVar;
        sdaVar.setOnCloseClickListener(new kda(this, (byte) 7));
        sdaVar.setText(F0());
        sdaVar.setCloseImageVisible(true);
        sdaVar.f.c(false, 0.0f);
        oda odaVar = new oda(this, getContext(), this.H0);
        this.P1 = odaVar;
        int i = p0c.b5;
        r1c.h(i, this.H0, odaVar);
        odaVar.setOnSearchTextChange(new mda(this, (byte) 0));
        this.Q1 = new ec5(getContext(), this.H0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(sdaVar, o6f.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(odaVar, o6f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        is0 is0Var = new is0(getContext(), this.H0, (bi9) null);
        is0Var.setClickable(true);
        is0Var.setOrientation(1);
        is0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        r1c.h(i, this.H0, is0Var);
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.O1 = l61Var;
        l61Var.setOnClickListener(new lda(this, (byte) 1));
        is0Var.addView(l61Var, o6f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(is0Var, o6f.f(-2.0f, -1, 87, i4, 0, i4, 0));
        jda jdaVar = this.f2;
        bi9 bi9Var = this.j1;
        jdaVar.n = arrayList;
        jdaVar.f = bi9Var;
        int i5 = this.s0;
        bi9Var.setPadding(i5, 0, i5, bm.M(60.0f));
        this.j1.l(new eq7(this, (byte) 22));
        this.j1.setOnItemClickListener(new gh9(this, (byte) 29));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73Var);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        this.j1.i(new ks(this, (byte) 11));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (vu8.B(tL_help_country)) {
                String lowerCase = bm.M3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !nu9.t(" ", str, lowerCase)) {
                    String lowerCase2 = bm.M3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || nu9.t(" ", str, lowerCase2)) {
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
    public final ai9 C0(bi9 bi9Var) {
        jda jdaVar = new jda(this.H0, getContext(), true);
        this.f2 = jdaVar;
        return jdaVar;
    }

    @Override
    public final void E() {
        super.E();
        bm.r(this.m2);
    }

    @Override
    public final CharSequence F0() {
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return wi6.M0(2131753275, null);
            }
            return wi6.M0(2131753590, null);
        }
        return wi6.M0(2131749399, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        oda odaVar;
        boolean z;
        this.k2 = i;
        sda sdaVar = this.R1;
        sdaVar.setTranslationY(Math.max(i, (((sdaVar.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m));
        float translationY = sdaVar.getTranslationY() + sdaVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((odaVar.getMeasuredHeight() + sdaVar.getMeasuredHeight()) - bm.M(16.0f));
        int u0 = p0c.u0(p0c.b5, this.H0);
        Paint paint = this.S1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        if (max < bm.m) {
            z = true;
        } else {
            z = false;
        }
        gn gnVar = this.d2;
        int Y1 = bm.Y1(gnVar.e(z), max, 0);
        RectF rectF = bm.P;
        rectF.set(this.s0, Y1, this.b.getWidth() - this.s0, bm.M(14.0f) + this.b.getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.P1.setText("");
            bm.r(this.m2);
            ArrayList arrayList = this.X1;
            arrayList.clear();
            arrayList.addAll(vo0.f(this.h2.id));
            e1(false, false);
            e1(true, true);
        }
    }

    public final void V0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.Z1;
            hashMap.putAll((Map) pair.first);
            this.a2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new b13(this, (byte) 1));
        }
        if (this.i2 == 3) {
            e1(true, true);
            a1(true);
        }
    }

    @Override
    public final void W(Configuration configuration) {
        d1(false, true);
    }

    public final void W0(int i, String str, boolean z) {
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        String country;
        TLRPC.Chat chat = this.h2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                nda ndaVar = new nda(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
                if (wi6.D0().B != null) {
                    country = wi6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tLMethod_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tLMethod_help_getCountriesList, new tf(ndaVar, (byte) 4));
                return;
            }
            long j = chat.id;
            mda mdaVar = new mda(this, (byte) 1);
            pk7 u1 = pk7.u1(znc.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(znc.t0);
            TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
            tLMethod_contacts_search.q = str;
            tLMethod_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tLMethod_contacts_search, new ig7(u1, j, mdaVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        nda ndaVar2 = new nda(this, z, (byte) 0);
        pk7 u12 = pk7.u1(znc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(znc.t0);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = u12.h1(j2);
        if (str == null) {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsRecent();
        } else {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        }
        tLMethod_channels_getParticipants.filter = tL_channelParticipantsSearch;
        if (str == null) {
            str = "";
        }
        tL_channelParticipantsSearch.q = str;
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 50;
        connectionsManager3.sendRequest(tLMethod_channels_getParticipants, new km(u12, ndaVar2, (byte) 2));
    }

    public final void Y0(int i, ArrayList arrayList) {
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
                arrayList2.addAll(vo0.f(this.h2.id));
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
        oda odaVar = this.P1;
        odaVar.setText("");
        odaVar.d.b(false);
        odaVar.b(false, hashSet2, new kda(this, (byte) 5), this.b2);
        f1();
        e1(false, true);
        this.R1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        ko0 ko0Var;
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
                        jo0 jo0Var = this.l2;
                        if (jo0Var != null) {
                            jo0Var.c.h1.E(0);
                            hp0 hp0Var = jo0Var.a;
                            ArrayList arrayList3 = hp0Var.V1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            hp0Var.b1(false, true);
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
                jo0 jo0Var2 = this.l2;
                if (jo0Var2 != null) {
                    jo0Var2.c.h1.E(0);
                    hp0 hp0Var2 = jo0Var2.a;
                    ArrayList arrayList5 = hp0Var2.T1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    hp0Var2.b1(!ko0Var.d, true);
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
            jo0 jo0Var3 = this.l2;
            if (jo0Var3 != null) {
                jo0Var3.c.h1.E(0);
                hp0 hp0Var3 = jo0Var3.a;
                ArrayList arrayList7 = hp0Var3.U1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = wo0.w;
                    hp0Var3.Z1 = 0;
                } else {
                    int i3 = wo0.w;
                    hp0Var3.Z1 = 1;
                }
                hp0Var3.e2 = 0;
                hp0Var3.b1(false, true);
                hp0Var3.a1(true);
                hp0Var3.S0();
            }
        }
    }

    public final void a1(boolean z) {
        bi9 bi9Var = this.j1;
        if (z) {
            ec6 ec6Var = new ec6(getContext(), 2, 0.6f);
            ec6Var.a = 1;
            ec6Var.p = bm.M(38.0f);
            bi9Var.getLayoutManager().v0(ec6Var);
            return;
        }
        bi9Var.B0(0);
    }

    public final void b1() {
        String M0;
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = wi6.G((int) vo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = wi6.G((int) vo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = wi6.M0(2131753259, null);
        }
        jo0 jo0Var = this.l2;
        if (jo0Var != null) {
            new j41(jo0Var.c.c, jo0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void c1(boolean z) {
        String M0;
        l61 l61Var = this.O1;
        boolean z2 = false;
        l61Var.setShowZero(false);
        byte b = this.i2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = wi6.M0(2131745536, null);
            }
        } else {
            M0 = wi6.M0(2131753276, null);
        }
        l61Var.i(M0, z, true);
        HashSet hashSet = this.V1;
        l61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        l61Var.setEnabled(z2);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        jda jdaVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = wi6.M0(2131749241, null);
            ida idaVar = new ida(9, false);
            idaVar.h = (byte) 1;
            idaVar.i = 2131231885;
            idaVar.f = M0;
            arrayList2.add(idaVar);
        }
        ida idaVar2 = new ida(10, false);
        ec5 ec5Var = this.Q1;
        idaVar2.p = ec5Var;
        arrayList2.add(idaVar2);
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
                    if (TextUtils.isEmpty(this.e2) || X0(tL_help_country, bm.M3(this.e2).toLowerCase())) {
                        i += bm.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        ida idaVar3 = new ida(6, true);
                        idaVar3.e = tL_help_country;
                        idaVar3.j = contains;
                        arrayList4.add(idaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    ida idaVar4 = new ida(7, false);
                    idaVar4.f = upperCase;
                    arrayList2.add(idaVar4);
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
            boolean contains2 = hashSet.contains(Long.valueOf(qi3.m(inputPeer)));
            ida idaVar5 = new ida(3, true);
            idaVar5.d = inputPeer;
            idaVar5.c = null;
            idaVar5.j = contains2;
            arrayList2.add(idaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ida(5, false));
            i += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i);
        ida idaVar6 = new ida(-1, false);
        idaVar6.k = max;
        arrayList2.add(idaVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            ec5Var.a(wi6.M0(2131743107, null), new lda(this, (byte) 0));
        } else if (z) {
            ec5Var.setRightText(null);
        } else {
            mj mjVar = ec5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
        if (z2 && (jdaVar = this.f2) != null) {
            if (z) {
                jdaVar.E(arrayList, arrayList2);
            } else {
                jdaVar.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        go0 go0Var = this.j2;
        if (go0Var != null) {
            go0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
                if (childAt instanceof aea) {
                    int U = RecyclerView.U(childAt) - 1;
                    if (U >= 0) {
                        ArrayList arrayList = this.U1;
                        if (U < arrayList.size()) {
                            aea aeaVar = (aea) childAt;
                            aeaVar.c(((ida) arrayList.get(U)).j, z);
                            aeaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof rda) {
                    rda rdaVar = (rda) childAt;
                    rdaVar.c(this.V1.contains(Long.valueOf(rdaVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                c1(z);
                return;
            }
        }
    }

    public final void f1() {
        String str;
        String H;
        byte b = this.i2;
        ec5 ec5Var = this.Q1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = wi6.G((int) vo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    ec5Var.setLayerHeight(1);
                }
            } else {
                H = wi6.G((int) vo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                ec5Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.h2;
            if (bf2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = wi6.H(',', str, Math.max(0, this.f2.F(chat) - 1));
            ec5Var.setLayerHeight(32);
        }
        ec5Var.setText(H);
    }
}
