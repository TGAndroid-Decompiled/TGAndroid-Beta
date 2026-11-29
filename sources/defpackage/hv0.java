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
public final class hv0 implements rfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public hv0(qw0 qw0Var, ow0 ow0Var, String str, ou0 ou0Var, String str2) {
        this.a = (byte) 0;
        this.b = qw0Var;
        this.e = ow0Var;
        this.c = str;
        this.f = ou0Var;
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
                qw0 qw0Var = (qw0) obj6;
                ow0 ow0Var = (ow0) obj5;
                String str2 = (String) obj4;
                ou0 ou0Var = (ou0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    qw0Var.u(ow0Var, "secure_storage_failed", qw0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    ou0Var.j(str4);
                    qw0Var.u(ow0Var, "secure_storage_key_restored", qw0.y("req_id", str2, "value", (String) ou0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    qw0Var.u(ow0Var, "secure_storage_failed", qw0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                hm.c3(new cb7((qw0) obj6, (File) obj, (ie) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                hm.c3(new cb7((wg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (dg1) obj3, (byte) 6));
                return;
            case 3:
                final zv1 zv1Var = (zv1) obj6;
                bd2 bd2Var = (bd2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = zv1Var.getMessagesController().Z1(user.id);
                } else {
                    userFull = null;
                }
                bw5 J = bw5.J(zv1Var, bd2Var);
                ex9 ex9Var = new ex9(zv1Var.getParentActivity(), zv1Var.Ca);
                J.p = new dn1(ex9Var, (byte) 1);
                gu guVar = new gu(zv1Var, user, str5, (byte) 8);
                bw5 K = J.K();
                K.b(2131231244, nd6.M0(2131753717, null), new vo1(J, (byte) 0), false);
                K.j();
                K.b(2131232050, nd6.M0(2131751650, null), new oo1(zv1Var, J, str5, (byte) 2), false);
                K.b(2131231785, nd6.M0(2131754368, null), new vs0(guVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !zv1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    J.b(2131232105, nd6.M0(2131754370, null), new b20(J, K, (byte) 4), false);
                    J.j();
                }
                if (user == null) {
                    J.b(2131231841, nd6.M0(2131748829, null), new hm1(zv1Var, str5, (byte) 8), false);
                    J.b(2131232091, nd6.M0(2131743142, null), new hm1(zv1Var, str5, (byte) 9), false);
                    J.b(2131232109, nd6.M0(2131751693, null), new hm1(zv1Var, str5, (byte) 10), false);
                    J.j();
                    J.o(13, -1, nd6.M0(2131747528, null));
                } else {
                    J.b(2131232119, nd6.M0(2131745297, null), new wo1(zv1Var, user, (byte) 0), false);
                    if (!nec.D(user)) {
                        J.b(2131232089, nd6.M0(2131743141, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                zv1 zv1Var2 = zv1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        aoc.m(user, false, z, zv1Var2.getParentActivity(), userFull2, zv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        aoc.m(user, true, z2, zv1Var2.getParentActivity(), userFull3, zv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        J.b(2131232425, nd6.M0(2131743231, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                zv1 zv1Var2 = zv1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        aoc.m(user, false, z, zv1Var2.getParentActivity(), userFull2, zv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        aoc.m(user, true, z2, zv1Var2.getParentActivity(), userFull3, zv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    J.b(2131232091, nd6.M0(2131743142, null), new hm1(zv1Var, str5, (byte) 6), false);
                    J.b(2131232109, nd6.M0(2131751693, null), new hm1(zv1Var, str5, (byte) 7), false);
                    J.j();
                    J.m(user, nd6.M0(2131743166, null), new oo1(zv1Var, ex9Var, user, (byte) 1));
                }
                ex9Var.e(J);
                if (characterStyle instanceof kbc) {
                    String url = ((kbc) characterStyle).getURL();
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
                    ex9Var.f(bd2Var, characterStyle, spannableString, false);
                } else {
                    ex9Var.f(bd2Var, characterStyle, null, false);
                }
                zv1Var.showDialog(ex9Var);
                return;
            case 4:
                zv1 zv1Var2 = (zv1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                o67 o67Var = (o67) obj3;
                Long l = (Long) obj;
                int i2 = zv1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    jk.J(zv1Var2.getParentActivity(), zv1Var2.l6, new ou((Object) zv1Var2, (Object) tL_document2, obj7, str6, (byte) 3), zv1Var2.Ca);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    zv1Var2.getSendMessagesHelper().t0(tL_document, str6, zv1Var2.l6, zv1Var2.F5, zv1Var2.m4, null, zv1Var2.D5, o67Var, true, 0, 0, false, obj7, zv1Var2.X6(), l.longValue(), zv1Var2.k7(), zv1Var2.y5);
                }
                zv1Var2.E7(false);
                zv1Var2.a0.j(tL_document);
                zv1Var2.a0.setFieldText("");
                return;
            case 5:
                bl3 bl3Var = (bl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((ie) obj5).dismiss();
                bl3Var.getMessagesController().d3(l2, null, 32);
                vk3 vk3Var = bl3Var.E2;
                bl3Var.removeSelfFromStack();
                ((gj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (vk3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mh7.a(-l2.longValue(), 0L));
                    vk3Var.q(bl3Var, arrayList, null, false, bl3Var.L2, bl3Var.M2, bl3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                t24 t24Var = ((s24) obj6).a;
                String str7 = t24Var.w;
                ArrayList arrayList5 = t24Var.r;
                ArrayList arrayList6 = t24Var.h;
                ArrayList arrayList7 = t24Var.s;
                t34 t34Var = t24Var.G;
                g24 g24Var = t34Var.Q;
                if (((String) obj4).equals(str7)) {
                    t34Var.W.d(false);
                    t24Var.E = true;
                    aa9 adapter = g24Var.getAdapter();
                    t24 t24Var2 = t34Var.T;
                    if (adapter != t24Var2) {
                        g24Var.setAdapter(t24Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(t24Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        m24 m24Var = (m24) obj8;
                        if (longSparseIntArray.indexOfKey(m24Var.c.id) < 0) {
                            longSparseIntArray.append(m24Var.c.id, 1);
                            arrayList7.add(m24Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        m24 m24Var2 = (m24) obj9;
                        if (longSparseIntArray.indexOfKey(m24Var2.c.id) < 0) {
                            longSparseIntArray.append(m24Var2.c.id, 1);
                            arrayList7.add(m24Var2);
                        }
                    }
                    t24Var.f();
                    return;
                }
                return;
            case 7:
                ym7 ym7Var = (ym7) obj4;
                wqb wqbVar = (wqb) obj2;
                bp1 bp1Var = (bp1) obj3;
                String str8 = (String) obj;
                ((f75) obj6).d = false;
                ((c61) obj5).setLoading(false);
                if (str8 != null) {
                    d41.d0(str8, ym7Var.F, wqbVar);
                }
                bp1Var.run();
                return;
            case 8:
                sxa sxaVar = (sxa) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                y51[] y51VarArr = (y51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new bua(sxaVar.getContext(), sxaVar.J0, sxaVar.a, starGift.title, arrayList8, false).show();
                } else {
                    sxaVar.v2(y51VarArr[0], nd6.a0(null, null, 2131749972, cc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                svb svbVar = (svb) obj4;
                z0d z0dVar = (z0d) obj2;
                rfc rfcVar = (rfc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                svb.a((rvb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    rvb d = svb.d(svbVar, "parseJSON");
                    try {
                        z0dVar.c = z0dVar.i(z0dVar.a, jSONObject);
                    } catch (Exception e2) {
                        svb.c(svbVar, "error: " + e2);
                        fd4.g(e2, true);
                    }
                    svb.a(d);
                    rfcVar.a(z0dVar);
                    TLRPC.TL_webPage tL_webPage = z0dVar.c;
                    if (tL_webPage != null) {
                        z0d.e.put(tL_webPage, z0dVar);
                    }
                    svb.b(svbVar);
                    return;
                }
                return;
        }
    }

    public hv0(s24 s24Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = s24Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public hv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
