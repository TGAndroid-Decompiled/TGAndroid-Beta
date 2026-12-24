package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class o01 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public o01(d11 d11Var, int i, b11 b11Var, int i2, t01 t01Var, u01 u01Var) {
        this.a = (byte) 0;
        this.d = d11Var;
        this.b = i;
        this.e = b11Var;
        this.c = i2;
        this.f = t01Var;
        this.h = u01Var;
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
                d11 d11Var = (d11) obj4;
                b11 b11Var = (b11) obj3;
                t01 t01Var = (t01) obj2;
                u01 u01Var = (u01) obj;
                if (i4 == d11Var.b) {
                    int i5 = b11Var.f;
                    String str4 = b11Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = d11Var.d;
                        long j2 = t01Var.a;
                        if (treeMap.get(Long.valueOf(j2)) == t01Var && t01Var.k.get(str4) == b11Var && b11Var.d != null) {
                            s01 s01Var = d11Var.a;
                            long h = s01Var.h();
                            b11Var.d = null;
                            d11Var.v--;
                            byte b2 = u01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            s01Var.a("rejoin needed at video " + j2);
                                            d11Var.e(false);
                                            d11Var.c = (byte) 3;
                                            d11Var.o = h;
                                            s01Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = vu8.o(j2, "resync at video ", " ch ");
                                    o.append(b11Var.b);
                                    s01Var.a(o.toString());
                                    d11Var.z(u01Var.d);
                                    return;
                                }
                                d11Var.A(b11Var.g, h, b11Var.h);
                                b11Var.e = s01Var.j(new tw0(d11Var, t01Var, b11Var, (byte) 4), 100L);
                                return;
                            }
                            b11Var.i = u01Var.b;
                            int i6 = u01Var.c;
                            b11Var.j = i6;
                            t01Var.l += i6;
                            d11Var.x(b11Var.c, i6);
                            d11Var.J.put(str4, Integer.valueOf(b11Var.c));
                            d11Var.i(t01Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                e42 e42Var = (e42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                e42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    e42Var.h = -1;
                    bm.g3(new rw6(e42Var, e42Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase, true, false);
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
                    vx2 vx2Var = (vx2) arrayList.get(i8);
                    e42 e42Var2 = e42Var;
                    String lowerCase2 = yx2.m(r7, vx2Var.i, vx2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = wi6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = vx2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = yx2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = wi6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || nu9.t(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || nu9.t(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = vx2Var.m;
                            if (user2 != null && (p = moc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !nu9.t(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !nu9.t(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!vx2Var.e.isEmpty() || !vx2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(bm.s0(vx2Var.i, vx2Var.j, str5));
                            } else {
                                TLRPC.User user3 = vx2Var.m;
                                if (c == 1) {
                                    arrayList4.add(bm.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(bm.s0("@" + moc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = vx2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(vx2Var);
                            i8++;
                            e42Var = e42Var2;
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
                    e42Var = e42Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                e42 e42Var3 = e42Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = yx2.m(0, Z1.first_name, Z1.last_name).toLowerCase();
                        String S03 = wi6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !nu9.t(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !nu9.t(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = moc.p(Z1);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && Z1.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(bm.s0(Z1.first_name, Z1.last_name, str7));
                                } else {
                                    arrayList4.add(bm.s0("@" + moc.p(Z1), null, "@" + str7));
                                }
                                arrayList3.add(Z1);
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
                bm.g3(new rw6(e42Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                k28 k28Var = (k28) obj;
                t28.e(this.b, this.c, k28Var.j(), new g28(k28Var, (byte) 3), (k0c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            case 3:
                wq9 wq9Var = (wq9) obj3;
                qyb qybVar = (qyb) obj2;
                aq9 aq9Var = (aq9) obj;
                bq9 bq9Var = (bq9) ((xq4) obj4).c;
                if (wq9Var.length() >= i4 && wq9Var.getSelectionStart() != wq9Var.getSelectionEnd() && qybVar.i0(aq9Var.f1(), 0, i3, i4)) {
                    bq9Var.d = true;
                    wq9Var.setSelection(i4);
                    bq9Var.d = false;
                    return;
                }
                return;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = fpc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = fpc.e(i4, str9);
                    if (e == 0) {
                        hashMap.remove(str8);
                        return;
                    } else if ((tLObject instanceof TL_fragment.TL_collectibleInfo) && ((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                        hashMap.remove(str8);
                        fpc.b(i4, str9, e);
                        return;
                    } else {
                        int i13 = i3 + 1;
                        if (i13 < 12) {
                            j = 5000;
                        } else {
                            j = 15000;
                        }
                        fpc.f(i4, j, str9, i13);
                        return;
                    }
                }
                return;
        }
    }

    public o01(e42 e42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = e42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public o01(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, k0c k0cVar, k28 k28Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = k0cVar;
        this.h = k28Var;
    }

    public o01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
