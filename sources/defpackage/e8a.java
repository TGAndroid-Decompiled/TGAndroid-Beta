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
public final class e8a extends mz0 {
    public final b61 O1;
    public final d8a P1;
    public final i95 Q1;
    public final h8a R1;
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
    public final um d2;
    public String e2;
    public y7a f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public xn0 j2;
    public int k2;
    public ao0 l2;
    public final a97 m2;

    public e8a(e eVar, long j) {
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
        this.g2 = pl.M(134.0f);
        this.m2 = new a97(this, (byte) 27);
        this.s0 = 0;
        this.h2 = ah7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        k63 k63Var = k63.h;
        this.d2 = new um(viewGroup, 0L, 350L, k63Var);
        h8a h8aVar = new h8a(getContext(), this.H0);
        this.R1 = h8aVar;
        h8aVar.setOnCloseClickListener(new z7a(this, (byte) 7));
        h8aVar.setText(E0());
        h8aVar.setCloseImageVisible(true);
        h8aVar.f.c(false, 0.0f);
        d8a d8aVar = new d8a(this, getContext(), this.H0);
        this.P1 = d8aVar;
        int i = wtb.h5;
        uub.h(i, this.H0, d8aVar);
        d8aVar.setOnSearchTextChange(new b8a(this, (byte) 0));
        this.Q1 = new i95(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(h8aVar, sye.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(d8aVar, sye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        bs0 bs0Var = new bs0(getContext(), this.H0, (mc9) null);
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(10.0f));
        uub.h(i, this.H0, bs0Var);
        b61 b61Var = new b61(this.H0, getContext(), true);
        this.O1 = b61Var;
        b61Var.setOnClickListener(new a8a(this, (byte) 1));
        bs0Var.addView(b61Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(bs0Var, sye.f(-2.0f, -1, 87, i4, 0, i4, 0));
        y7a y7aVar = this.f2;
        mc9 mc9Var = this.j1;
        y7aVar.n = arrayList;
        y7aVar.f = mc9Var;
        int i5 = this.s0;
        mc9Var.setPadding(i5, 0, i5, pl.M(60.0f));
        this.j1.j(new mu7(this, (byte) 20));
        this.j1.setOnItemClickListener(new jk9(this, (byte) 25));
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63Var);
        zd3Var.C = false;
        zd3Var.m = false;
        this.j1.setItemAnimator(zd3Var);
        this.j1.i(new xr(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (op8.A(tL_help_country)) {
                String lowerCase = pl.K3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !ep9.s(" ", str, lowerCase)) {
                    String lowerCase2 = pl.K3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || ep9.s(" ", str, lowerCase2)) {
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
    public final lc9 B0(mc9 mc9Var) {
        y7a y7aVar = new y7a(this.H0, getContext(), true);
        this.f2 = y7aVar;
        return y7aVar;
    }

    @Override
    public final void E() {
        super.E();
        pl.r(this.m2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return qf6.M0(2131753273, null);
            }
            return qf6.M0(2131753588, null);
        }
        return qf6.M0(2131749461, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        d8a d8aVar;
        boolean z;
        this.k2 = i;
        h8a h8aVar = this.R1;
        h8aVar.setTranslationY(Math.max(i, (((h8aVar.getMeasuredHeight() - pl.m) - pl.M(40.0f)) / 2.0f) + pl.m));
        float translationY = h8aVar.getTranslationY() + h8aVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((d8aVar.getMeasuredHeight() + h8aVar.getMeasuredHeight()) - pl.M(16.0f));
        int v0 = wtb.v0(wtb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(v0);
        int max = Math.max(0, i);
        if (max < pl.m) {
            z = true;
        } else {
            z = false;
        }
        um umVar = this.d2;
        int W1 = pl.W1(umVar.d(z), max, 0);
        RectF rectF = pl.P;
        rectF.set(this.s0, W1, this.b.getWidth() - this.s0, pl.M(14.0f) + this.b.getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.P1.setText("");
            pl.r(this.m2);
            ArrayList arrayList = this.X1;
            arrayList.clear();
            arrayList.addAll(mo0.f(this.h2.id));
            d1(false, false);
            d1(true, true);
        }
    }

    public final void U0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.Z1;
            hashMap.putAll((Map) pair.first);
            this.a2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new l03(this, (byte) 1));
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
                c8a c8aVar = new c8a(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
                TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
                if (qf6.D0().B != null) {
                    country = qf6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tL_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tL_help_getCountriesList, new gf(c8aVar, (byte) 4));
                return;
            }
            long j = chat.id;
            b8a b8aVar = new b8a(this, (byte) 1);
            ah7 s1 = ah7.s1(ygc.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(ygc.t0);
            TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
            tL_contacts_search.q = str;
            tL_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tL_contacts_search, new qc7(s1, j, b8aVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        c8a c8aVar2 = new c8a(this, z, (byte) 0);
        ah7 s12 = ah7.s1(ygc.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(ygc.t0);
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
        connectionsManager3.sendRequest(tL_channels_getParticipants, new yl(s12, c8aVar2, (byte) 2));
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
                arrayList2.addAll(mo0.f(this.h2.id));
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
        d8a d8aVar = this.P1;
        d8aVar.setText("");
        d8aVar.d.b(false);
        d8aVar.b(false, hashSet2, new z7a(this, (byte) 5), this.b2);
        e1();
        d1(false, true);
        this.R1.setText(E0());
        b1(false);
        Z0(false);
    }

    public final void Y0(boolean z) {
        bo0 bo0Var;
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
                        ao0 ao0Var = this.l2;
                        if (ao0Var != null) {
                            ao0Var.c.h1.D(0);
                            yo0 yo0Var = ao0Var.a;
                            ArrayList arrayList3 = yo0Var.V1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            yo0Var.a1(false, true);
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
                ao0 ao0Var2 = this.l2;
                if (ao0Var2 != null) {
                    ao0Var2.c.h1.D(0);
                    yo0 yo0Var2 = ao0Var2.a;
                    ArrayList arrayList5 = yo0Var2.T1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yo0Var2.a1(!bo0Var.d, true);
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
            ao0 ao0Var3 = this.l2;
            if (ao0Var3 != null) {
                ao0Var3.c.h1.D(0);
                yo0 yo0Var3 = ao0Var3.a;
                ArrayList arrayList7 = yo0Var3.U1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = no0.w;
                    yo0Var3.Z1 = 0;
                } else {
                    int i3 = no0.w;
                    yo0Var3.Z1 = 1;
                }
                yo0Var3.e2 = 0;
                yo0Var3.a1(false, true);
                yo0Var3.Z0(true);
                yo0Var3.R0();
            }
        }
    }

    public final void Z0(boolean z) {
        mc9 mc9Var = this.j1;
        if (z) {
            y86 y86Var = new y86(getContext(), 2, 0.6f);
            y86Var.a = 1;
            y86Var.p = pl.M(38.0f);
            mc9Var.getLayoutManager().v0(y86Var);
            return;
        }
        mc9Var.z0(0);
    }

    public final void a1() {
        String M0;
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = qf6.G((int) mo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = qf6.G((int) mo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = qf6.M0(2131753257, null);
        }
        ao0 ao0Var = this.l2;
        if (ao0Var != null) {
            new c41(ao0Var.c.c, ao0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void b1(boolean z) {
        String M0;
        b61 b61Var = this.O1;
        boolean z2 = false;
        b61Var.setShowZero(false);
        byte b = this.i2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = qf6.M0(2131745658, null);
            }
        } else {
            M0 = qf6.M0(2131753274, null);
        }
        b61Var.i(M0, z, true);
        HashSet hashSet = this.V1;
        b61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        b61Var.setEnabled(z2);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        y7a y7aVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = qf6.M0(2131749315, null);
            x7a x7aVar = new x7a(9, false);
            x7aVar.h = (byte) 1;
            x7aVar.i = 2131231880;
            x7aVar.f = M0;
            arrayList2.add(x7aVar);
        }
        x7a x7aVar2 = new x7a(10, false);
        i95 i95Var = this.Q1;
        x7aVar2.p = i95Var;
        arrayList2.add(x7aVar2);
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
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, pl.K3(this.e2).toLowerCase())) {
                        i += pl.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        x7a x7aVar3 = new x7a(6, true);
                        x7aVar3.e = tL_help_country;
                        x7aVar3.j = contains;
                        arrayList4.add(x7aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    x7a x7aVar4 = new x7a(7, false);
                    x7aVar4.f = upperCase;
                    arrayList2.add(x7aVar4);
                    arrayList2.addAll(arrayList4);
                    i = pl.M(32.0f) + i;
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
            i += pl.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(vh3.m(inputPeer)));
            x7a x7aVar5 = new x7a(3, true);
            x7aVar5.d = inputPeer;
            x7aVar5.c = null;
            x7aVar5.j = contains2;
            arrayList2.add(x7aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new x7a(5, false));
            i += pl.M(150.0f);
        }
        int max = Math.max(0, ((int) (pl.q.y * 0.6f)) - i);
        x7a x7aVar6 = new x7a(-1, false);
        x7aVar6.k = max;
        arrayList2.add(x7aVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            i95Var.a(qf6.M0(2131743268, null), new a8a(this, (byte) 0));
        } else if (z) {
            i95Var.setRightText(null);
        } else {
            aj ajVar = i95Var.b;
            ajVar.c(null, false, true);
            ajVar.setOnClickListener(null);
            ajVar.setVisibility(0);
        }
        if (z2 && (y7aVar = this.f2) != null) {
            if (z) {
                y7aVar.E(arrayList, arrayList2);
            } else {
                y7aVar.f();
            }
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i);
                if (childAt instanceof p8a) {
                    int S = RecyclerView.S(childAt) - 1;
                    if (S >= 0) {
                        ArrayList arrayList = this.U1;
                        if (S < arrayList.size()) {
                            p8a p8aVar = (p8a) childAt;
                            p8aVar.c(((x7a) arrayList.get(S)).j, z);
                            p8aVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof g8a) {
                    g8a g8aVar = (g8a) childAt;
                    g8aVar.c(this.V1.contains(Long.valueOf(g8aVar.getCountry().default_name.hashCode())), true);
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
        xn0 xn0Var = this.j2;
        if (xn0Var != null) {
            xn0Var.run();
        }
    }

    public final void e1() {
        String str;
        String H;
        byte b = this.i2;
        i95 i95Var = this.Q1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = qf6.G((int) mo0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    i95Var.setLayerHeight(1);
                }
            } else {
                H = qf6.G((int) mo0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                i95Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.h2;
            if (oe2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = qf6.H(',', str, Math.max(0, this.f2.F(chat) - 1));
            i95Var.setLayerHeight(32);
        }
        i95Var.setText(H);
    }
}
