package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class m01 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m01(b11 b11Var, int i, z01 z01Var, int i2, r01 r01Var, s01 s01Var) {
        this.d = b11Var;
        this.b = i;
        this.e = z01Var;
        this.c = i2;
        this.f = r01Var;
        this.h = s01Var;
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
                b11 b11Var = (b11) obj4;
                z01 z01Var = (z01) obj3;
                r01 r01Var = (r01) obj2;
                s01 s01Var = (s01) obj;
                if (i4 == b11Var.b) {
                    int i5 = z01Var.f;
                    String str4 = z01Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = b11Var.d;
                        long j = r01Var.a;
                        if (treeMap.get(Long.valueOf(j)) == r01Var && r01Var.k.get(str4) == z01Var && z01Var.d != null) {
                            q01 q01Var = b11Var.a;
                            long h = q01Var.h();
                            z01Var.d = null;
                            b11Var.v--;
                            byte b2 = s01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            q01Var.a("rejoin needed at video " + j);
                                            b11Var.e(false);
                                            b11Var.c = (byte) 3;
                                            b11Var.o = h;
                                            q01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = er8.o(j, "resync at video ", " ch ");
                                    o.append(z01Var.b);
                                    q01Var.a(o.toString());
                                    b11Var.z(s01Var.d);
                                    return;
                                }
                                b11Var.A(z01Var.g, h, z01Var.h);
                                z01Var.e = q01Var.j(new xv0(b11Var, r01Var, z01Var, (byte) 5), 100L);
                                return;
                            }
                            z01Var.i = s01Var.b;
                            int i6 = s01Var.c;
                            z01Var.j = i6;
                            r01Var.l += i6;
                            b11Var.x(z01Var.c, i6);
                            b11Var.J.put(str4, Integer.valueOf(z01Var.c));
                            b11Var.i(r01Var, h);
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
                    ul.e3(new vt6(k42Var, k42Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = fg6.D0().S0(lowerCase, true, false);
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
                    kx2 kx2Var = (kx2) arrayList.get(i8);
                    k42 k42Var2 = k42Var;
                    String lowerCase2 = nx2.m(r7, kx2Var.i, kx2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = fg6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = kx2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = nx2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = fg6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || to9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || to9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = kx2Var.m;
                            if (user2 != null && (p = ijc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !to9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !to9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!kx2Var.e.isEmpty() || !kx2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(ul.s0(kx2Var.i, kx2Var.j, str5));
                            } else {
                                TLRPC.User user3 = kx2Var.m;
                                if (c == 1) {
                                    arrayList4.add(ul.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(ul.s0("@" + ijc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = kx2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(kx2Var);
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
                        TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = nx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = fg6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !to9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !to9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = ijc.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(ul.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(ul.s0("@" + ijc.p(X1), null, "@" + str7));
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
                ul.e3(new vt6(k42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                az7 az7Var = (az7) obj;
                jz7.e(this.b, this.c, az7Var.j(), new wy7(az7Var, (byte) 3), (nvb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                en9 en9Var = (en9) obj3;
                ttb ttbVar = (ttb) obj2;
                jm9 jm9Var = (jm9) obj;
                km9 km9Var = (km9) ((xp4) obj4).c;
                if (en9Var.length() >= i4 && en9Var.getSelectionStart() != en9Var.getSelectionEnd() && ttbVar.i0(jm9Var.L0(), 0, i3, i4)) {
                    km9Var.d = true;
                    en9Var.setSelection(i4);
                    km9Var.d = false;
                    return;
                }
                return;
        }
    }

    public m01(k42 k42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = k42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public m01(xp4 xp4Var, en9 en9Var, int i, ttb ttbVar, jm9 jm9Var, int i2) {
        this.d = xp4Var;
        this.e = en9Var;
        this.b = i;
        this.f = ttbVar;
        this.h = jm9Var;
        this.c = i2;
    }

    public m01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, nvb nvbVar, az7 az7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = nvbVar;
        this.h = az7Var;
    }
}
