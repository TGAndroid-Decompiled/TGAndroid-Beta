package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class h21 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public h21(w21 w21Var, int i, u21 u21Var, int i2, m21 m21Var, n21 n21Var) {
        this.a = (byte) 0;
        this.d = w21Var;
        this.b = i;
        this.e = u21Var;
        this.c = i2;
        this.f = m21Var;
        this.h = n21Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        String str;
        String str2;
        String str3;
        char c;
        String p;
        long j;
        byte b = this.a;
        int i3 = this.c;
        ?? r7 = 0;
        int i4 = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                w21 w21Var = (w21) obj4;
                u21 u21Var = (u21) obj3;
                m21 m21Var = (m21) obj2;
                n21 n21Var = (n21) obj;
                if (i4 == w21Var.b) {
                    int i5 = u21Var.f;
                    String str4 = u21Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = w21Var.d;
                        long j2 = m21Var.a;
                        if (treeMap.get(Long.valueOf(j2)) == m21Var && m21Var.k.get(str4) == u21Var && u21Var.d != null) {
                            l21 l21Var = w21Var.a;
                            long h = l21Var.h();
                            u21Var.d = null;
                            w21Var.v--;
                            byte b2 = n21Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            l21Var.a("rejoin needed at video " + j2);
                                            w21Var.e(false);
                                            w21Var.c = (byte) 3;
                                            w21Var.o = h;
                                            l21Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = j19.o(j2, "resync at video ", " ch ");
                                    o.append(u21Var.b);
                                    l21Var.a(o.toString());
                                    w21Var.z(n21Var.d);
                                    return;
                                }
                                w21Var.A(u21Var.g, h, u21Var.h);
                                u21Var.e = l21Var.j(new ky0(w21Var, m21Var, u21Var, (byte) 4), 100L);
                                return;
                            }
                            u21Var.i = n21Var.b;
                            int i6 = n21Var.c;
                            u21Var.j = i6;
                            m21Var.l += i6;
                            w21Var.x(u21Var.c, i6);
                            w21Var.J.put(str4, Integer.valueOf(u21Var.c));
                            w21Var.i(m21Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                j62 j62Var = (j62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                j62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    j62Var.h = -1;
                    cn.g3(new u27(j62Var, j62Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = xo6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i7 = i + 1;
                String[] strArr = new String[i7];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    g03 g03Var = (g03) arrayList.get(i8);
                    j62 j62Var2 = j62Var;
                    String lowerCase2 = j03.m(r7, g03Var.i, g03Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = xo6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = g03Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = j03.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = xo6.D0().S0(lowerCase2, true, r7);
                        str = lowerCase3;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (lowerCase2.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r7;
                    int i9 = r7;
                    while (i9 < i7) {
                        int i10 = i9;
                        String str5 = strArr2[i10];
                        if ((str != null && (str.startsWith(str5) || dg9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || dg9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = g03Var.m;
                            if (user2 != null && (p = uwc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !dg9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !dg9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!g03Var.e.isEmpty() || !g03Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(cn.s0(g03Var.i, g03Var.j, str5));
                            } else {
                                TLRPC.User user3 = g03Var.m;
                                if (c == 1) {
                                    arrayList4.add(cn.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(cn.s0("@" + uwc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = g03Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(g03Var);
                            i8++;
                            j62Var = j62Var2;
                            arrayList = arrayList5;
                            strArr = strArr2;
                            r7 = 0;
                        } else {
                            lowerCase2 = str6;
                            c2 = c;
                            str = str3;
                            i9 = i10 + 1;
                        }
                    }
                    i8++;
                    j62Var = j62Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                j62 j62Var3 = j62Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = j03.m(0, a2.first_name, a2.last_name).toLowerCase();
                        String S03 = xo6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !dg9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !dg9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = uwc.p(a2);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && a2.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(cn.s0(a2.first_name, a2.last_name, str7));
                                } else {
                                    arrayList4.add(cn.s0("@" + uwc.p(a2), null, "@" + str7));
                                }
                                arrayList3.add(a2);
                                i11 = i2 + 1;
                            } else {
                                i12++;
                                i11 = i2;
                            }
                        }
                    }
                    i2 = i11;
                    i11 = i2 + 1;
                }
                cn.g3(new u27(j62Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                x88 x88Var = (x88) obj;
                g98.e(this.b, this.c, x88Var.j(), new t88(x88Var, (byte) 3), (h8c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            case 3:
                px9 px9Var = (px9) obj3;
                m6c m6cVar = (m6c) obj2;
                uw9 uw9Var = (uw9) obj;
                vw9 vw9Var = (vw9) ((ct4) obj4).c;
                if (px9Var.length() >= i4 && px9Var.getSelectionStart() != px9Var.getSelectionEnd() && m6cVar.i0(uw9Var.W0(), 0, i3, i4)) {
                    vw9Var.d = true;
                    px9Var.setSelection(i4);
                    vw9Var.d = false;
                    return;
                }
                return;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = oxc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = oxc.e(i4, str9);
                    if (e == 0) {
                        hashMap.remove(str8);
                        return;
                    } else if ((tLObject instanceof TL_fragment.TL_collectibleInfo) && ((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                        hashMap.remove(str8);
                        oxc.b(i4, str9, e);
                        return;
                    } else {
                        int i13 = i3 + 1;
                        if (i13 < 12) {
                            j = 5000;
                        } else {
                            j = 15000;
                        }
                        oxc.f(i4, j, str9, i13);
                        return;
                    }
                }
                return;
        }
    }

    public h21(j62 j62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = j62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public h21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, h8c h8cVar, x88 x88Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = h8cVar;
        this.h = x88Var;
    }

    public h21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
