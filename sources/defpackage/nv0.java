package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nv0 implements yjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public nv0(ww0 ww0Var, uw0 uw0Var, String str, uu0 uu0Var, String str2) {
        this.a = (byte) 0;
        this.b = ww0Var;
        this.e = uw0Var;
        this.c = str;
        this.f = uu0Var;
        this.d = str2;
    }

    @Override
    public final void a(Object obj) {
        final t8d t8dVar;
        wu1 wu1Var;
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
                ww0 ww0Var = (ww0) obj6;
                uw0 uw0Var = (uw0) obj5;
                String str2 = (String) obj4;
                uu0 uu0Var = (uu0) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                if (str4 == null) {
                    ww0Var.u(uw0Var, "secure_storage_failed", ww0.y("req_id", str2, "error", "RESTORE_CANCELLED"));
                    return;
                }
                try {
                    uu0Var.j(str4);
                    ww0Var.u(uw0Var, "secure_storage_key_restored", ww0.y("req_id", str2, "value", (String) uu0Var.f(str3).first));
                    return;
                } catch (Exception e) {
                    ww0Var.u(uw0Var, "secure_storage_failed", ww0.y("req_id", str2, "error", e.getMessage()));
                    return;
                }
            case 1:
                pm.h3(new vb7((ww0) obj6, (File) obj, (bf) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                pm.h3(new vb7((vg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (hg1) obj3, (byte) 6));
                return;
            case 3:
                final wu1 wu1Var2 = (wu1) obj6;
                hc2 hc2Var = (hc2) obj5;
                String str5 = (String) obj4;
                jub jubVar = (jub) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final s8d s8dVar = (s8d) obj;
                if (s8dVar != null) {
                    t8dVar = wu1Var2.getMessagesController().c2(s8dVar.id);
                } else {
                    t8dVar = null;
                }
                wx5 L = wx5.L(wu1Var2, hc2Var);
                ny9 ny9Var = new ny9(wu1Var2.getParentActivity(), wu1Var2.Na);
                L.p = new wm1(ny9Var, (byte) 1);
                se7 se7Var = new se7(wu1Var2, s8dVar, str5, (byte) 10);
                wx5 M = L.M();
                M.b(2131231249, rf6.M0(2131753710, null), new po1(L, (byte) 0), false);
                M.k();
                M.b(2131232059, rf6.M0(2131751640, null), new qo1(wu1Var2, L, str5, (byte) 0), false);
                M.b(2131231793, rf6.M0(2131754368, null), new ro1(se7Var, (byte) 0), false);
                if (jubVar == null && (s8dVar == null || !wu1Var2.getContactsController().j0.containsKey(Long.valueOf(s8dVar.id)))) {
                    L.b(2131232114, rf6.M0(2131754370, null), new y20(L, M, (byte) 4), false);
                    L.k();
                }
                if (s8dVar == null) {
                    L.b(2131231849, rf6.M0(2131748749, null), new am1(wu1Var2, str5, (byte) 8), false);
                    L.b(2131232100, rf6.M0(2131742931, null), new am1(wu1Var2, str5, (byte) 9), false);
                    L.b(2131232118, rf6.M0(2131751683, null), new am1(wu1Var2, str5, (byte) 10), false);
                    L.k();
                    L.p(13, -1, rf6.M0(2131747365, null));
                } else {
                    L.b(2131232128, rf6.M0(2131745124, null), new so1(wu1Var2, s8dVar, (byte) 0), false);
                    if (!iif.D(s8dVar)) {
                        L.b(2131232098, rf6.M0(2131742930, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                wu1 wu1Var3 = wu1Var2;
                                switch (b2) {
                                    case 0:
                                        t8d t8dVar2 = t8dVar;
                                        if (t8dVar2 != null && t8dVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        pei.m(s8dVar, false, z, wu1Var3.getParentActivity(), t8dVar2, wu1Var3.getAccountInstance());
                                        return;
                                    default:
                                        t8d t8dVar3 = t8dVar;
                                        if (t8dVar3 != null && t8dVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        pei.m(s8dVar, true, z2, wu1Var3.getParentActivity(), t8dVar3, wu1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232434, rf6.M0(2131743021, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                wu1 wu1Var3 = wu1Var2;
                                switch (b2) {
                                    case 0:
                                        t8d t8dVar2 = t8dVar;
                                        if (t8dVar2 != null && t8dVar2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        pei.m(s8dVar, false, z, wu1Var3.getParentActivity(), t8dVar2, wu1Var3.getAccountInstance());
                                        return;
                                    default:
                                        t8d t8dVar3 = t8dVar;
                                        if (t8dVar3 != null && t8dVar3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        pei.m(s8dVar, true, z2, wu1Var3.getParentActivity(), t8dVar3, wu1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232100, rf6.M0(2131742931, null), new am1(wu1Var2, str5, (byte) 6), false);
                    L.b(2131232118, rf6.M0(2131751683, null), new am1(wu1Var2, str5, (byte) 7), false);
                    L.k();
                    L.n(s8dVar, rf6.M0(2131742955, null), new zv0(wu1Var2, ny9Var, s8dVar, (byte) 29));
                }
                ny9Var.e(L);
                if (characterStyle instanceof gff) {
                    String url = ((gff) characterStyle).getURL();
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
                    ny9Var.f(hc2Var, characterStyle, spannableString, false);
                } else {
                    ny9Var.f(hc2Var, characterStyle, null, false);
                }
                wu1Var2.showDialog(ny9Var);
                return;
            case 4:
                wu1 wu1Var3 = (wu1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str6 = (String) obj4;
                v77 v77Var = (v77) obj3;
                Long l = (Long) obj;
                int i2 = wu1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    wu1Var = wu1Var3;
                    sk.I(wu1Var3.getParentActivity(), wu1Var3.q6, new zu((Object) wu1Var, (Object) tL_document, str6, obj7, (byte) 3), wu1Var.Na);
                } else {
                    wu1Var = wu1Var3;
                    wu1Var.getSendMessagesHelper().t0(tL_document, str6, wu1Var.q6, wu1Var.K5, wu1Var.q4, null, wu1Var.I5, v77Var, true, 0, 0, false, obj7, wu1Var.h7(), l.longValue(), wu1Var.t7(), wu1Var.D5);
                }
                wu1Var.M7(false);
                wu1Var.e0.k(tL_document);
                wu1Var.e0.setFieldText("");
                return;
            case 5:
                jl3 jl3Var = (jl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((bf) obj5).dismiss();
                jl3Var.getMessagesController().e3(l2, null, 32);
                dl3 dl3Var = jl3Var.H2;
                jl3Var.removeSelfFromStack();
                ((ej1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (dl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vi7.a(-l2.longValue(), 0L));
                    dl3Var.t(jl3Var, arrayList, null, false, jl3Var.O2, jl3Var.P2, jl3Var.Q2, null);
                    return;
                }
                return;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                Runnable runnable2 = (Runnable) obj;
                z24 z24Var = ((y24) obj6).a;
                String str7 = z24Var.w;
                ArrayList arrayList5 = z24Var.r;
                ArrayList arrayList6 = z24Var.h;
                ArrayList arrayList7 = z24Var.s;
                w34 w34Var = z24Var.J;
                n24 n24Var = w34Var.T;
                if (((String) obj4).equals(str7)) {
                    w34Var.c0.d(false);
                    z24Var.H = true;
                    vb9 adapter = n24Var.getAdapter();
                    z24 z24Var2 = w34Var.W;
                    if (adapter != z24Var2) {
                        n24Var.setAdapter(z24Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(z24Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        t24 t24Var = (t24) obj8;
                        if (longSparseIntArray.indexOfKey(t24Var.c.id) < 0) {
                            longSparseIntArray.append(t24Var.c.id, 1);
                            arrayList7.add(t24Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        t24 t24Var2 = (t24) obj9;
                        if (longSparseIntArray.indexOfKey(t24Var2.c.id) < 0) {
                            longSparseIntArray.append(t24Var2.c.id, 1);
                            arrayList7.add(t24Var2);
                        }
                    }
                    z24Var.f();
                    return;
                }
                return;
            case 7:
                no7 no7Var = (no7) obj4;
                wue wueVar = (wue) obj2;
                wo1 wo1Var = (wo1) obj3;
                String str8 = (String) obj;
                ((na5) obj6).d = false;
                ((k61) obj5).setLoading(false);
                if (str8 != null) {
                    j41.e0(str8, no7Var.H, wueVar);
                }
                wo1Var.run();
                return;
            case 8:
                zxa zxaVar = (zxa) obj6;
                fwc fwcVar = (fwc) obj5;
                hwc hwcVar = (hwc) obj4;
                g61[] g61VarArr = (g61[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new iua(zxaVar.getContext(), zxaVar.K0, zxaVar.a, fwcVar.title, arrayList8, false).show();
                } else {
                    zxaVar.y2(g61VarArr[0], rf6.a0(null, null, 2131749923, fc.R0(xbi.a(hwcVar))), false);
                }
                zArr[0] = false;
                return;
            default:
                uze uzeVar = (uze) obj4;
                x6g x6gVar = (x6g) obj2;
                yjf yjfVar = (yjf) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                uze.a((tze) obj6);
                if (!((boolean[]) obj5)[0]) {
                    tze d = uze.d(uzeVar, "parseJSON");
                    try {
                        x6gVar.c = x6gVar.i(x6gVar.a, jSONObject);
                    } catch (Exception e2) {
                        uze.c(uzeVar, "error: " + e2);
                        qe4.g(e2, true);
                    }
                    uze.a(d);
                    yjfVar.a(x6gVar);
                    edd eddVar = x6gVar.c;
                    if (eddVar != null) {
                        x6g.e.put(eddVar, x6gVar);
                    }
                    uze.b(uzeVar);
                    return;
                }
                return;
        }
    }

    public nv0(y24 y24Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = y24Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public nv0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
