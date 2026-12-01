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
public final class tu0 implements vhc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tu0(cw0 cw0Var, aw0 aw0Var, String str, au0 au0Var, String str2) {
        this.a = (byte) 0;
        this.b = cw0Var;
        this.e = aw0Var;
        this.c = str;
        this.f = au0Var;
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
                cw0 cw0Var = (cw0) obj6;
                aw0 aw0Var = (aw0) obj5;
                String str2 = (String) obj4;
                au0 au0Var = (au0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    cw0Var.u(aw0Var, "secure_storage_failed", cw0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    au0Var.j(str4);
                    cw0Var.u(aw0Var, "secure_storage_key_restored", cw0.y("req_id", str2, "value", (String) au0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    cw0Var.u(aw0Var, "secure_storage_failed", cw0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                gl.d3(new jc7((cw0) obj6, (File) obj, (hd) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                gl.d3(new jc7((kg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (rf1) obj3, (byte) 6));
                return;
            case 3:
                final ov1 ov1Var = (ov1) obj6;
                yc2 yc2Var = (yc2) obj5;
                String str5 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = ov1Var.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                hx5 L = hx5.L(ov1Var, yc2Var);
                gz9 gz9Var = new gz9(ov1Var.getParentActivity(), ov1Var.Da);
                L.p = new rm1(gz9Var, (byte) 1);
                et etVar = new et(ov1Var, user, str5, (byte) 8);
                hx5 M = L.M();
                M.b(2131231246, ue6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, ue6.M0(2131751674, null), new co1(ov1Var, L, str5, (byte) 2), false);
                M.b(2131231787, ue6.M0(2131754368, null), new gs0(etVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !ov1Var.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, ue6.M0(2131754370, null), new m10(L, M, (byte) 4), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, ue6.M0(2131748853, null), new vl1(ov1Var, str5, (byte) 8), false);
                    L.b(2131232093, ue6.M0(2131743164, null), new vl1(ov1Var, str5, (byte) 9), false);
                    L.b(2131232111, ue6.M0(2131751717, null), new vl1(ov1Var, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, ue6.M0(2131747550, null));
                } else {
                    L.b(2131232121, ue6.M0(2131745319, null), new ko1(ov1Var, user, (byte) 0), false);
                    if (!rgc.D(user)) {
                        L.b(2131232091, ue6.M0(2131743163, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                ov1 ov1Var2 = ov1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        gqc.m(user, false, z, ov1Var2.getParentActivity(), userFull2, ov1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        gqc.m(user, true, z2, ov1Var2.getParentActivity(), userFull3, ov1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, ue6.M0(2131743253, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                ov1 ov1Var2 = ov1Var;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        gqc.m(user, false, z, ov1Var2.getParentActivity(), userFull2, ov1Var2.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        gqc.m(user, true, z2, ov1Var2.getParentActivity(), userFull3, ov1Var2.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, ue6.M0(2131743164, null), new vl1(ov1Var, str5, (byte) 6), false);
                    L.b(2131232111, ue6.M0(2131751717, null), new vl1(ov1Var, str5, (byte) 7), false);
                    L.k();
                    L.n(user, ue6.M0(2131743188, null), new co1(ov1Var, gz9Var, user, (byte) 1));
                }
                gz9Var.e(L);
                if (characterStyle instanceof ndc) {
                    String url = ((ndc) characterStyle).getURL();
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
                    gz9Var.f(yc2Var, characterStyle, spannableString, false);
                } else {
                    gz9Var.f(yc2Var, characterStyle, null, false);
                }
                ov1Var.showDialog(gz9Var);
                return;
            case 4:
                ov1 ov1Var2 = (ov1) obj6;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                v77 v77Var = (v77) obj3;
                Long l = (Long) obj;
                int i2 = ov1Var2.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    ij.I(ov1Var2.getParentActivity(), ov1Var2.l6, new nt((Object) ov1Var2, (Object) tL_document2, obj7, str6, (byte) 3), ov1Var2.Da);
                    tL_document = tL_document2;
                } else {
                    tL_document = tL_document2;
                    ov1Var2.getSendMessagesHelper().t0(tL_document, str6, ov1Var2.l6, ov1Var2.F5, ov1Var2.m4, null, ov1Var2.D5, v77Var, true, 0, 0, false, obj7, ov1Var2.X6(), l.longValue(), ov1Var2.j7(), ov1Var2.y5);
                }
                ov1Var2.D7(false);
                ov1Var2.a0.j(tL_document);
                ov1Var2.a0.setFieldText("");
                return;
            case 5:
                yk3 yk3Var = (yk3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((hd) obj5).dismiss();
                yk3Var.getMessagesController().c3(l2, null, 32);
                sk3 sk3Var = yk3Var.E2;
                yk3Var.removeSelfFromStack();
                ((ui1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (sk3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ui7.a(-l2.longValue(), 0L));
                    sk3Var.q(yk3Var, arrayList, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                w24 w24Var = ((v24) obj6).a;
                String str7 = w24Var.w;
                ArrayList arrayList5 = w24Var.r;
                ArrayList arrayList6 = w24Var.h;
                ArrayList arrayList7 = w24Var.s;
                w34 w34Var = w24Var.G;
                j24 j24Var = w34Var.Q;
                if (((String) obj4).equals(str7)) {
                    w34Var.W.d(false);
                    w24Var.E = true;
                    cc9 adapter = j24Var.getAdapter();
                    w24 w24Var2 = w34Var.T;
                    if (adapter != w24Var2) {
                        j24Var.setAdapter(w24Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(w24Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        p24 p24Var = (p24) obj8;
                        if (longSparseIntArray.indexOfKey(p24Var.c.id) < 0) {
                            longSparseIntArray.append(p24Var.c.id, 1);
                            arrayList7.add(p24Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        p24 p24Var2 = (p24) obj9;
                        if (longSparseIntArray.indexOfKey(p24Var2.c.id) < 0) {
                            longSparseIntArray.append(p24Var2.c.id, 1);
                            arrayList7.add(p24Var2);
                        }
                    }
                    w24Var.f();
                    return;
                }
                return;
            case 7:
                fo7 fo7Var = (fo7) obj4;
                atb atbVar = (atb) obj2;
                po1 po1Var = (po1) obj3;
                String str8 = (String) obj;
                ((k85) obj6).d = false;
                ((o51) obj5).setLoading(false);
                if (str8 != null) {
                    p31.d0(str8, fo7Var.E, atbVar);
                }
                po1Var.run();
                return;
            case 8:
                xza xzaVar = (xza) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                k51[] k51VarArr = (k51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new fwa(xzaVar.getContext(), xzaVar.H0, xzaVar.a, starGift.title, arrayList8, false).show();
                } else {
                    xzaVar.p2(k51VarArr[0], ue6.a0(null, null, 2131749996, bc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                vxb vxbVar = (vxb) obj4;
                k3d k3dVar = (k3d) obj2;
                vhc vhcVar = (vhc) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                vxb.a((uxb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    uxb d = vxb.d(vxbVar, "parseJSON");
                    try {
                        k3dVar.c = k3dVar.i(k3dVar.a, jSONObject);
                    } catch (Exception e2) {
                        vxb.c(vxbVar, "error: " + e2);
                        zd4.g(e2, true);
                    }
                    vxb.a(d);
                    vhcVar.a(k3dVar);
                    TLRPC.TL_webPage tL_webPage = k3dVar.c;
                    if (tL_webPage != null) {
                        k3d.e.put(tL_webPage, k3dVar);
                    }
                    vxb.b(vxbVar);
                    return;
                }
                return;
        }
    }

    public tu0(v24 v24Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = v24Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public tu0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
