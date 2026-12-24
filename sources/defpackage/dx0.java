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
public final class dx0 implements kyc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dx0(my0 my0Var, jy0 jy0Var, String str, kw0 kw0Var, String str2) {
        this.a = (byte) 0;
        this.b = my0Var;
        this.e = jy0Var;
        this.c = str;
        this.f = kw0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final TLRPC.UserFull userFull;
        yx1 yx1Var;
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
                my0 my0Var = (my0) obj6;
                jy0 jy0Var = (jy0) obj5;
                String str2 = (String) obj4;
                kw0 kw0Var = (kw0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    my0Var.u(jy0Var, "secure_storage_failed", my0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    kw0Var.j(str4);
                    my0Var.u(jy0Var, "secure_storage_key_restored", my0.y("req_id", str2, "value", (String) kw0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    my0Var.u(jy0Var, "secure_storage_failed", my0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                cn.g3(new gm7((my0) obj6, (File) obj, (ef) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                cn.g3(new gm7((aj1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (ii1) obj3, (byte) 6));
                return;
            case 3:
                final yx1 yx1Var2 = (yx1) obj6;
                eg2 eg2Var = (eg2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = yx1Var2.getMessagesController().b2(user.id);
                } else {
                    userFull = null;
                }
                g76 L = g76.L(yx1Var2, eg2Var);
                qca qcaVar = new qca(yx1Var2.getParentActivity(), yx1Var2.Ma);
                L.p = new fp1(qcaVar, (byte) 1);
                se seVar = new se(yx1Var2, user, str5, (byte) 9);
                g76 M = L.M();
                M.b(2131231249, xo6.M0(2131753710, null), new yq1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, xo6.M0(2131751640, null), new ky0(yx1Var2, L, str5), false);
                M.b(2131231793, xo6.M0(2131754368, null), new zq1(seVar, (byte) 0), false);
                if (tL_contact == null && (user == null || !yx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232114, xo6.M0(2131754370, null), new u30(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231849, xo6.M0(2131748746, null), new jo1(yx1Var2, str5, (byte) 8), false);
                    L.b(2131232100, xo6.M0(2131742965, null), new jo1(yx1Var2, str5, (byte) 9), false);
                    L.b(2131232118, xo6.M0(2131751683, null), new jo1(yx1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, xo6.M0(2131747395, null));
                } else {
                    L.b(2131232128, xo6.M0(2131745154, null), new ar1(yx1Var2, user, (byte) 0), false);
                    if (!uwc.D(user)) {
                        L.b(2131232098, xo6.M0(2131742964, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yx1 yx1Var3 = yx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        d8d.m(user, false, z, yx1Var3.getParentActivity(), userFull2, yx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        d8d.m(user, true, z2, yx1Var3.getParentActivity(), userFull3, yx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, xo6.M0(2131743054, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                yx1 yx1Var3 = yx1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        d8d.m(user, false, z, yx1Var3.getParentActivity(), userFull2, yx1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        d8d.m(user, true, z2, yx1Var3.getParentActivity(), userFull3, yx1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, xo6.M0(2131742965, null), new jo1(yx1Var2, str5, (byte) 6), false);
                    L.b(2131232118, xo6.M0(2131751683, null), new jo1(yx1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(user, xo6.M0(2131742989, null), new ky0(yx1Var2, qcaVar, user, (byte) 28));
                }
                qcaVar.e(L);
                if (characterStyle instanceof ntc) {
                    String url = ((ntc) characterStyle).getURL();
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
                    qcaVar.f(eg2Var, characterStyle, spannableString, false);
                } else {
                    qcaVar.f(eg2Var, characterStyle, null, false);
                }
                yx1Var2.showDialog(qcaVar);
                return;
            case 4:
                yx1 yx1Var3 = (yx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                bi7 bi7Var = (bi7) obj3;
                Long l = (Long) obj;
                int i2 = yx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    yx1Var = yx1Var3;
                    el.I(yx1Var3.getParentActivity(), yx1Var3.p6, new ov((Object) yx1Var, (Object) tL_document, obj7, str6, (byte) 3), yx1Var.Ma);
                } else {
                    yx1Var = yx1Var3;
                    yx1Var.getSendMessagesHelper().t0(tL_document, str6, yx1Var.p6, yx1Var.J5, yx1Var.q4, null, yx1Var.H5, bi7Var, true, 0, 0, false, obj7, yx1Var.e7(), l.longValue(), yx1Var.q7(), yx1Var.C5);
                }
                yx1Var.J7(false);
                yx1Var.e0.k(tL_document);
                yx1Var.e0.setFieldText("");
                return;
            case 5:
                gq3 gq3Var = (gq3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((ef) obj5).dismiss();
                gq3Var.getMessagesController().f3(l2, null, 32);
                aq3 aq3Var = gq3Var.H2;
                gq3Var.removeSelfFromStack();
                ((ll1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (aq3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dt7.a(-l2.longValue(), 0L));
                    aq3Var.t(gq3Var, arrayList, null, false, gq3Var.O2, gq3Var.P2, gq3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                p84 p84Var = ((o84) obj6).a;
                String str7 = p84Var.w;
                ArrayList arrayList5 = p84Var.r;
                ArrayList arrayList6 = p84Var.h;
                ArrayList arrayList7 = p84Var.s;
                p94 p94Var = p84Var.J;
                c84 c84Var = p94Var.T;
                if (((String) obj4).equals(str7)) {
                    p94Var.c0.d(false);
                    p84Var.H = true;
                    zo9 adapter = c84Var.getAdapter();
                    p84 p84Var2 = p94Var.W;
                    if (adapter != p84Var2) {
                        c84Var.setAdapter(p84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(p84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        i84 i84Var = (i84) obj8;
                        if (longSparseIntArray.indexOfKey(i84Var.c.id) < 0) {
                            longSparseIntArray.append(i84Var.c.id, 1);
                            arrayList7.add(i84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        i84 i84Var2 = (i84) obj9;
                        if (longSparseIntArray.indexOfKey(i84Var2.c.id) < 0) {
                            longSparseIntArray.append(i84Var2.c.id, 1);
                            arrayList7.add(i84Var2);
                        }
                    }
                    p84Var.f();
                    return;
                }
                return;
            case 7:
                xy7 xy7Var = (xy7) obj4;
                h8c h8cVar = (h8c) obj2;
                dr1 dr1Var = (dr1) obj3;
                String str8 = (String) obj;
                ((sh5) obj6).d = false;
                ((f81) obj5).setLoading(false);
                if (str8 != null) {
                    d61.d0(str8, xy7Var.H, h8cVar);
                }
                dr1Var.run();
                return;
            case 8:
                meb mebVar = (meb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                b81[] b81VarArr = (b81[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new pab(mebVar.getContext(), mebVar.K0, mebVar.a, starGift.title, arrayList8, false).show();
                } else {
                    mebVar.x2(b81VarArr[0], xo6.a0(null, null, 2131749924, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                qdc qdcVar = (qdc) obj4;
                sld sldVar = (sld) obj2;
                kyc kycVar = (kyc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                qdc.a((pdc) obj6);
                if (!((boolean[]) obj5)[0]) {
                    pdc d = qdc.d(qdcVar, "parseJSON");
                    try {
                        sldVar.c = sldVar.i(sldVar.a, jSONObject);
                    } catch (Exception e2) {
                        qdc.c(qdcVar, "error: " + e2);
                        tk4.g(e2, true);
                    }
                    qdc.a(d);
                    kycVar.a(sldVar);
                    TLRPC.TL_webPage tL_webPage = sldVar.c;
                    if (tL_webPage != null) {
                        sld.e.put(tL_webPage, sldVar);
                    }
                    qdc.b(qdcVar);
                    return;
                }
                return;
        }
    }

    public dx0(o84 o84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = o84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public dx0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
