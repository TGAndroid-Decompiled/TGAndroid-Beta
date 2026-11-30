package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class jz0 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jz0(yz0 yz0Var, int i, wz0 wz0Var, int i2, oz0 oz0Var, pz0 pz0Var) {
        this.d = yz0Var;
        this.b = i;
        this.e = wz0Var;
        this.c = i2;
        this.f = oz0Var;
        this.h = pz0Var;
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
                yz0 yz0Var = (yz0) obj4;
                wz0 wz0Var = (wz0) obj3;
                oz0 oz0Var = (oz0) obj2;
                pz0 pz0Var = (pz0) obj;
                if (i4 == yz0Var.b) {
                    int i5 = wz0Var.f;
                    String str4 = wz0Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = yz0Var.d;
                        long j = oz0Var.a;
                        if (treeMap.get(Long.valueOf(j)) == oz0Var && oz0Var.k.get(str4) == wz0Var && wz0Var.d != null) {
                            nz0 nz0Var = yz0Var.a;
                            long h = nz0Var.h();
                            wz0Var.d = null;
                            yz0Var.v--;
                            byte b2 = pz0Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            nz0Var.c("rejoin needed at video " + j);
                                            yz0Var.e(false);
                                            yz0Var.c = (byte) 3;
                                            yz0Var.o = h;
                                            nz0Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = km8.o(j, "resync at video ", " ch ");
                                    o.append(wz0Var.b);
                                    nz0Var.c(o.toString());
                                    yz0Var.z(pz0Var.d);
                                    return;
                                }
                                yz0Var.A(wz0Var.g, h, wz0Var.h);
                                wz0Var.e = nz0Var.j(new tu0(yz0Var, oz0Var, wz0Var, (byte) 5), 100L);
                                return;
                            }
                            wz0Var.i = pz0Var.b;
                            int i6 = pz0Var.c;
                            wz0Var.j = i6;
                            oz0Var.l += i6;
                            yz0Var.x(wz0Var.c, i6);
                            yz0Var.J.put(str4, Integer.valueOf(wz0Var.c));
                            yz0Var.i(oz0Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                c32 c32Var = (c32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                c32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    c32Var.h = -1;
                    gl.d3(new kq6(c32Var, c32Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = sc6.D0().S0(lowerCase, true, false);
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
                    rv2 rv2Var = (rv2) arrayList.get(i8);
                    c32 c32Var2 = c32Var;
                    String lowerCase2 = uv2.m(r7, rv2Var.i, rv2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = sc6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = rv2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = uv2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = sc6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || ck9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || ck9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = rv2Var.m;
                            if (user2 != null && (p = cec.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !ck9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !ck9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!rv2Var.e.isEmpty() || !rv2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(gl.s0(rv2Var.i, rv2Var.j, str5));
                            } else {
                                TLRPC.User user3 = rv2Var.m;
                                if (c == 1) {
                                    arrayList4.add(gl.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(gl.s0("@" + cec.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = rv2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(rv2Var);
                            i8++;
                            c32Var = c32Var2;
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
                    c32Var = c32Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                c32 c32Var3 = c32Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = uv2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = sc6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !ck9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !ck9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = cec.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(gl.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(gl.s0("@" + cec.p(X1), null, "@" + str7));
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
                gl.d3(new kq6(c32Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                hu7 hu7Var = (hu7) obj;
                qu7.e(this.b, this.c, hu7Var.j(), new du7(hu7Var, (byte) 3), (kqb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                mi9 mi9Var = (mi9) obj3;
                qob qobVar = (qob) obj2;
                rh9 rh9Var = (rh9) obj;
                sh9 sh9Var = (sh9) ((rn4) obj4).c;
                if (mi9Var.length() >= i4 && mi9Var.getSelectionStart() != mi9Var.getSelectionEnd() && qobVar.i0(rh9Var.S0(), 0, i3, i4)) {
                    sh9Var.d = true;
                    mi9Var.setSelection(i4);
                    sh9Var.d = false;
                    return;
                }
                return;
        }
    }

    public jz0(c32 c32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = c32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public jz0(rn4 rn4Var, mi9 mi9Var, int i, qob qobVar, rh9 rh9Var, int i2) {
        this.d = rn4Var;
        this.e = mi9Var;
        this.b = i;
        this.f = qobVar;
        this.h = rh9Var;
        this.c = i2;
    }

    public jz0(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, kqb kqbVar, hu7 hu7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = kqbVar;
        this.h = hu7Var;
    }
}
