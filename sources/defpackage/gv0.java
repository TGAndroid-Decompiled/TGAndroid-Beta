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
public final class gv0 implements qic {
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
                pl.e3(new yc7((pw0) obj6, (File) obj, (qd) obj5, (String) obj4, (String) obj2, (String) obj3));
                return;
            case 2:
                pl.e3(new yc7((yg1) obj6, (TLRPC.ChannelParticipant) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj2, (fg1) obj3, (byte) 6));
                return;
            case 3:
                cw1 cw1Var = (cw1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                q87 q87Var = (q87) obj3;
                Long l = (Long) obj;
                int i2 = cw1Var.g4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    rj.I(cw1Var.getParentActivity(), cw1Var.l6, new bu((Object) cw1Var, (Object) tL_document, obj7, str5, (byte) 3), cw1Var.Da);
                } else {
                    cw1Var.getSendMessagesHelper().t0(tL_document, str5, cw1Var.l6, cw1Var.F5, cw1Var.m4, null, cw1Var.D5, q87Var, true, 0, 0, false, obj7, cw1Var.X6(), l.longValue(), cw1Var.j7(), cw1Var.y5);
                }
                cw1Var.D7(false);
                cw1Var.a0.j(tL_document);
                cw1Var.a0.setFieldText("");
                return;
            case 4:
                final cw1 cw1Var2 = (cw1) obj6;
                md2 md2Var = (md2) obj5;
                String str6 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                if (user != null) {
                    userFull = cw1Var2.getMessagesController().Y1(user.id);
                } else {
                    userFull = null;
                }
                dy5 L = dy5.L(cw1Var2, md2Var);
                wz9 wz9Var = new wz9(cw1Var2.getParentActivity(), cw1Var2.Da);
                L.p = new fn1(wz9Var, (byte) 1);
                tt ttVar = new tt(cw1Var2, user, str6, (byte) 8);
                dy5 M = L.M();
                M.b(2131231246, qf6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                M.k();
                M.b(2131232052, qf6.M0(2131751674, null), new ko1(cw1Var2, L, str6, (byte) 0), false);
                M.b(2131231787, qf6.M0(2131754368, null), new ts0(ttVar, (byte) 29), false);
                if (tL_contact == null && (user == null || !cw1Var2.getContactsController().g0.containsKey(Long.valueOf(user.id)))) {
                    L.b(2131232107, qf6.M0(2131754370, null), new a20(L, M, (byte) 3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(2131231843, qf6.M0(2131748853, null), new jm1(cw1Var2, str6, (byte) 6), false);
                    L.b(2131232093, qf6.M0(2131743158, null), new jm1(cw1Var2, str6, (byte) 7), false);
                    L.b(2131232111, qf6.M0(2131751717, null), new jm1(cw1Var2, str6, (byte) 8), false);
                    L.k();
                    L.p(13, -1, qf6.M0(2131747547, null));
                } else {
                    L.b(2131232121, qf6.M0(2131745314, null), new lo1(cw1Var2, user, (byte) 0), false);
                    if (!mhc.D(user)) {
                        L.b(2131232091, qf6.M0(2131743157, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                cw1 cw1Var3 = cw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        brc.m(user, false, z, cw1Var3.getParentActivity(), userFull2, cw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        brc.m(user, true, z2, cw1Var3.getParentActivity(), userFull3, cw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                        L.b(2131232427, qf6.M0(2131743247, null), new Runnable() {
                            @Override
                            public final void run() {
                                boolean z;
                                boolean z2;
                                byte b2 = r4;
                                cw1 cw1Var3 = cw1Var2;
                                switch (b2) {
                                    case 0:
                                        TLRPC.UserFull userFull2 = userFull;
                                        if (userFull2 != null && userFull2.video_calls_available) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        brc.m(user, false, z, cw1Var3.getParentActivity(), userFull2, cw1Var3.getAccountInstance());
                                        return;
                                    default:
                                        TLRPC.UserFull userFull3 = userFull;
                                        if (userFull3 != null && userFull3.video_calls_available) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        brc.m(user, true, z2, cw1Var3.getParentActivity(), userFull3, cw1Var3.getAccountInstance());
                                        return;
                                }
                            }
                        }, false);
                    }
                    L.b(2131232093, qf6.M0(2131743158, null), new jm1(cw1Var2, str6, (byte) 4), false);
                    L.b(2131232111, qf6.M0(2131751717, null), new jm1(cw1Var2, str6, (byte) 5), false);
                    L.k();
                    L.n(user, qf6.M0(2131743182, null), new sv0(cw1Var2, wz9Var, user, (byte) 29));
                }
                wz9Var.e(L);
                if (characterStyle instanceof iec) {
                    String url = ((iec) characterStyle).getURL();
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
                    wz9Var.f(md2Var, characterStyle, spannableString, false);
                } else {
                    wz9Var.f(md2Var, characterStyle, null, false);
                }
                cw1Var2.showDialog(wz9Var);
                return;
            case 5:
                sl3 sl3Var = (sl3) obj6;
                Long l2 = (Long) obj4;
                Runnable runnable = (Runnable) obj;
                ((qd) obj5).dismiss();
                sl3Var.getMessagesController().c3(l2, null, 32);
                ml3 ml3Var = sl3Var.E2;
                sl3Var.removeSelfFromStack();
                ((ij1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (ml3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(oj7.a(-l2.longValue(), 0L));
                    ml3Var.r(sl3Var, arrayList, null, false, sl3Var.L2, sl3Var.M2, sl3Var.N2, null);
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
                    sc9 adapter = f34Var.getAdapter();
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
                vo7 vo7Var = (vo7) obj4;
                stb stbVar = (stb) obj2;
                ep1 ep1Var = (ep1) obj3;
                String str8 = (String) obj;
                ((g95) obj6).d = false;
                ((b61) obj5).setLoading(false);
                if (str8 != null) {
                    c41.d0(str8, vo7Var.E, stbVar);
                }
                ep1Var.run();
                return;
            case 8:
                q0b q0bVar = (q0b) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                x51[] x51VarArr = (x51[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new ywa(q0bVar.getContext(), q0bVar.H0, q0bVar.a, starGift.title, arrayList8, false).show();
                } else {
                    q0bVar.p2(x51VarArr[0], qf6.a0(null, null, 2131749996, cc.J0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                return;
            default:
                nyb nybVar = (nyb) obj4;
                j4d j4dVar = (j4d) obj2;
                qic qicVar = (qic) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                nyb.a((myb) obj6);
                if (!((boolean[]) obj5)[0]) {
                    myb d = nyb.d(nybVar, "parseJSON");
                    try {
                        j4dVar.c = j4dVar.i(j4dVar.a, jSONObject);
                    } catch (Exception e2) {
                        nyb.c(nybVar, "error: " + e2);
                        ve4.g(e2, true);
                    }
                    nyb.a(d);
                    qicVar.a(j4dVar);
                    TLRPC.TL_webPage tL_webPage = j4dVar.c;
                    if (tL_webPage != null) {
                        j4d.e.put(tL_webPage, j4dVar);
                    }
                    nyb.b(nybVar);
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
