package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class r01 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public r01(g11 g11Var, int i, e11 e11Var, int i2, w01 w01Var, x01 x01Var) {
        this.d = g11Var;
        this.b = i;
        this.e = e11Var;
        this.c = i2;
        this.f = w01Var;
        this.h = x01Var;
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
                g11 g11Var = (g11) obj4;
                e11 e11Var = (e11) obj3;
                w01 w01Var = (w01) obj2;
                x01 x01Var = (x01) obj;
                if (i4 == g11Var.b) {
                    int i5 = e11Var.f;
                    String str4 = e11Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = g11Var.d;
                        long j = w01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == w01Var && w01Var.k.get(str4) == e11Var && e11Var.d != null) {
                            v01 v01Var = g11Var.a;
                            long h = v01Var.h();
                            e11Var.d = null;
                            g11Var.v--;
                            byte b2 = x01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            v01Var.a("rejoin needed at video " + j);
                                            g11Var.e(false);
                                            g11Var.c = (byte) 3;
                                            g11Var.o = h;
                                            v01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = zs8.o(j, "resync at video ", " ch ");
                                    o.append(e11Var.b);
                                    v01Var.a(o.toString());
                                    g11Var.z(x01Var.d);
                                    return;
                                }
                                g11Var.A(e11Var.g, h, e11Var.h);
                                e11Var.e = v01Var.j(new xw0(g11Var, w01Var, e11Var, (byte) 4), 100L);
                                return;
                            }
                            e11Var.i = x01Var.b;
                            int i6 = x01Var.c;
                            e11Var.j = i6;
                            w01Var.l += i6;
                            g11Var.x(e11Var.c, i6);
                            g11Var.J.put(str4, Integer.valueOf(e11Var.c));
                            g11Var.i(w01Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                k42 k42Var = (k42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                k42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    k42Var.h = -1;
                    bm.f3(new jv6(k42Var, k42Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = fi6.D0().S0(lowerCase, true, false);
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
                    yx2 yx2Var = (yx2) arrayList.get(i8);
                    k42 k42Var2 = k42Var;
                    String lowerCase2 = by2.m(r7, yx2Var.i, yx2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = fi6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = yx2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = by2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = fi6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || ms9.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || ms9.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = yx2Var.m;
                            if (user2 != null && (p = klc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !ms9.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !ms9.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!yx2Var.e.isEmpty() || !yx2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(bm.s0(yx2Var.i, yx2Var.j, str5));
                            } else {
                                TLRPC.User user3 = yx2Var.m;
                                if (c == 1) {
                                    arrayList4.add(bm.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(bm.s0("@" + klc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = yx2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(yx2Var);
                            i8++;
                            k42Var = k42Var2;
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
                    k42Var = k42Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                k42 k42Var3 = k42Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User X1 = ij7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = by2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = fi6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !ms9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !ms9.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = klc.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(bm.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(bm.s0("@" + klc.p(X1), null, "@" + str7));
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
                bm.f3(new jv6(k42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                r08 r08Var = (r08) obj;
                a18.e(this.b, this.c, r08Var.j(), new n08(r08Var, (byte) 3), (rxb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                vo9 vo9Var = (vo9) obj3;
                yvb yvbVar = (yvb) obj2;
                zn9 zn9Var = (zn9) obj;
                ao9 ao9Var = (ao9) ((oq4) obj4).c;
                if (vo9Var.length() >= i4 && vo9Var.getSelectionStart() != vo9Var.getSelectionEnd() && yvbVar.i0(zn9Var.P0(), 0, i3, i4)) {
                    ao9Var.d = true;
                    vo9Var.setSelection(i4);
                    ao9Var.d = false;
                    return;
                }
                return;
        }
    }

    public r01(k42 k42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = k42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public r01(oq4 oq4Var, vo9 vo9Var, int i, yvb yvbVar, zn9 zn9Var, int i2) {
        this.d = oq4Var;
        this.e = vo9Var;
        this.b = i;
        this.f = yvbVar;
        this.h = zn9Var;
        this.c = i2;
    }

    public r01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, rxb rxbVar, r08 r08Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = rxbVar;
        this.h = r08Var;
    }
}
