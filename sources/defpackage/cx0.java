package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class cx0 implements cxc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cx0(ly0 ly0Var, iy0 iy0Var, String str, jw0 jw0Var, String str2) {
        this.a = (byte) 0;
        this.b = ly0Var;
        this.e = iy0Var;
        this.c = str;
        this.f = jw0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        wx1 wx1Var;
        byte b = this.a;
        String str = "";
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        int i = 0;
        switch (b) {
            case 0:
                ly0 ly0Var = (ly0) obj6;
                iy0 iy0Var = (iy0) obj5;
                String str2 = (String) obj4;
                jw0 jw0Var = (jw0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    ly0Var.u(iy0Var, "secure_storage_failed", ly0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    jw0Var.j(str4);
                    ly0Var.u(iy0Var, "secure_storage_key_restored", ly0.y("req_id", str2, "value", (String) jw0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    ly0Var.u(iy0Var, "secure_storage_failed", ly0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                cn.g3(new ol7((ly0) obj6, (File) obj, (ef) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                cn.g3(new ol7((yi1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (gi1) obj3, (byte) 6));
                return;
            case 3:
                final wx1 wx1Var2 = (wx1) obj6;
                dg2 dg2Var = (dg2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = wx1Var2.getMessagesController().c2(user.id);
                } else {
                    userFull = null;
                }
                d76 L = d76.L(wx1Var2, dg2Var);
                qba qbaVar = new qba(wx1Var2.getParentActivity(), wx1Var2.Ma);
                L.p = new dp1(qbaVar, (byte) 1);
                se seVar = new se(wx1Var2, user, str5, (byte) 9);
                d76 M = L.M();
                M.b(2131231249, uo6.M0(2131753710, null), new wq1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, uo6.M0(2131751640, null), new jy0(wx1Var2, L, str5), false);
                M.b(2131231793, uo6.M0(2131754368, null), new xq1(seVar, (byte) 0), false);
                if (tL_contact == null && (user == null || !wx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232114, uo6.M0(2131754370, null), new u30(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231849, uo6.M0(2131748749, null), new ho1(wx1Var2, str5, (byte) 8), false);
                    L.b(2131232100, uo6.M0(2131742968, null), new ho1(wx1Var2, str5, (byte) 9), false);
                    L.b(2131232118, uo6.M0(2131751683, null), new ho1(wx1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, uo6.M0(2131747398, null));
                } else {
                    L.b(2131232128, uo6.M0(2131745157, null), new yq1(wx1Var2, user, (byte) 0), false);
                    if (!lvc.D(user)) {
                        L.b(2131232098, uo6.M0(2131742967, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                wx1 wx1Var3 = wx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        t6d.m(user, false, z, wx1Var3.getParentActivity(), userFull2, wx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        t6d.m(user, true, z2, wx1Var3.getParentActivity(), userFull3, wx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, uo6.M0(2131743057, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                wx1 wx1Var3 = wx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        t6d.m(user, false, z, wx1Var3.getParentActivity(), userFull2, wx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        t6d.m(user, true, z2, wx1Var3.getParentActivity(), userFull3, wx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, uo6.M0(2131742968, null), new ho1(wx1Var2, str5, (byte) 6), false);
                    L.b(2131232118, uo6.M0(2131751683, null), new ho1(wx1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(user, uo6.M0(2131742992, null), new jy0(wx1Var2, qbaVar, user, (byte) 28));
                }
                qbaVar.e(L);
                if (characterStyle instanceof esc) {
                    String url = ((esc) characterStyle).getURL();
                    if (url != null) {
                        str = url;
                    }
                    String trim = str.trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, 204).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    qbaVar.f(dg2Var, characterStyle, spannableString, false);
                } else {
                    qbaVar.f(dg2Var, characterStyle, null, false);
                }
                wx1Var2.showDialog(qbaVar);
                return;
            case 4:
                wx1 wx1Var3 = (wx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                mh7 mh7Var = (mh7) obj3;
                Long l = (Long) obj;
                int i2 = wx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    wx1Var = wx1Var3;
                    el.I(wx1Var3.getParentActivity(), wx1Var3.p6, new ov((Object) wx1Var, (Object) tL_document, obj7, str6, (byte) 3), wx1Var.Ma);
                } else {
                    wx1Var = wx1Var3;
                    wx1Var.getSendMessagesHelper().t0(tL_document, str6, wx1Var.p6, wx1Var.J5, wx1Var.q4, null, wx1Var.H5, mh7Var, true, 0, 0, false, obj7, wx1Var.e7(), l.longValue(), wx1Var.q7(), wx1Var.C5);
                }
                wx1Var.J7(false);
                wx1Var.e0.k(tL_document);
                wx1Var.e0.setFieldText("");
                return;
            case 5:
                eq3 eq3Var = (eq3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((ef) obj5).dismiss();
                eq3Var.getMessagesController().g3(l2, null, 32);
                yp3 yp3Var = eq3Var.H2;
                eq3Var.removeSelfFromStack();
                ((jl1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (yp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ps7.a(-l2.longValue(), 0L));
                    yp3Var.t(eq3Var, arrayList, null, false, eq3Var.O2, eq3Var.P2, eq3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                n84 n84Var = ((m84) obj6).a;
                String str7 = n84Var.w;
                ArrayList arrayList5 = n84Var.r;
                ArrayList arrayList6 = n84Var.h;
                ArrayList arrayList7 = n84Var.s;
                n94 n94Var = n84Var.J;
                a84 a84Var = n94Var.T;
                if (((String) obj4).equals(str7)) {
                    n94Var.c0.d(false);
                    n84Var.H = true;
                    zn9 adapter = a84Var.getAdapter();
                    n84 n84Var2 = n94Var.W;
                    if (adapter != n84Var2) {
                        a84Var.setAdapter(n84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(n84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        g84 g84Var = (g84) obj8;
                        if (longSparseIntArray.indexOfKey(g84Var.c.id) < 0) {
                            longSparseIntArray.append(g84Var.c.id, 1);
                            arrayList7.add(g84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        g84 g84Var2 = (g84) obj9;
                        if (longSparseIntArray.indexOfKey(g84Var2.c.id) < 0) {
                            longSparseIntArray.append(g84Var2.c.id, 1);
                            arrayList7.add(g84Var2);
                        }
                    }
                    n84Var.f();
                    return;
                }
                return;
            case 7:
                jy7 jy7Var = (jy7) obj4;
                z6c z6cVar = (z6c) obj2;
                br1 br1Var = (br1) obj3;
                String str8 = (String) obj;
                ((oh5) obj6).d = false;
                ((d81) obj5).setLoading(false);
                if (str8 != null) {
                    b61.d0(str8, jy7Var.H, z6cVar);
                }
                br1Var.run();
                return;
            case 8:
                ndb ndbVar = (ndb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                z71[] z71VarArr = (z71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new q9b(ndbVar.getContext(), ndbVar.K0, ndbVar.a, starGift.title, arrayList8, false).show();
                } else {
                    ndbVar.x2(z71VarArr[0], uo6.a0(null, null, 2131749923, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                gcc gccVar = (gcc) obj4;
                jkd jkdVar = (jkd) obj2;
                cxc cxcVar = (cxc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                gcc.a((fcc) obj6);
                if (!((boolean[]) obj5)[0]) {
                    fcc d = gcc.d(gccVar, "parseJSON");
                    try {
                        jkdVar.c = jkdVar.i(jkdVar.a, jSONObject);
                    } catch (Exception e2) {
                        gcc.c(gccVar, "error: " + e2);
                        rk4.g(e2, true);
                    }
                    gcc.a(d);
                    cxcVar.a(jkdVar);
                    TLRPC.TL_webPage tL_webPage = jkdVar.c;
                    if (tL_webPage != null) {
                        jkd.e.put(tL_webPage, jkdVar);
                    }
                    gcc.b(gccVar);
                    return;
                }
                return;
        }
    }

    public cx0(m84 m84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = m84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public cx0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
