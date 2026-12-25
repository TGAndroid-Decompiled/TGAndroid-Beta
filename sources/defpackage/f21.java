package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class f21 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public f21(u21 u21Var, int i, s21 s21Var, int i2, k21 k21Var, l21 l21Var) {
        this.a = (byte) 0;
        this.d = u21Var;
        this.b = i;
        this.e = s21Var;
        this.c = i2;
        this.f = k21Var;
        this.h = l21Var;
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
                u21 u21Var = (u21) obj4;
                s21 s21Var = (s21) obj3;
                k21 k21Var = (k21) obj2;
                l21 l21Var = (l21) obj;
                if (i4 == u21Var.b) {
                    int i5 = s21Var.f;
                    String str4 = s21Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = u21Var.d;
                        long j2 = k21Var.a;
                        if (treeMap.get(Long.valueOf(j2)) == k21Var && k21Var.k.get(str4) == s21Var && s21Var.d != null) {
                            j21 j21Var = u21Var.a;
                            long h = j21Var.h();
                            s21Var.d = null;
                            u21Var.v--;
                            byte b2 = l21Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            j21Var.a("rejoin needed at video " + j2);
                                            u21Var.e(false);
                                            u21Var.c = (byte) 3;
                                            u21Var.o = h;
                                            j21Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = k09.o(j2, "resync at video ", " ch ");
                                    o.append(s21Var.b);
                                    j21Var.a(o.toString());
                                    u21Var.z(l21Var.d);
                                    return;
                                }
                                u21Var.A(s21Var.g, h, s21Var.h);
                                s21Var.e = j21Var.j(new jy0(u21Var, k21Var, s21Var, (byte) 4), 100L);
                                return;
                            }
                            s21Var.i = l21Var.b;
                            int i6 = l21Var.c;
                            s21Var.j = i6;
                            k21Var.l += i6;
                            u21Var.x(s21Var.c, i6);
                            u21Var.J.put(str4, Integer.valueOf(s21Var.c));
                            u21Var.i(k21Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                h62 h62Var = (h62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                h62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    h62Var.h = -1;
                    cn.g3(new g27(h62Var, h62Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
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
                    e03 e03Var = (e03) arrayList.get(i8);
                    h62 h62Var2 = h62Var;
                    String lowerCase2 = h03.m(r7, e03Var.i, e03Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = uo6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = e03Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = h03.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = uo6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || hd9.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || hd9.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = e03Var.m;
                            if (user2 != null && (p = lvc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !hd9.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !hd9.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!e03Var.e.isEmpty() || !e03Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(cn.s0(e03Var.i, e03Var.j, str5));
                            } else {
                                TLRPC.User user3 = e03Var.m;
                                if (c == 1) {
                                    arrayList4.add(cn.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(cn.s0("@" + lvc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = e03Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(e03Var);
                            i8++;
                            h62Var = h62Var2;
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
                    h62Var = h62Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                h62 h62Var3 = h62Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User b22 = cq7.w1(i4).b2(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = h03.m(0, b22.first_name, b22.last_name).toLowerCase();
                        String S03 = uo6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !hd9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !hd9.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = lvc.p(b22);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && b22.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(cn.s0(b22.first_name, b22.last_name, str7));
                                } else {
                                    arrayList4.add(cn.s0("@" + lvc.p(b22), null, "@" + str7));
                                }
                                arrayList3.add(b22);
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
                cn.g3(new g27(h62Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                a88 a88Var = (a88) obj;
                j88.e(this.b, this.c, a88Var.j(), new w78(a88Var, (byte) 3), (z6c) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            case 3:
                pw9 pw9Var = (pw9) obj3;
                f5c f5cVar = (f5c) obj2;
                uv9 uv9Var = (uv9) obj;
                vv9 vv9Var = (vv9) ((at4) obj4).c;
                if (pw9Var.length() >= i4 && pw9Var.getSelectionStart() != pw9Var.getSelectionEnd() && f5cVar.i0(uv9Var.V0(), 0, i3, i4)) {
                    vv9Var.d = true;
                    pw9Var.setSelection(i4);
                    vv9Var.d = false;
                    return;
                }
                return;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = gwc.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = gwc.e(i4, str9);
                    if (e == 0) {
                        hashMap.remove(str8);
                        return;
                    } else if ((tLObject instanceof TL_fragment.TL_collectibleInfo) && ((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                        hashMap.remove(str8);
                        gwc.b(i4, str9, e);
                        return;
                    } else {
                        int i13 = i3 + 1;
                        if (i13 < 12) {
                            j = 5000;
                        } else {
                            j = 15000;
                        }
                        gwc.f(i4, j, str9, i13);
                        return;
                    }
                }
                return;
        }
    }

    public f21(h62 h62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = h62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public f21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, z6c z6cVar, a88 a88Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = z6cVar;
        this.h = a88Var;
    }

    public f21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
