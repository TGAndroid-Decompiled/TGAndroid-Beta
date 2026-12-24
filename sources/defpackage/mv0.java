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
public final class mv0 implements cqc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mv0(vw0 vw0Var, sw0 sw0Var, String str, tu0 tu0Var, String str2) {
        this.a = (byte) 0;
        this.b = vw0Var;
        this.e = sw0Var;
        this.c = str;
        this.f = tu0Var;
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
                vw0 vw0Var = (vw0) obj6;
                sw0 sw0Var = (sw0) obj5;
                String str2 = (String) obj4;
                tu0 tu0Var = (tu0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    vw0Var.u(sw0Var, "secure_storage_failed", vw0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    tu0Var.j(str4);
                    vw0Var.u(sw0Var, "secure_storage_key_restored", vw0.y("req_id", str2, "value", (String) tu0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    vw0Var.u(sw0Var, "secure_storage_failed", vw0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                bm.g3(new gg7((vw0) obj6, (File) obj, (de) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                bm.g3(new gg7((fh1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (ng1) obj3, (byte) 6));
                return;
            case 3:
                final zv1 zv1Var = (zv1) obj6;
                yd2 yd2Var = (yd2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = zv1Var.getMessagesController().a2(user.id);
                } else {
                    userFull = null;
                }
                g16 L = g16.L(zv1Var, yd2Var);
                g5a g5aVar = new g5a(zv1Var.getParentActivity(), zv1Var.Ia);
                L.p = new in1(g5aVar, (byte) 1);
                rd rdVar = new rd(zv1Var, user, str5, (byte) 9);
                g16 M = L.M();
                M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 0), false);
                M.k();
                M.b(2131232058, wi6.M0(2131751673, null), new tw0(zv1Var, L, str5), false);
                M.b(2131231792, wi6.M0(2131754368, null), new ys0(rdVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !zv1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232113, wi6.M0(2131754370, null), new j20(L, M, (byte) 3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231848, wi6.M0(2131748779, null), new mm1(zv1Var, str5, (byte) 8), false);
                    L.b(2131232099, wi6.M0(2131742996, null), new mm1(zv1Var, str5, (byte) 9), false);
                    L.b(2131232117, wi6.M0(2131751716, null), new mm1(zv1Var, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, wi6.M0(2131747426, null));
                } else {
                    L.b(2131232127, wi6.M0(2131745185, null), new no1(zv1Var, user, (byte) 0), false);
                    if (!moc.D(user)) {
                        L.b(2131232097, wi6.M0(2131742995, null), new Runnable() {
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
                                        syc.m(user, false, z, zv1Var2.getParentActivity(), userFull2, zv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        syc.m(user, true, z2, zv1Var2.getParentActivity(), userFull3, zv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232433, wi6.M0(2131743085, null), new Runnable() {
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
                                        syc.m(user, false, z, zv1Var2.getParentActivity(), userFull2, zv1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        syc.m(user, true, z2, zv1Var2.getParentActivity(), userFull3, zv1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232099, wi6.M0(2131742996, null), new mm1(zv1Var, str5, (byte) 6), false);
                    L.b(2131232117, wi6.M0(2131751716, null), new mm1(zv1Var, str5, (byte) 7), false);
                    L.k();
                    L.n(user, wi6.M0(2131743020, null), new tw0(zv1Var, g5aVar, user, (byte) 26));
                }
                g5aVar.e(L);
                if (characterStyle instanceof elc) {
                    String url = ((elc) characterStyle).getURL();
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
                    g5aVar.f(yd2Var, characterStyle, spannableString, false);
                } else {
                    g5aVar.f(yd2Var, characterStyle, null, false);
                }
                zv1Var.showDialog(g5aVar);
                return;
            case 4:
                zv1 zv1Var2 = (zv1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                bc7 bc7Var = (bc7) obj3;
                Long l = (Long) obj;
                int i2 = zv1Var2.h4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    dk.I(zv1Var2.getParentActivity(), zv1Var2.m6, new mu((Object) zv1Var2, (Object) tL_document2, obj7, str6, (byte) 3), zv1Var2.Ia);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    zv1Var2.getSendMessagesHelper().t0(tL_document, str6, zv1Var2.m6, zv1Var2.G5, zv1Var2.n4, null, zv1Var2.E5, bc7Var, true, 0, 0, false, obj7, zv1Var2.W6(), l.longValue(), zv1Var2.i7(), zv1Var2.z5);
                }
                zv1Var2.B7(false);
                zv1Var2.b0.j(tL_document);
                zv1Var2.b0.setFieldText("");
                return;
            case 5:
                om3 om3Var = (om3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((de) obj5).dismiss();
                om3Var.getMessagesController().d3(l2, null, 32);
                im3 im3Var = om3Var.E2;
                om3Var.removeSelfFromStack();
                ((pj1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (im3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dn7.a(-l2.longValue(), 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                n44 n44Var = ((m44) obj6).a;
                String str7 = n44Var.w;
                ArrayList arrayList5 = n44Var.r;
                ArrayList arrayList6 = n44Var.h;
                ArrayList arrayList7 = n44Var.s;
                n54 n54Var = n44Var.G;
                a44 a44Var = n54Var.Q;
                if (((String) obj4).equals(str7)) {
                    n54Var.W.d(false);
                    n44Var.E = true;
                    gi9 adapter = a44Var.getAdapter();
                    n44 n44Var2 = n54Var.T;
                    if (adapter != n44Var2) {
                        a44Var.setAdapter(n44Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(n44Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        g44 g44Var = (g44) obj8;
                        if (longSparseIntArray.indexOfKey(g44Var.c.id) < 0) {
                            longSparseIntArray.append(g44Var.c.id, 1);
                            arrayList7.add(g44Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        g44 g44Var2 = (g44) obj9;
                        if (longSparseIntArray.indexOfKey(g44Var2.c.id) < 0) {
                            longSparseIntArray.append(g44Var2.c.id, 1);
                            arrayList7.add(g44Var2);
                        }
                    }
                    n44Var.f();
                    return;
                }
                return;
            case 7:
                ls7 ls7Var = (ls7) obj4;
                k0c k0cVar = (k0c) obj2;
                hp1 hp1Var = (hp1) obj3;
                String str8 = (String) obj;
                ((cc5) obj6).d = false;
                ((l61) obj5).setLoading(false);
                if (str8 != null) {
                    j41.d0(str8, ls7Var.E, k0cVar);
                }
                hp1Var.run();
                return;
            case 8:
                o6b o6bVar = (o6b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                h61[] h61VarArr = (h61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new u2b(o6bVar.getContext(), o6bVar.H0, o6bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    o6bVar.x2(h61VarArr[0], wi6.a0(null, null, 2131749957, fc.K0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                s5c s5cVar = (s5c) obj4;
                dcd dcdVar = (dcd) obj2;
                cqc cqcVar = (cqc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                s5c.a((r5c) obj6);
                if (!((boolean[]) obj5)[0]) {
                    r5c d = s5c.d(s5cVar, "parseJSON");
                    try {
                        dcdVar.c = dcdVar.i(dcdVar.a, jSONObject);
                    } catch (Exception e2) {
                        s5c.c(s5cVar, "error: " + e2);
                        zf4.g(e2, true);
                    }
                    s5c.a(d);
                    cqcVar.a(dcdVar);
                    TLRPC.TL_webPage tL_webPage = dcdVar.c;
                    if (tL_webPage != null) {
                        dcd.e.put(tL_webPage, dcdVar);
                    }
                    s5c.b(s5cVar);
                    return;
                }
                return;
        }
    }

    public mv0(m44 m44Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = m44Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public mv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
