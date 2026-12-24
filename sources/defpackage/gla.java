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
public final class gla extends k11 {
    public final f81 R1;
    public final fla S1;
    public final vh5 T1;
    public final jla U1;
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
    public ala i2;
    public int j2;
    public final TLRPC.Chat k2;
    public byte l2;
    public yp0 m2;
    public int n2;
    public bq0 o2;
    public final kk7 p2;

    public gla(e eVar, long j) {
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
        this.p2 = new kk7(this, (byte) 26);
        this.v0 = 0;
        this.k2 = pq7.v1(this.a).N0(Long.valueOf(-j));
        ((ViewGroup) this.n1.getParent()).removeView(this.n1);
        ViewGroup viewGroup = this.b;
        m93 m93Var = m93.h;
        this.g2 = new io(viewGroup, 0L, 350L, m93Var);
        jla jlaVar = new jla(getContext(), this.K0);
        this.U1 = jlaVar;
        jlaVar.setOnCloseClickListener(new bla(this, (byte) 7));
        jlaVar.setText(F0());
        jlaVar.setCloseImageVisible(true);
        jlaVar.f.c(false, 0.0f);
        fla flaVar = new fla(this, getContext(), this.K0);
        this.S1 = flaVar;
        int i = l8c.b5;
        n9c.h(i, this.K0, flaVar);
        flaVar.setOnSearchTextChange(new dla(this, (byte) 0));
        this.T1 = new vh5(getContext(), this.K0);
        f1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.v0;
        viewGroup2.addView(jlaVar, mgf.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.v0;
        viewGroup3.addView(flaVar, mgf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        au0 au0Var = new au0(getContext(), this.K0, (uo9) null);
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        n9c.h(i, this.K0, au0Var);
        f81 f81Var = new f81(this.K0, getContext(), true);
        this.R1 = f81Var;
        f81Var.setOnClickListener(new cla(this, (byte) 1));
        au0Var.addView(f81Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.v0;
        viewGroup4.addView(au0Var, mgf.f(-2.0f, -1, 87, i4, 0, i4, 0));
        ala alaVar = this.i2;
        uo9 uo9Var = this.m1;
        alaVar.n = arrayList;
        alaVar.f = uo9Var;
        int i5 = this.v0;
        uo9Var.setPadding(i5, 0, i5, cn.M(60.0f));
        this.m1.l(new lk7(this, (byte) 23));
        this.m1.setOnItemClickListener(new wka(this, (byte) 1));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93Var);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new mt(this, (byte) 11));
        e1(false, true);
        W0(1, null, true);
        W0(3, null, true);
    }

    public static boolean X0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (j19.B(tL_help_country)) {
                String lowerCase = cn.M3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !dg9.t(" ", str, lowerCase)) {
                    String lowerCase2 = cn.M3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || dg9.t(" ", str, lowerCase2)) {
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
    public final to9 C0(uo9 uo9Var) {
        ala alaVar = new ala(this.K0, getContext(), true);
        this.i2 = alaVar;
        return alaVar;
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
                return xo6.M0(2131753243, null);
            }
            return xo6.M0(2131753558, null);
        }
        return xo6.M0(2131749366, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        fla flaVar;
        boolean z;
        this.n2 = i;
        jla jlaVar = this.U1;
        jlaVar.setTranslationY(Math.max(i, (((jlaVar.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + cn.m));
        float translationY = jlaVar.getTranslationY() + jlaVar.getMeasuredHeight();
        this.S1.setTranslationY(translationY);
        this.m1.setTranslationY((flaVar.getMeasuredHeight() + jlaVar.getMeasuredHeight()) - cn.M(16.0f));
        int u0 = l8c.u0(l8c.b5, this.K0);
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
            arrayList.addAll(nq0.f(this.k2.id));
            e1(false, false);
            e1(true, true);
        }
    }

    public final void V0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.c2;
            hashMap.putAll((Map) pair.first);
            this.d2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new l33(this, (byte) 1));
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
                ela elaVar = new ela(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
                if (xo6.D0().B != null) {
                    country = xo6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tLMethod_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tLMethod_help_getCountriesList, new ug(elaVar, (byte) 4));
                return;
            }
            long j = chat.id;
            dla dlaVar = new dla(this, (byte) 1);
            pq7 v1 = pq7.v1(hwc.w0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(hwc.w0);
            TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
            tLMethod_contacts_search.q = str;
            tLMethod_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tLMethod_contacts_search, new im7(v1, j, dlaVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        ela elaVar2 = new ela(this, z, (byte) 0);
        pq7 v12 = pq7.v1(hwc.w0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(hwc.w0);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = v12.i1(j2);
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
        connectionsManager3.sendRequest(tLMethod_channels_getParticipants, new ln(v12, elaVar2, (byte) 2));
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
                arrayList2.addAll(nq0.f(this.k2.id));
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
        fla flaVar = this.S1;
        flaVar.setText("");
        flaVar.d.b(false);
        flaVar.b(false, hashSet2, new bla(this, (byte) 5), this.e2);
        f1();
        e1(false, true);
        this.U1.setText(F0());
        c1(false);
        a1(false);
    }

    public final void Z0(boolean z) {
        cq0 cq0Var;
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
                        bq0 bq0Var = this.o2;
                        if (bq0Var != null) {
                            bq0Var.c.k1.E(0);
                            zq0 zq0Var = bq0Var.a;
                            ArrayList arrayList3 = zq0Var.Y1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            zq0Var.b1(false, true);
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
                bq0 bq0Var2 = this.o2;
                if (bq0Var2 != null) {
                    bq0Var2.c.k1.E(0);
                    zq0 zq0Var2 = bq0Var2.a;
                    ArrayList arrayList5 = zq0Var2.W1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    zq0Var2.b1(!cq0Var.d, true);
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
            bq0 bq0Var3 = this.o2;
            if (bq0Var3 != null) {
                bq0Var3.c.k1.E(0);
                zq0 zq0Var3 = bq0Var3.a;
                ArrayList arrayList7 = zq0Var3.X1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = oq0.w;
                    zq0Var3.c2 = 0;
                } else {
                    int i3 = oq0.w;
                    zq0Var3.c2 = 1;
                }
                zq0Var3.h2 = 0;
                zq0Var3.b1(false, true);
                zq0Var3.a1(true);
                zq0Var3.S0();
            }
        }
    }

    public final void a1(boolean z) {
        uo9 uo9Var = this.m1;
        if (z) {
            fi6 fi6Var = new fi6(getContext(), 2, 0.6f);
            fi6Var.a = 1;
            fi6Var.p = cn.M(38.0f);
            uo9Var.getLayoutManager().v0(fi6Var);
            return;
        }
        uo9Var.B0(0);
    }

    public final void b1() {
        String M0;
        byte b = this.l2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = xo6.G((int) nq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = xo6.G((int) nq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = xo6.M0(2131753227, null);
        }
        bq0 bq0Var = this.o2;
        if (bq0Var != null) {
            new d61(bq0Var.c.c, bq0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void c1(boolean z) {
        String M0;
        f81 f81Var = this.R1;
        boolean z2 = false;
        f81Var.setShowZero(false);
        byte b = this.l2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = xo6.M0(2131745505, null);
            }
        } else {
            M0 = xo6.M0(2131753244, null);
        }
        f81Var.i(M0, z, true);
        HashSet hashSet = this.Y1;
        f81Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        f81Var.setEnabled(z2);
    }

    public final void d1(boolean z, boolean z2) {
        int i;
        ala alaVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.l2 == 1) {
            String M0 = xo6.M0(2131749208, null);
            zka zkaVar = new zka(9, false);
            zkaVar.h = (byte) 1;
            zkaVar.i = 2131231886;
            zkaVar.f = M0;
            arrayList2.add(zkaVar);
        }
        zka zkaVar2 = new zka(10, false);
        vh5 vh5Var = this.T1;
        zkaVar2.p = vh5Var;
        arrayList2.add(zkaVar2);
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
                        zka zkaVar3 = new zka(6, true);
                        zkaVar3.e = tL_help_country;
                        zkaVar3.j = contains;
                        arrayList4.add(zkaVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    zka zkaVar4 = new zka(7, false);
                    zkaVar4.f = upperCase;
                    arrayList2.add(zkaVar4);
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
            boolean contains2 = hashSet.contains(Long.valueOf(km3.m(inputPeer)));
            zka zkaVar5 = new zka(3, true);
            zkaVar5.d = inputPeer;
            zkaVar5.c = null;
            zkaVar5.j = contains2;
            arrayList2.add(zkaVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new zka(5, false));
            i += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i);
        zka zkaVar6 = new zka(-1, false);
        zkaVar6.k = max;
        arrayList2.add(zkaVar6);
        if (hashSet.size() > 0 && this.l2 != 3) {
            vh5Var.a(xo6.M0(2131743076, null), new cla(this, (byte) 0));
        } else if (z) {
            vh5Var.setRightText(null);
        } else {
            nk nkVar = vh5Var.b;
            nkVar.c(null, false, true);
            nkVar.setOnClickListener(null);
            nkVar.setVisibility(0);
        }
        if (z2 && (alaVar = this.i2) != null) {
            if (z) {
                alaVar.E(arrayList, arrayList2);
            } else {
                alaVar.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        yp0 yp0Var = this.m2;
        if (yp0Var != null) {
            yp0Var.run();
        }
    }

    public final void e1(boolean z, boolean z2) {
        d1(z, z2);
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
                if (childAt instanceof rla) {
                    int U = RecyclerView.U(childAt) - 1;
                    if (U >= 0) {
                        ArrayList arrayList = this.X1;
                        if (U < arrayList.size()) {
                            rla rlaVar = (rla) childAt;
                            rlaVar.c(((zka) arrayList.get(U)).j, z);
                            rlaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof ila) {
                    ila ilaVar = (ila) childAt;
                    ilaVar.c(this.Y1.contains(Long.valueOf(ilaVar.getCountry().default_name.hashCode())), true);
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
        vh5 vh5Var = this.T1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = xo6.G((int) nq0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    vh5Var.setLayerHeight(1);
                }
            } else {
                H = xo6.G((int) nq0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                vh5Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.k2;
            if (hh2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = xo6.H(',', str, Math.max(0, this.i2.F(chat) - 1));
            vh5Var.setLayerHeight(32);
        }
        vh5Var.setText(H);
    }
}
