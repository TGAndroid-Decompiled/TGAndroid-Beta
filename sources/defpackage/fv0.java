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
public final class fv0 implements pic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fv0(ow0 ow0Var, mw0 mw0Var, String str, mu0 mu0Var, String str2) {
        this.a = (byte) 0;
        this.b = ow0Var;
        this.e = mw0Var;
        this.c = str;
        this.f = mu0Var;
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
                ow0 ow0Var = (ow0) obj6;
                mw0 mw0Var = (mw0) obj5;
                String str2 = (String) obj4;
                mu0 mu0Var = (mu0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    ow0Var.u(mw0Var, "secure_storage_failed", ow0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    mu0Var.j(str4);
                    ow0Var.u(mw0Var, "secure_storage_key_restored", ow0.y("req_id", str2, "value", (String) mu0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    ow0Var.u(mw0Var, "secure_storage_failed", ow0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                ol.d3(new bd7((ow0) obj6, (File) obj, (pd) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                ol.d3(new bd7((xg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (eg1) obj3, (byte) 6));
                return;
            case 3:
                final bw1 bw1Var = (bw1) obj6;
                ld2 ld2Var = (ld2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = bw1Var.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                by5 L = by5.L(bw1Var, ld2Var);
                vz9 vz9Var = new vz9(bw1Var.getParentActivity(), bw1Var.Da);
                L.p = new en1(vz9Var, (byte) 1);
                st stVar = new st(bw1Var, user, str5, (byte) 8);
                by5 M = L.M();
                M.b(2131231246, of6.M0(2131753741, null), new wo1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, of6.M0(2131751674, null), new po1(bw1Var, L, str5, (byte) 2), false);
                M.b(2131231787, of6.M0(2131754368, null), new ss0(stVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !bw1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, of6.M0(2131754370, null), new z10(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, of6.M0(2131748853, null), new im1(bw1Var, str5, (byte) 8), false);
                    L.b(2131232093, of6.M0(2131743160, null), new im1(bw1Var, str5, (byte) 9), false);
                    L.b(2131232111, of6.M0(2131751717, null), new im1(bw1Var, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, of6.M0(2131747547, null));
                } else {
                    L.b(2131232121, of6.M0(2131745316, null), new xo1(bw1Var, user, (byte) 0), false);
                    if (!lhc.D(user)) {
                        L.b(2131232091, of6.M0(2131743159, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                bw1 bw1Var2 = bw1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        arc.m(user, false, z, bw1Var2.getParentActivity(), userFull2, bw1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        arc.m(user, true, z2, bw1Var2.getParentActivity(), userFull3, bw1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, of6.M0(2131743249, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                bw1 bw1Var2 = bw1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        arc.m(user, false, z, bw1Var2.getParentActivity(), userFull2, bw1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        arc.m(user, true, z2, bw1Var2.getParentActivity(), userFull3, bw1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, of6.M0(2131743160, null), new im1(bw1Var, str5, (byte) 6), false);
                    L.b(2131232111, of6.M0(2131751717, null), new im1(bw1Var, str5, (byte) 7), false);
                    L.k();
                    L.n(user, of6.M0(2131743184, null), new po1(bw1Var, vz9Var, user, (byte) 1));
                }
                vz9Var.e(L);
                if (characterStyle instanceof hec) {
                    String url = ((hec) characterStyle).getURL();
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
                    vz9Var.f(ld2Var, characterStyle, spannableString, false);
                } else {
                    vz9Var.f(ld2Var, characterStyle, null, false);
                }
                bw1Var.showDialog(vz9Var);
                return;
            case 4:
                bw1 bw1Var2 = (bw1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                o87 o87Var = (o87) obj3;
                Long l = (Long) obj;
                int i2 = bw1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    qj.I(bw1Var2.getParentActivity(), bw1Var2.l6, new au((Object) bw1Var2, (Object) tL_document2, obj7, str6, (byte) 3), bw1Var2.Da);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    bw1Var2.getSendMessagesHelper().t0(tL_document, str6, bw1Var2.l6, bw1Var2.F5, bw1Var2.m4, null, bw1Var2.D5, o87Var, true, 0, 0, false, obj7, bw1Var2.X6(), l.longValue(), bw1Var2.j7(), bw1Var2.y5);
                }
                bw1Var2.D7(false);
                bw1Var2.a0.j(tL_document);
                bw1Var2.a0.setFieldText("");
                return;
            case 5:
                rl3 rl3Var = (rl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((pd) obj5).dismiss();
                rl3Var.getMessagesController().b3(l2, null, 32);
                ll3 ll3Var = rl3Var.E2;
                rl3Var.removeSelfFromStack();
                ((hj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ll3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(nj7.a(-l2.longValue(), 0L));
                    ll3Var.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                r34 r34Var = ((q34) obj6).a;
                String str7 = r34Var.w;
                ArrayList arrayList5 = r34Var.r;
                ArrayList arrayList6 = r34Var.h;
                ArrayList arrayList7 = r34Var.s;
                r44 r44Var = r34Var.G;
                e34 e34Var = r44Var.Q;
                if (((String) obj4).equals(str7)) {
                    r44Var.W.d(false);
                    r34Var.E = true;
                    rc9 adapter = e34Var.getAdapter();
                    r34 r34Var2 = r44Var.T;
                    if (adapter != r34Var2) {
                        e34Var.setAdapter(r34Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(r34Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        k34 k34Var = (k34) obj8;
                        if (longSparseIntArray.indexOfKey(k34Var.c.id) < 0) {
                            longSparseIntArray.append(k34Var.c.id, 1);
                            arrayList7.add(k34Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        k34 k34Var2 = (k34) obj9;
                        if (longSparseIntArray.indexOfKey(k34Var2.c.id) < 0) {
                            longSparseIntArray.append(k34Var2.c.id, 1);
                            arrayList7.add(k34Var2);
                        }
                    }
                    r34Var.f();
                    return;
                }
                return;
            case 7:
                uo7 uo7Var = (uo7) obj4;
                rtb rtbVar = (rtb) obj2;
                cp1 cp1Var = (cp1) obj3;
                String str8 = (String) obj;
                ((e95) obj6).d = false;
                ((a61) obj5).setLoading(false);
                if (str8 != null) {
                    b41.d0(str8, uo7Var.E, rtbVar);
                }
                cp1Var.run();
                return;
            case 8:
                p0b p0bVar = (p0b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                w51[] w51VarArr = (w51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new xwa(p0bVar.getContext(), p0bVar.H0, p0bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    p0bVar.p2(w51VarArr[0], of6.a0(null, null, 2131749996, cc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                nyb nybVar = (nyb) obj4;
                i4d i4dVar = (i4d) obj2;
                pic picVar = (pic) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                nyb.a((myb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    myb d = nyb.d(nybVar, "parseJSON");
                    try {
                        i4dVar.c = i4dVar.i(i4dVar.a, jSONObject);
                    } catch (Exception e2) {
                        nyb.c(nybVar, "error: " + e2);
                        ue4.g(e2, true);
                    }
                    nyb.a(d);
                    picVar.a(i4dVar);
                    TLRPC.TL_webPage tL_webPage = i4dVar.c;
                    if (tL_webPage != null) {
                        i4d.e.put(tL_webPage, i4dVar);
                    }
                    nyb.b(nybVar);
                    return;
                }
                return;
        }
    }

    public fv0(q34 q34Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = q34Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public fv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
