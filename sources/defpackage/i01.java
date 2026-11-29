package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class i01 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public i01(x01 x01Var, int i, v01 v01Var, int i2, n01 n01Var, o01 o01Var) {
        this.d = x01Var;
        this.b = i;
        this.e = v01Var;
        this.c = i2;
        this.f = n01Var;
        this.h = o01Var;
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
                x01 x01Var = (x01) obj4;
                v01 v01Var = (v01) obj3;
                n01 n01Var = (n01) obj2;
                o01 o01Var = (o01) obj;
                if (i4 == x01Var.b) {
                    int i5 = v01Var.f;
                    String str4 = v01Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = x01Var.d;
                        long j = n01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == n01Var && n01Var.k.get(str4) == v01Var && v01Var.d != null) {
                            m01 m01Var = x01Var.a;
                            long h = m01Var.h();
                            v01Var.d = null;
                            x01Var.v--;
                            byte b2 = o01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            m01Var.c("rejoin needed at video " + j);
                                            x01Var.e(false);
                                            x01Var.c = (byte) 3;
                                            x01Var.o = h;
                                            m01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = um8.o(j, "resync at video ", " ch ");
                                    o.append(v01Var.b);
                                    m01Var.c(o.toString());
                                    x01Var.z(o01Var.d);
                                    return;
                                }
                                x01Var.A(v01Var.g, h, v01Var.h);
                                v01Var.e = m01Var.j(new tv0(x01Var, n01Var, v01Var, (byte) 5), 100L);
                                return;
                            }
                            v01Var.i = o01Var.b;
                            int i6 = o01Var.c;
                            v01Var.j = i6;
                            n01Var.l += i6;
                            x01Var.x(v01Var.c, i6);
                            x01Var.J.put(str4, Integer.valueOf(v01Var.c));
                            x01Var.i(n01Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                y32 y32Var = (y32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                y32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    y32Var.h = -1;
                    hm.c3(new er6(y32Var, y32Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = nd6.D0().S0(lowerCase, true, false);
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
                    ow2 ow2Var = (ow2) arrayList.get(i8);
                    y32 y32Var2 = y32Var;
                    String lowerCase2 = rw2.m(r7, ow2Var.i, ow2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = nd6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = ow2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = rw2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = nd6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || mk9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || mk9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = ow2Var.m;
                            if (user2 != null && (p = nec.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !mk9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !mk9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!ow2Var.e.isEmpty() || !ow2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(hm.r0(ow2Var.i, ow2Var.j, str5));
                            } else {
                                TLRPC.User user3 = ow2Var.m;
                                if (c == 1) {
                                    arrayList4.add(hm.r0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(hm.r0("@" + nec.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = ow2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(ow2Var);
                            i8++;
                            y32Var = y32Var2;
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
                    y32Var = y32Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                y32 y32Var3 = y32Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = rw2.m(0, Y1.first_name, Y1.last_name).toLowerCase();
                        String S03 = nd6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !mk9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !mk9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = nec.p(Y1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && Y1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(hm.r0(Y1.first_name, Y1.last_name, str7));
                                } else {
                                    arrayList4.add(hm.r0("@" + nec.p(Y1), null, "@" + str7));
                                }
                                arrayList3.add(Y1);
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
                hm.c3(new er6(y32Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                ru7 ru7Var = (ru7) obj;
                av7.e(this.b, this.c, ru7Var.j(), new nu7(ru7Var, (byte) 3), (wqb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                vi9 vi9Var = (vi9) obj3;
                cpb cpbVar = (cpb) obj2;
                zh9 zh9Var = (zh9) obj;
                ai9 ai9Var = (ai9) ((do4) obj4).c;
                if (vi9Var.length() >= i4 && vi9Var.getSelectionStart() != vi9Var.getSelectionEnd() && cpbVar.i0(zh9Var.S0(), 0, i3, i4)) {
                    ai9Var.d = true;
                    vi9Var.setSelection(i4);
                    ai9Var.d = false;
                    return;
                }
                return;
        }
    }

    public i01(y32 y32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = y32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public i01(do4 do4Var, vi9 vi9Var, int i, cpb cpbVar, zh9 zh9Var, int i2) {
        this.d = do4Var;
        this.e = vi9Var;
        this.b = i;
        this.f = cpbVar;
        this.h = zh9Var;
        this.c = i2;
    }

    public i01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, wqb wqbVar, ru7 ru7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = wqbVar;
        this.h = ru7Var;
    }
}
