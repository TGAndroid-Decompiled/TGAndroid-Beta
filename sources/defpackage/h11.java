package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class h11 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public h11(w11 w11Var, int i, u11 u11Var, int i2, m11 m11Var, n11 n11Var) {
        this.d = w11Var;
        this.b = i;
        this.e = u11Var;
        this.c = i2;
        this.f = m11Var;
        this.h = n11Var;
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
                w11 w11Var = (w11) obj4;
                u11 u11Var = (u11) obj3;
                m11 m11Var = (m11) obj2;
                n11 n11Var = (n11) obj;
                if (i4 == w11Var.b) {
                    int i5 = u11Var.f;
                    String str4 = u11Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = w11Var.d;
                        long j = m11Var.a;
                        if (treeMap.get(Long.valueOf(j)) == m11Var && m11Var.k.get(str4) == u11Var && u11Var.d != null) {
                            l11 l11Var = w11Var.a;
                            long h = l11Var.h();
                            u11Var.d = null;
                            w11Var.v--;
                            byte b2 = n11Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            l11Var.a("rejoin needed at video " + j);
                                            w11Var.e(false);
                                            w11Var.c = (byte) 3;
                                            w11Var.o = h;
                                            l11Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = wz8.o(j, "resync at video ", " ch ");
                                    o.append(u11Var.b);
                                    l11Var.a(o.toString());
                                    w11Var.z(n11Var.d);
                                    return;
                                }
                                w11Var.A(u11Var.g, h, u11Var.h);
                                u11Var.e = l11Var.j(new lx0(w11Var, m11Var, u11Var, (byte) 4), 100L);
                                return;
                            }
                            u11Var.i = n11Var.b;
                            int i6 = n11Var.c;
                            u11Var.j = i6;
                            m11Var.l += i6;
                            w11Var.x(u11Var.c, i6);
                            w11Var.J.put(str4, Integer.valueOf(u11Var.c));
                            w11Var.i(m11Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                m52 m52Var = (m52) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                m52Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    m52Var.h = -1;
                    cm.f3(new i17(m52Var, m52Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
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
                    dz2 dz2Var = (dz2) arrayList.get(i8);
                    m52 m52Var2 = m52Var;
                    String lowerCase2 = gz2.m(r7, dz2Var.i, dz2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = on6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = dz2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = gz2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = on6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || le9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || le9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = dz2Var.m;
                            if (user2 != null && (p = muc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !le9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !le9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!dz2Var.e.isEmpty() || !dz2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(cm.s0(dz2Var.i, dz2Var.j, str5));
                            } else {
                                TLRPC.User user3 = dz2Var.m;
                                if (c == 1) {
                                    arrayList4.add(cm.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(cm.s0("@" + muc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = dz2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(dz2Var);
                            i8++;
                            m52Var = m52Var2;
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
                    m52Var = m52Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                m52 m52Var3 = m52Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = gz2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = on6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !le9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !le9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = muc.p(X1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && X1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(cm.s0(X1.first_name, X1.last_name, str7));
                                } else {
                                    arrayList4.add(cm.s0("@" + muc.p(X1), null, "@" + str7));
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
                cm.f3(new i17(m52Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                i78 i78Var = (i78) obj;
                r78.e(this.b, this.c, i78Var.j(), new e78(i78Var, (byte) 3), (f6c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                yv9 yv9Var = (yv9) obj3;
                k4c k4cVar = (k4c) obj2;
                cv9 cv9Var = (cv9) obj;
                dv9 dv9Var = (dv9) ((bb4) obj4).c;
                if (yv9Var.length() >= i4 && yv9Var.getSelectionStart() != yv9Var.getSelectionEnd() && k4cVar.i0(cv9Var.X0(), 0, i3, i4)) {
                    dv9Var.d = true;
                    yv9Var.setSelection(i4);
                    dv9Var.d = false;
                    return;
                }
                return;
        }
    }

    public h11(m52 m52Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = m52Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public h11(bb4 bb4Var, yv9 yv9Var, int i, k4c k4cVar, cv9 cv9Var, int i2) {
        this.d = bb4Var;
        this.e = yv9Var;
        this.b = i;
        this.f = k4cVar;
        this.h = cv9Var;
        this.c = i2;
    }

    public h11(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, f6c f6cVar, i78 i78Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = f6cVar;
        this.h = i78Var;
    }
}
