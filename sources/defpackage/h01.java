package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class h01 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public h01(w01 w01Var, int i, u01 u01Var, int i2, m01 m01Var, n01 n01Var) {
        this.d = w01Var;
        this.b = i;
        this.e = u01Var;
        this.c = i2;
        this.f = m01Var;
        this.h = n01Var;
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
                w01 w01Var = (w01) obj4;
                u01 u01Var = (u01) obj3;
                m01 m01Var = (m01) obj2;
                n01 n01Var = (n01) obj;
                if (i4 == w01Var.b) {
                    int i5 = u01Var.f;
                    String str4 = u01Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = w01Var.d;
                        long j = m01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == m01Var && m01Var.k.get(str4) == u01Var && u01Var.d != null) {
                            l01 l01Var = w01Var.a;
                            long h = l01Var.h();
                            u01Var.d = null;
                            w01Var.v--;
                            byte b2 = n01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            l01Var.a("rejoin needed at video " + j);
                                            w01Var.e(false);
                                            w01Var.c = (byte) 3;
                                            w01Var.o = h;
                                            l01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = xq8.o(j, "resync at video ", " ch ");
                                    o.append(u01Var.b);
                                    l01Var.a(o.toString());
                                    w01Var.z(n01Var.d);
                                    return;
                                }
                                w01Var.A(u01Var.g, h, u01Var.h);
                                u01Var.e = l01Var.j(new sv0(w01Var, m01Var, u01Var, (byte) 5), 100L);
                                return;
                            }
                            u01Var.i = n01Var.b;
                            int i6 = n01Var.c;
                            u01Var.j = i6;
                            m01Var.l += i6;
                            w01Var.x(u01Var.c, i6);
                            w01Var.J.put(str4, Integer.valueOf(u01Var.c));
                            w01Var.i(m01Var, h);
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
                    pl.e3(new pt6(f42Var, f42Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = ag6.D0().S0(lowerCase, true, false);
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
                    String S02 = ag6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = fx2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = ix2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = ag6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || io9.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || io9.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = fx2Var.m;
                            if (user2 != null && (p = bjc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !io9.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !io9.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!fx2Var.e.isEmpty() || !fx2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(pl.s0(fx2Var.i, fx2Var.j, str5));
                            } else {
                                TLRPC.User user3 = fx2Var.m;
                                if (c == 1) {
                                    arrayList4.add(pl.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(pl.s0("@" + bjc.p(user3), null, "@" + str5));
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
                        TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = ix2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = ag6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !io9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !io9.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = bjc.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(pl.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(pl.s0("@" + bjc.p(X1), null, "@" + str7));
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
                pl.e3(new pt6(f42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                ty7 ty7Var = (ty7) obj;
                cz7.e(this.b, this.c, ty7Var.j(), new py7(ty7Var, (byte) 3), (hvb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                tm9 tm9Var = (tm9) obj3;
                mtb mtbVar = (mtb) obj2;
                yl9 yl9Var = (yl9) obj;
                zl9 zl9Var = (zl9) ((cq4) obj4).c;
                if (tm9Var.length() >= i4 && tm9Var.getSelectionStart() != tm9Var.getSelectionEnd() && mtbVar.i0(yl9Var.V0(), 0, i3, i4)) {
                    zl9Var.d = true;
                    tm9Var.setSelection(i4);
                    zl9Var.d = false;
                    return;
                }
                return;
        }
    }

    public h01(f42 f42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = f42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public h01(cq4 cq4Var, tm9 tm9Var, int i, mtb mtbVar, yl9 yl9Var, int i2) {
        this.d = cq4Var;
        this.e = tm9Var;
        this.b = i;
        this.f = mtbVar;
        this.h = yl9Var;
        this.c = i2;
    }

    public h01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, hvb hvbVar, ty7 ty7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = hvbVar;
        this.h = ty7Var;
    }
}
