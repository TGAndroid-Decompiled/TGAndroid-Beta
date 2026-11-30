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
public final class hu0 implements ngc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hu0(rv0 rv0Var, pv0 pv0Var, String str, ot0 ot0Var, String str2) {
        this.a = (byte) 0;
        this.b = rv0Var;
        this.e = pv0Var;
        this.c = str;
        this.f = ot0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        String str = "";
        Object obj2 = this.d;
        int i = 0;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                rv0 rv0Var = (rv0) obj6;
                pv0 pv0Var = (pv0) obj5;
                String str2 = (String) obj4;
                ot0 ot0Var = (ot0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    rv0Var.u(pv0Var, "secure_storage_failed", rv0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    ot0Var.j(str4);
                    rv0Var.u(pv0Var, "secure_storage_key_restored", rv0.y("req_id", str2, "value", (String) ot0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    rv0Var.u(pv0Var, "secure_storage_failed", rv0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                hl.d3(new ib7((rv0) obj6, (File) obj, (id) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                hl.d3(new ib7((yf1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (ff1) obj3, (byte) 6));
                return;
            case 3:
                final cv1 cv1Var = (cv1) obj6;
                fc2 fc2Var = (fc2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = cv1Var.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                jw5 L = jw5.L(cv1Var, fc2Var);
                dy9 dy9Var = new dy9(cv1Var.getParentActivity(), cv1Var.Da);
                L.p = new fm1(dy9Var, (byte) 1);
                ft ftVar = new ft(cv1Var, user, str5, (byte) 8);
                jw5 M = L.M();
                M.b(2131231246, xd6.M0(2131753741, null), new xn1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, xd6.M0(2131751674, null), new qn1(cv1Var, L, str5, (byte) 2), false);
                M.b(2131231787, xd6.M0(2131754368, null), new fv0(ftVar, (byte) 27), false);
                if (tL_contact == null && (user == null || !cv1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, xd6.M0(2131754370, null), new b10(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, xd6.M0(2131748853, null), new jl1(cv1Var, str5, (byte) 8), false);
                    L.b(2131232093, xd6.M0(2131743166, null), new jl1(cv1Var, str5, (byte) 9), false);
                    L.b(2131232111, xd6.M0(2131751717, null), new jl1(cv1Var, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, xd6.M0(2131747552, null));
                } else {
                    L.b(2131232121, xd6.M0(2131745321, null), new yn1(cv1Var, user, (byte) 0), false);
                    if (!jfc.D(user)) {
                        L.b(2131232091, xd6.M0(2131743165, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                cv1 cv1Var2 = cv1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        yoc.m(user, false, z, cv1Var2.getParentActivity(), userFull2, cv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        yoc.m(user, true, z2, cv1Var2.getParentActivity(), userFull3, cv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, xd6.M0(2131743255, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                cv1 cv1Var2 = cv1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        yoc.m(user, false, z, cv1Var2.getParentActivity(), userFull2, cv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        yoc.m(user, true, z2, cv1Var2.getParentActivity(), userFull3, cv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, xd6.M0(2131743166, null), new jl1(cv1Var, str5, (byte) 6), false);
                    L.b(2131232111, xd6.M0(2131751717, null), new jl1(cv1Var, str5, (byte) 7), false);
                    L.k();
                    L.n(user, xd6.M0(2131743190, null), new qn1(cv1Var, dy9Var, user, (byte) 1));
                }
                dy9Var.e(L);
                if (characterStyle instanceof gcc) {
                    String url = ((gcc) characterStyle).getURL();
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
                    dy9Var.f(fc2Var, characterStyle, spannableString, false);
                } else {
                    dy9Var.f(fc2Var, characterStyle, null, false);
                }
                cv1Var.showDialog(dy9Var);
                return;
            case 4:
                cv1 cv1Var2 = (cv1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                w67 w67Var = (w67) obj3;
                Long l = (Long) obj;
                int i2 = cv1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    jj.J(cv1Var2.getParentActivity(), cv1Var2.l6, new ot((Object) cv1Var2, (Object) tL_document2, obj7, str6, (byte) 3), cv1Var2.Da);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    cv1Var2.getSendMessagesHelper().t0(tL_document, str6, cv1Var2.l6, cv1Var2.F5, cv1Var2.m4, null, cv1Var2.D5, w67Var, true, 0, 0, false, obj7, cv1Var2.W6(), l.longValue(), cv1Var2.i7(), cv1Var2.y5);
                }
                cv1Var2.C7(false);
                cv1Var2.a0.j(tL_document);
                cv1Var2.a0.setFieldText("");
                return;
            case 5:
                gk3 gk3Var = (gk3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((id) obj5).dismiss();
                gk3Var.getMessagesController().c3(l2, null, 32);
                ak3 ak3Var = gk3Var.E2;
                gk3Var.removeSelfFromStack();
                ((ii1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ak3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(th7.a(-l2.longValue(), 0L));
                    ak3Var.q(gk3Var, arrayList, null, false, gk3Var.L2, gk3Var.M2, gk3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                a24 a24Var = ((z14) obj6).a;
                String str7 = a24Var.w;
                ArrayList arrayList5 = a24Var.r;
                ArrayList arrayList6 = a24Var.h;
                ArrayList arrayList7 = a24Var.s;
                a34 a34Var = a24Var.G;
                n14 n14Var = a34Var.Q;
                if (((String) obj4).equals(str7)) {
                    a34Var.W.d(false);
                    a24Var.E = true;
                    xa9 adapter = n14Var.getAdapter();
                    a24 a24Var2 = a34Var.T;
                    if (adapter != a24Var2) {
                        n14Var.setAdapter(a24Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(a24Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        t14 t14Var = (t14) obj8;
                        if (longSparseIntArray.indexOfKey(t14Var.c.id) < 0) {
                            longSparseIntArray.append(t14Var.c.id, 1);
                            arrayList7.add(t14Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        t14 t14Var2 = (t14) obj9;
                        if (longSparseIntArray.indexOfKey(t14Var2.c.id) < 0) {
                            longSparseIntArray.append(t14Var2.c.id, 1);
                            arrayList7.add(t14Var2);
                        }
                    }
                    a24Var.f();
                    return;
                }
                return;
            case 7:
                fn7 fn7Var = (fn7) obj4;
                trb trbVar = (trb) obj2;
                co1 co1Var = (co1) obj3;
                String str8 = (String) obj;
                ((n75) obj6).d = false;
                ((d51) obj5).setLoading(false);
                if (str8 != null) {
                    e31.d0(str8, fn7Var.F, trbVar);
                }
                co1Var.run();
                return;
            case 8:
                sya syaVar = (sya) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                z41[] z41VarArr = (z41[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new ava(syaVar.getContext(), syaVar.J0, syaVar.a, starGift.title, arrayList8, false).show();
                } else {
                    syaVar.v2(z41VarArr[0], xd6.a0(null, null, 2131749996, cc.I0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                nwb nwbVar = (nwb) obj4;
                g2d g2dVar = (g2d) obj2;
                ngc ngcVar = (ngc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                nwb.a((mwb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    mwb d = nwb.d(nwbVar, "parseJSON");
                    try {
                        g2dVar.c = g2dVar.i(g2dVar.a, jSONObject);
                    } catch (Exception e2) {
                        nwb.c(nwbVar, "error: " + e2);
                        ed4.g(e2, true);
                    }
                    nwb.a(d);
                    ngcVar.a(g2dVar);
                    TLRPC.TL_webPage tL_webPage = g2dVar.c;
                    if (tL_webPage != null) {
                        g2d.e.put(tL_webPage, g2dVar);
                    }
                    nwb.b(nwbVar);
                    return;
                }
                return;
        }
    }

    public hu0(z14 z14Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = z14Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public hu0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
