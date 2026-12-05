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
public final class gv0 implements fkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public gv0(pw0 pw0Var, nw0 nw0Var, String str, nu0 nu0Var, String str2) {
        this.a = (byte) 0;
        this.b = pw0Var;
        this.e = nw0Var;
        this.c = str;
        this.f = nu0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        bw1 bw1Var;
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
                pw0 pw0Var = (pw0) obj6;
                nw0 nw0Var = (nw0) obj5;
                String str2 = (String) obj4;
                nu0 nu0Var = (nu0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    pw0Var.u(nw0Var, "secure_storage_failed", pw0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    nu0Var.j(str4);
                    pw0Var.u(nw0Var, "secure_storage_key_restored", pw0.y("req_id", str2, "value", (String) nu0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    pw0Var.u(nw0Var, "secure_storage_failed", pw0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                pl.e3(new nd7((pw0) obj6, (File) obj, (qd) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                pl.e3(new nd7((xg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (eg1) obj3, (byte) 6));
                return;
            case 3:
                final bw1 bw1Var2 = (bw1) obj6;
                ld2 ld2Var = (ld2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = bw1Var2.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                ny5 L = ny5.L(bw1Var2, ld2Var);
                d1a d1aVar = new d1a(bw1Var2.getParentActivity(), bw1Var2.Da);
                L.p = new en1(d1aVar, (byte) 1);
                tt ttVar = new tt(bw1Var2, user, str5, (byte) 8);
                ny5 M = L.M();
                M.b(2131231246, ag6.M0(2131753741, null), new oo1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, ag6.M0(2131751674, null), new no1(bw1Var2, L, str5, (byte) 1), false);
                M.b(2131231787, ag6.M0(2131754368, null), new ts0(ttVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !bw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, ag6.M0(2131754370, null), new a20(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, ag6.M0(2131748853, null), new jm1(bw1Var2, str5, (byte) 6), false);
                    L.b(2131232093, ag6.M0(2131743115, null), new jm1(bw1Var2, str5, (byte) 7), false);
                    L.b(2131232111, ag6.M0(2131751717, null), new jm1(bw1Var2, str5, (byte) 8), false);
                    L.k();
                    L.p(13, -1, ag6.M0(2131747507, null));
                } else {
                    L.b(2131232121, ag6.M0(2131745273, null), new po1(bw1Var2, user, (byte) 0), false);
                    if (!bjc.D(user)) {
                        L.b(2131232091, ag6.M0(2131743114, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                bw1 bw1Var3 = bw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        psc.m(user, false, z, bw1Var3.getParentActivity(), userFull2, bw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        psc.m(user, true, z2, bw1Var3.getParentActivity(), userFull3, bw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, ag6.M0(2131743204, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                bw1 bw1Var3 = bw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        psc.m(user, false, z, bw1Var3.getParentActivity(), userFull2, bw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        psc.m(user, true, z2, bw1Var3.getParentActivity(), userFull3, bw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, ag6.M0(2131743115, null), new jm1(bw1Var2, str5, (byte) 4), false);
                    L.b(2131232111, ag6.M0(2131751717, null), new jm1(bw1Var2, str5, (byte) 5), false);
                    L.k();
                    L.n(user, ag6.M0(2131743139, null), new no1(bw1Var2, d1aVar, user, (byte) 0));
                }
                d1aVar.e(L);
                if (characterStyle instanceof xfc) {
                    String url = ((xfc) characterStyle).getURL();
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
                    d1aVar.f(ld2Var, characterStyle, spannableString, false);
                } else {
                    d1aVar.f(ld2Var, characterStyle, null, false);
                }
                bw1Var2.showDialog(d1aVar);
                return;
            case 4:
                bw1 bw1Var3 = (bw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                a97 a97Var = (a97) obj3;
                Long l = (Long) obj;
                int i2 = bw1Var3.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    bw1Var = bw1Var3;
                    rj.I(bw1Var3.getParentActivity(), bw1Var3.l6, new bu((Object) bw1Var, (Object) tL_document, obj7, str6, (byte) 3), bw1Var.Da);
                } else {
                    bw1Var = bw1Var3;
                    bw1Var.getSendMessagesHelper().t0(tL_document, str6, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, bw1Var.D5, a97Var, true, 0, 0, false, obj7, bw1Var.X6(), l.longValue(), bw1Var.j7(), bw1Var.y5);
                }
                bw1Var.D7(false);
                bw1Var.a0.j(tL_document);
                bw1Var.a0.setFieldText("");
                return;
            case 5:
                rl3 rl3Var = (rl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((qd) obj5).dismiss();
                rl3Var.getMessagesController().c3(l2, null, 32);
                ll3 ll3Var = rl3Var.E2;
                rl3Var.removeSelfFromStack();
                ((hj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ll3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zj7.a(-l2.longValue(), 0L));
                    ll3Var.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                s34 s34Var = ((r34) obj6).a;
                String str7 = s34Var.w;
                ArrayList arrayList5 = s34Var.r;
                ArrayList arrayList6 = s34Var.h;
                ArrayList arrayList7 = s34Var.s;
                s44 s44Var = s34Var.G;
                f34 f34Var = s44Var.Q;
                if (((String) obj4).equals(str7)) {
                    s44Var.W.d(false);
                    s34Var.E = true;
                    yd9 adapter = f34Var.getAdapter();
                    s34 s34Var2 = s44Var.T;
                    if (adapter != s34Var2) {
                        f34Var.setAdapter(s34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(s34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        l34 l34Var = (l34) obj8;
                        if (longSparseIntArray.indexOfKey(l34Var.c.id) < 0) {
                            longSparseIntArray.append(l34Var.c.id, 1);
                            arrayList7.add(l34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        l34 l34Var2 = (l34) obj9;
                        if (longSparseIntArray.indexOfKey(l34Var2.c.id) < 0) {
                            longSparseIntArray.append(l34Var2.c.id, 1);
                            arrayList7.add(l34Var2);
                        }
                    }
                    s34Var.f();
                    return;
                }
                return;
            case 7:
                gp7 gp7Var = (gp7) obj4;
                hvb hvbVar = (hvb) obj2;
                dp1 dp1Var = (dp1) obj3;
                String str8 = (String) obj;
                ((o95) obj6).d = false;
                ((b61) obj5).setLoading(false);
                if (str8 != null) {
                    c41.d0(str8, gp7Var.E, hvbVar);
                }
                dp1Var.run();
                return;
            case 8:
                d2b d2bVar = (d2b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                x51[] x51VarArr = (x51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new mya(d2bVar.getContext(), d2bVar.H0, d2bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    d2bVar.p2(x51VarArr[0], ag6.a0(null, null, 2131749996, cc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                d0c d0cVar = (d0c) obj4;
                y5d y5dVar = (y5d) obj2;
                fkc fkcVar = (fkc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                d0c.a((c0c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    c0c d = d0c.d(d0cVar, "parseJSON");
                    try {
                        y5dVar.c = y5dVar.i(y5dVar.a, jSONObject);
                    } catch (Exception e2) {
                        d0c.c(d0cVar, "error: " + e2);
                        ef4.g(e2, true);
                    }
                    d0c.a(d);
                    fkcVar.a(y5dVar);
                    TLRPC.TL_webPage tL_webPage = y5dVar.c;
                    if (tL_webPage != null) {
                        y5d.e.put(tL_webPage, y5dVar);
                    }
                    d0c.b(d0cVar);
                    return;
                }
                return;
        }
    }

    public gv0(r34 r34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = r34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public gv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
