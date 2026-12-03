package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class g01 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public g01(v01 v01Var, int i, t01 t01Var, int i2, l01 l01Var, m01 m01Var) {
        this.d = v01Var;
        this.b = i;
        this.e = t01Var;
        this.c = i2;
        this.f = l01Var;
        this.h = m01Var;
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
                v01 v01Var = (v01) obj4;
                t01 t01Var = (t01) obj3;
                l01 l01Var = (l01) obj2;
                m01 m01Var = (m01) obj;
                if (i4 == v01Var.b) {
                    int i5 = t01Var.f;
                    String str4 = t01Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = v01Var.d;
                        long j = l01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == l01Var && l01Var.k.get(str4) == t01Var && t01Var.d != null) {
                            k01 k01Var = v01Var.a;
                            long h = k01Var.h();
                            t01Var.d = null;
                            v01Var.v--;
                            byte b2 = m01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            k01Var.c("rejoin needed at video " + j);
                                            v01Var.e(false);
                                            v01Var.c = (byte) 3;
                                            v01Var.o = h;
                                            k01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = np8.o(j, "resync at video ", " ch ");
                                    o.append(t01Var.b);
                                    k01Var.c(o.toString());
                                    v01Var.z(m01Var.d);
                                    return;
                                }
                                v01Var.A(t01Var.g, h, t01Var.h);
                                t01Var.e = k01Var.j(new rv0(v01Var, l01Var, t01Var, (byte) 5), 100L);
                                return;
                            }
                            t01Var.i = m01Var.b;
                            int i6 = m01Var.c;
                            t01Var.j = i6;
                            l01Var.l += i6;
                            v01Var.x(t01Var.c, i6);
                            v01Var.J.put(str4, Integer.valueOf(t01Var.c));
                            v01Var.i(l01Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                f42 f42Var = (f42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                f42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    f42Var.h = -1;
                    ol.d3(new dt6(f42Var, f42Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase, true, false);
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
                    fx2 fx2Var = (fx2) arrayList.get(i8);
                    f42 f42Var2 = f42Var;
                    String lowerCase2 = ix2.m(r7, fx2Var.i, fx2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = of6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = fx2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = ix2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = of6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || cn9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || cn9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = fx2Var.m;
                            if (user2 != null && (p = lhc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !cn9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !cn9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!fx2Var.e.isEmpty() || !fx2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(ol.s0(fx2Var.i, fx2Var.j, str5));
                            } else {
                                TLRPC.User user3 = fx2Var.m;
                                if (c == 1) {
                                    arrayList4.add(ol.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(ol.s0("@" + lhc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = fx2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(fx2Var);
                            i8++;
                            f42Var = f42Var2;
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
                    f42Var = f42Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                f42 f42Var3 = f42Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = ix2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = of6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !cn9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !cn9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = lhc.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(ol.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(ol.s0("@" + lhc.p(X1), null, "@" + str7));
                                }
                                arrayList3.add(X1);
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
                ol.d3(new dt6(f42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                jx7 jx7Var = (jx7) obj;
                sx7.e(this.b, this.c, jx7Var.j(), new fx7(jx7Var, (byte) 3), (rtb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                ml9 ml9Var = (ml9) obj3;
                yrb yrbVar = (yrb) obj2;
                rk9 rk9Var = (rk9) obj;
                sk9 sk9Var = (sk9) ((sp4) obj4).c;
                if (ml9Var.length() >= i4 && ml9Var.getSelectionStart() != ml9Var.getSelectionEnd() && yrbVar.i0(rk9Var.S0(), 0, i3, i4)) {
                    sk9Var.d = true;
                    ml9Var.setSelection(i4);
                    sk9Var.d = false;
                    return;
                }
                return;
        }
    }

    public g01(f42 f42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = f42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public g01(sp4 sp4Var, ml9 ml9Var, int i, yrb yrbVar, rk9 rk9Var, int i2) {
        this.d = sp4Var;
        this.e = ml9Var;
        this.b = i;
        this.f = yrbVar;
        this.h = rk9Var;
        this.c = i2;
    }

    public g01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, rtb rtbVar, jx7 jx7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = rtbVar;
        this.h = jx7Var;
    }
}
