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
public final class fka extends j11 {
    public final d81 R1;
    public final eka S1;
    public final rh5 T1;
    public final ika U1;
    public final Paint V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final HashSet Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final HashMap c2;
    public final ArrayList d2;
    public final ArrayList e2;
    public final LinkedHashMap f2;
    public final io g2;
    public String h2;
    public yja i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public xp0 m2;
    public int n2;
    public aq0 o2;
    public final vj7 p2;

    public fka(e eVar, long j) {
        super(eVar, false);
        this.V1 = new Paint(1);
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        this.Y1 = new HashSet();
        this.Z1 = new HashSet();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new HashMap();
        this.d2 = new ArrayList();
        this.e2 = new ArrayList();
        this.f2 = new LinkedHashMap();
        this.j2 = cn.M(134.0f);
        this.p2 = new vj7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = cq7.w1(this.a).O0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        k93 k93Var = k93.h;
        this.g2 = new io(viewGroup, 0L, 350L, k93Var);
        ika ikaVar = new ika(getContext(), this.K0);
        this.U1 = ikaVar;
        ikaVar.setOnCloseClickListener(new zja(this, (byte) 7));
        ikaVar.setText(F0());
        ikaVar.setCloseImageVisible(true);
        ikaVar.f.c(false, 0.0f);
        eka ekaVar = new eka(this, getContext(), this.K0);
        this.S1 = ekaVar;
        int i = d7c.b5;
        f8c.h(i, this.K0, ekaVar);
        ekaVar.setOnSearchTextChange(new bka(this, (byte) 0));
        this.T1 = new rh5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(ikaVar, eff.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(ekaVar, eff.f(-2.0f, -1, 55, i3, 0, i3, 0));
        zt0 zt0Var = new zt0(getContext(), this.K0, (un9) null);
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        f8c.h(i, this.K0, zt0Var);
        d81 d81Var = new d81(this.K0, getContext(), true);
        this.R1 = d81Var;
        d81Var.setOnClickListener(new aka(this, (byte) 1));
        zt0Var.addView(d81Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(zt0Var, eff.f(-2.0f, -1, 87, i4, 0, i4, 0));
        yja yjaVar = this.i2;
        un9 un9Var = this.m1;
        yjaVar.n = arrayList;
        yjaVar.f = un9Var;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(60.0f));
        this.m1.l(new wj7(this, (byte) 23));
        this.m1.setOnItemClickListener(new cka(this, (byte) 0));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93Var);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new mt(this, (byte) 11));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (k09.B(tL_help_country)) {
                String lowerCase = cn.M3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !hd9.s(" ", str, lowerCase)) {
                    String lowerCase2 = cn.M3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || hd9.s(" ", str, lowerCase2)) {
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
    public final tn9 C0(un9 un9Var) {
        yja yjaVar = new yja(this.K0, getContext(), true);
        this.i2 = yjaVar;
        return yjaVar;
    }

    @Override
    public final void D() {
        super.D();
        cn.r(this.p2);
    }

    @Override
    public final CharSequence F0() {
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return uo6.M0(2131753243, null);
            }
            return uo6.M0(2131753558, null);
        }
        return uo6.M0(2131749369, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        eka ekaVar;
        boolean z;
        this.n2 = i;
        ika ikaVar = this.U1;
        ikaVar.setTranslationY(Math.max(i, (((ikaVar.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + cn.m));
        float translationY = ikaVar.getTranslationY() + ikaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((ekaVar.getMeasuredHeight() + ikaVar.getMeasuredHeight()) - cn.M(16.0f));
        int u0 = d7c.u0(d7c.b5, this.K0);
        Paint paint = this.V1;
        paint.setColor(u0);
        int max = Math.max(0, i);
        if (max < cn.m) {
            z = true;
        } else {
            z = false;
        }
        io ioVar = this.g2;
        int Y1 = cn.Y1(ioVar.e(z), max, 0);
        RectF rectF = cn.P;
        rectF.set(this.v0, Y1, this.b.getWidth() - this.v0, cn.M(14.0f) + this.b.getHeight());
        float M = (1.0f - ioVar.c) * cn.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void U0() {
        if (!TextUtils.isEmpty(this.h2)) {
            this.h2 = null;
            this.S1.setText("");
            cn.r(this.p2);
            ArrayList arrayList = this.a2;
            arrayList.clear();
            arrayList.addAll(mq0.f(this.k2.id));
            e1(false, false);
            e1(true, true);
        }
    }

    public final void V0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.c2;
            hashMap.putAll((Map) pair.first);
            this.d2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new j33(this, (byte) 1));
        }
        if (this.l2 == 3) {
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
        TLRPC.Chat chat = this.k2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                dka dkaVar = new dka(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
                TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
                if (uo6.D0().B != null) {
                    country = uo6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tLMethod_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tLMethod_help_getCountriesList, new ug(dkaVar, (byte) 4));
                return;
            }
            long j = chat.id;
            bka bkaVar = new bka(this, (byte) 1);
            cq7 w1 = cq7.w1(yuc.w0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yuc.w0);
            TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
            tLMethod_contacts_search.q = str;
            tLMethod_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tLMethod_contacts_search, new rl7(w1, j, bkaVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        dka dkaVar2 = new dka(this, z, (byte) 0);
        cq7 w12 = cq7.w1(yuc.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(yuc.w0);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = w12.j1(j2);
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
        connectionsManager3.sendRequest(tLMethod_channels_getParticipants, new ln(w12, dkaVar2, (byte) 2));
    }

    public final void Y0(int i, ArrayList arrayList) {
        long j;
        this.l2 = i;
        this.h2 = null;
        HashSet hashSet = this.Z1;
        hashSet.clear();
        HashSet hashSet2 = this.Y1;
        hashSet2.clear();
        ArrayList arrayList2 = this.a2;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.f2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(mq0.f(this.k2.id));
            }
        } else {
            arrayList2.addAll(this.b2);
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
        eka ekaVar = this.S1;
        ekaVar.setText("");
        ekaVar.d.b(false);
        ekaVar.b(false, hashSet2, new zja(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        bq0 bq0Var;
        HashSet hashSet = this.Y1;
        if (hashSet.size() != 0 || z) {
            byte b = this.l2;
            LinkedHashMap linkedHashMap = this.f2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.e2;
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
                        aq0 aq0Var = this.o2;
                        if (aq0Var != null) {
                            aq0Var.c.k1.E(0);
                            yq0 yq0Var = aq0Var.a;
                            ArrayList arrayList3 = yq0Var.Y1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            yq0Var.b1(false, true);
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
                aq0 aq0Var2 = this.o2;
                if (aq0Var2 != null) {
                    aq0Var2.c.k1.E(0);
                    yq0 yq0Var2 = aq0Var2.a;
                    ArrayList arrayList5 = yq0Var2.W1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    yq0Var2.b1(!bq0Var.d, true);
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
            aq0 aq0Var3 = this.o2;
            if (aq0Var3 != null) {
                aq0Var3.c.k1.E(0);
                yq0 yq0Var3 = aq0Var3.a;
                ArrayList arrayList7 = yq0Var3.X1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = nq0.w;
                    yq0Var3.c2 = 0;
                } else {
                    int i3 = nq0.w;
                    yq0Var3.c2 = 1;
                }
                yq0Var3.h2 = 0;
                yq0Var3.b1(false, true);
                yq0Var3.a1(true);
                yq0Var3.S0();
            }
        }
    }

    public final void a1(boolean z) {
        un9 un9Var = this.m1;
        if (z) {
            di6 di6Var = new di6(getContext(), 2, 0.6f);
            di6Var.a = 1;
            di6Var.p = cn.M(38.0f);
            un9Var.getLayoutManager().v0(di6Var);
            return;
        }
        un9Var.B0(0);
    }

    public final void b1() {
        String M0;
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = uo6.G((int) mq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = uo6.G((int) mq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = uo6.M0(2131753227, null);
        }
        aq0 aq0Var = this.o2;
        if (aq0Var != null) {
            new b61(aq0Var.c.c, aq0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void c1(boolean z) {
        String M0;
        d81 d81Var = this.R1;
        boolean z2 = false;
        d81Var.setShowZero(false);
        byte b = this.l2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = uo6.M0(2131745508, null);
            }
        } else {
            M0 = uo6.M0(2131753244, null);
        }
        d81Var.i(M0, z, true);
        HashSet hashSet = this.Y1;
        d81Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        d81Var.setEnabled(z2);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        yja yjaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = uo6.M0(2131749211, null);
            xja xjaVar = new xja(9, false);
            xjaVar.h = (byte) 1;
            xjaVar.i = 2131231886;
            xjaVar.f = M0;
            arrayList2.add(xjaVar);
        }
        xja xjaVar2 = new xja(10, false);
        rh5 rh5Var = this.T1;
        xjaVar2.p = rh5Var;
        arrayList2.add(xjaVar2);
        byte b = this.l2;
        HashSet hashSet = this.Y1;
        if (b == 3) {
            ArrayList arrayList3 = this.d2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.c2.get(str)) {
                    if (TextUtils.isEmpty(this.h2) || X0(tL_help_country, cn.M3(this.h2).toLowerCase())) {
                        i += cn.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        xja xjaVar3 = new xja(6, true);
                        xjaVar3.e = tL_help_country;
                        xjaVar3.j = contains;
                        arrayList4.add(xjaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    xja xjaVar4 = new xja(7, false);
                    xjaVar4.f = upperCase;
                    arrayList2.add(xjaVar4);
                    arrayList2.addAll(arrayList4);
                    i = cn.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.a2;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += cn.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(im3.m(inputPeer)));
            xja xjaVar5 = new xja(3, true);
            xjaVar5.d = inputPeer;
            xjaVar5.c = null;
            xjaVar5.j = contains2;
            arrayList2.add(xjaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new xja(5, false));
            i += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i);
        xja xjaVar6 = new xja(-1, false);
        xjaVar6.k = max;
        arrayList2.add(xjaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            rh5Var.a(uo6.M0(2131743079, null), new aka(this, (byte) 0));
        } else if (z) {
            rh5Var.setRightText(null);
        } else {
            nk nkVar = rh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
        if (z2 && (yjaVar = this.i2) != null) {
            if (z) {
                yjaVar.E(arrayList, arrayList2);
            } else {
                yjaVar.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        xp0 xp0Var = this.m2;
        if (xp0Var != null) {
            xp0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i);
                if (childAt instanceof qka) {
                    int U = RecyclerView.U(childAt) - 1;
                    if (U >= 0) {
                        ArrayList arrayList = this.X1;
                        if (U < arrayList.size()) {
                            qka qkaVar = (qka) childAt;
                            qkaVar.c(((xja) arrayList.get(U)).j, z);
                            qkaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof hka) {
                    hka hkaVar = (hka) childAt;
                    hkaVar.c(this.Y1.contains(Long.valueOf(hkaVar.getCountry().default_name.hashCode())), true);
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
        byte b = this.l2;
        rh5 rh5Var = this.T1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = uo6.G((int) mq0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    rh5Var.setLayerHeight(1);
                }
            } else {
                H = uo6.G((int) mq0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                rh5Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.k2;
            if (fh2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = uo6.H(',', str, Math.max(0, this.i2.F(chat) - 1));
            rh5Var.setLayerHeight(32);
        }
        rh5Var.setText(H);
    }
}
