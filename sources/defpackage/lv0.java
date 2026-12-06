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
public final class lv0 implements mkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lv0(uw0 uw0Var, sw0 sw0Var, String str, su0 su0Var, String str2) {
        this.a = (byte) 0;
        this.b = uw0Var;
        this.e = sw0Var;
        this.c = str;
        this.f = su0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        gw1 gw1Var;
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
                uw0 uw0Var = (uw0) obj6;
                sw0 sw0Var = (sw0) obj5;
                String str2 = (String) obj4;
                su0 su0Var = (su0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    uw0Var.u(sw0Var, "secure_storage_failed", uw0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    su0Var.j(str4);
                    uw0Var.u(sw0Var, "secure_storage_key_restored", uw0.y("req_id", str2, "value", (String) su0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    uw0Var.u(sw0Var, "secure_storage_failed", uw0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                ul.e3(new ge7((uw0) obj6, (File) obj, (wd) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                ul.e3(new ge7((dh1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (kg1) obj3, (byte) 6));
                return;
            case 3:
                final gw1 gw1Var2 = (gw1) obj6;
                qd2 qd2Var = (qd2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = gw1Var2.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                sy5 L = sy5.L(gw1Var2, qd2Var);
                o1a o1aVar = new o1a(gw1Var2.getParentActivity(), gw1Var2.Da);
                L.p = new kn1(o1aVar, (byte) 1);
                yt ytVar = new yt(gw1Var2, user, str5, (byte) 8);
                sy5 M = L.M();
                M.b(2131231246, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, fg6.M0(2131751675, null), new to1(gw1Var2, L, str5, (byte) 1), false);
                M.b(2131231787, fg6.M0(2131754368, null), new ys0(ytVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !gw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, fg6.M0(2131754370, null), new f20(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, fg6.M0(2131748854, null), new pm1(gw1Var2, str5, (byte) 6), false);
                    L.b(2131232093, fg6.M0(2131743116, null), new pm1(gw1Var2, str5, (byte) 7), false);
                    L.b(2131232111, fg6.M0(2131751718, null), new pm1(gw1Var2, str5, (byte) 8), false);
                    L.k();
                    L.p(13, -1, fg6.M0(2131747508, null));
                } else {
                    L.b(2131232121, fg6.M0(2131745274, null), new vo1(gw1Var2, user, (byte) 0), false);
                    if (!ijc.D(user)) {
                        L.b(2131232091, fg6.M0(2131743115, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                gw1 gw1Var3 = gw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        xsc.m(user, false, z, gw1Var3.getParentActivity(), userFull2, gw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        xsc.m(user, true, z2, gw1Var3.getParentActivity(), userFull3, gw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, fg6.M0(2131743205, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                gw1 gw1Var3 = gw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        xsc.m(user, false, z, gw1Var3.getParentActivity(), userFull2, gw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        xsc.m(user, true, z2, gw1Var3.getParentActivity(), userFull3, gw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, fg6.M0(2131743116, null), new pm1(gw1Var2, str5, (byte) 4), false);
                    L.b(2131232111, fg6.M0(2131751718, null), new pm1(gw1Var2, str5, (byte) 5), false);
                    L.k();
                    L.n(user, fg6.M0(2131743140, null), new to1(gw1Var2, o1aVar, user, (byte) 0));
                }
                o1aVar.e(L);
                if (characterStyle instanceof egc) {
                    String url = ((egc) characterStyle).getURL();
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
                    o1aVar.f(qd2Var, characterStyle, spannableString, false);
                } else {
                    o1aVar.f(qd2Var, characterStyle, null, false);
                }
                gw1Var2.showDialog(o1aVar);
                return;
            case 4:
                gw1 gw1Var3 = (gw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                g97 g97Var = (g97) obj3;
                Long l = (Long) obj;
                int i2 = gw1Var3.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    gw1Var = gw1Var3;
                    xj.I(gw1Var3.getParentActivity(), gw1Var3.l6, new gu((Object) gw1Var, (Object) tL_document, obj7, str6, (byte) 3), gw1Var.Da);
                } else {
                    gw1Var = gw1Var3;
                    gw1Var.getSendMessagesHelper().t0(tL_document, str6, gw1Var.l6, gw1Var.F5, gw1Var.m4, null, gw1Var.D5, g97Var, true, 0, 0, false, obj7, gw1Var.X6(), l.longValue(), gw1Var.j7(), gw1Var.y5);
                }
                gw1Var.D7(false);
                gw1Var.a0.j(tL_document);
                gw1Var.a0.setFieldText("");
                return;
            case 5:
                xl3 xl3Var = (xl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((wd) obj5).dismiss();
                xl3Var.getMessagesController().c3(l2, null, 32);
                rl3 rl3Var = xl3Var.E2;
                xl3Var.removeSelfFromStack();
                ((nj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (rl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(fk7.a(-l2.longValue(), 0L));
                    rl3Var.s(xl3Var, arrayList, null, false, xl3Var.L2, xl3Var.M2, xl3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                w34 w34Var = ((v34) obj6).a;
                String str7 = w34Var.w;
                ArrayList arrayList5 = w34Var.r;
                ArrayList arrayList6 = w34Var.h;
                ArrayList arrayList7 = w34Var.s;
                w44 w44Var = w34Var.G;
                j34 j34Var = w44Var.Q;
                if (((String) obj4).equals(str7)) {
                    w44Var.W.d(false);
                    w34Var.E = true;
                    ie9 adapter = j34Var.getAdapter();
                    w34 w34Var2 = w44Var.T;
                    if (adapter != w34Var2) {
                        j34Var.setAdapter(w34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(w34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        p34 p34Var = (p34) obj8;
                        if (longSparseIntArray.indexOfKey(p34Var.c.id) < 0) {
                            longSparseIntArray.append(p34Var.c.id, 1);
                            arrayList7.add(p34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        p34 p34Var2 = (p34) obj9;
                        if (longSparseIntArray.indexOfKey(p34Var2.c.id) < 0) {
                            longSparseIntArray.append(p34Var2.c.id, 1);
                            arrayList7.add(p34Var2);
                        }
                    }
                    w34Var.f();
                    return;
                }
                return;
            case 7:
                mp7 mp7Var = (mp7) obj4;
                nvb nvbVar = (nvb) obj2;
                jp1 jp1Var = (jp1) obj3;
                String str8 = (String) obj;
                ((u95) obj6).d = false;
                ((g61) obj5).setLoading(false);
                if (str8 != null) {
                    h41.d0(str8, mp7Var.E, nvbVar);
                }
                jp1Var.run();
                return;
            case 8:
                m2b m2bVar = (m2b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                c61[] c61VarArr = (c61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new vya(m2bVar.getContext(), m2bVar.H0, m2bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    m2bVar.p2(c61VarArr[0], fg6.a0(null, null, 2131749997, ec.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                k0c k0cVar = (k0c) obj4;
                f6d f6dVar = (f6d) obj2;
                mkc mkcVar = (mkc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                k0c.a((j0c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    j0c d = k0c.d(k0cVar, "parseJSON");
                    try {
                        f6dVar.c = f6dVar.i(f6dVar.a, jSONObject);
                    } catch (Exception e2) {
                        k0c.c(k0cVar, "error: " + e2);
                        if4.g(e2, true);
                    }
                    k0c.a(d);
                    mkcVar.a(f6dVar);
                    TLRPC.TL_webPage tL_webPage = f6dVar.c;
                    if (tL_webPage != null) {
                        f6d.e.put(tL_webPage, f6dVar);
                    }
                    k0c.b(k0cVar);
                    return;
                }
                return;
        }
    }

    public lv0(v34 v34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = v34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public lv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
