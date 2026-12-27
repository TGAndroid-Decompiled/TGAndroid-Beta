package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class b21 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public b21(q21 q21Var, int i, o21 o21Var, int i2, g21 g21Var, h21 h21Var) {
        this.a = (byte) 0;
        this.d = q21Var;
        this.b = i;
        this.e = o21Var;
        this.c = i2;
        this.f = g21Var;
        this.h = h21Var;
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
                q21 q21Var = (q21) obj4;
                o21 o21Var = (o21) obj3;
                g21 g21Var = (g21) obj2;
                h21 h21Var = (h21) obj;
                if (i4 == q21Var.b) {
                    int i5 = o21Var.f;
                    String str4 = o21Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = q21Var.d;
                        long j2 = g21Var.a;
                        if (treeMap.get(Long.valueOf(j2)) == g21Var && g21Var.k.get(str4) == o21Var && o21Var.d != null) {
                            f21 f21Var = q21Var.a;
                            long h = f21Var.h();
                            o21Var.d = null;
                            q21Var.v--;
                            byte b2 = h21Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            f21Var.a("rejoin needed at video " + j2);
                                            q21Var.e(false);
                                            q21Var.c = (byte) 3;
                                            q21Var.o = h;
                                            f21Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = g19.o(j2, "resync at video ", " ch ");
                                    o.append(o21Var.b);
                                    f21Var.a(o.toString());
                                    q21Var.z(h21Var.d);
                                    return;
                                }
                                q21Var.A(o21Var.g, h, o21Var.h);
                                o21Var.e = f21Var.j(new fy0(q21Var, g21Var, o21Var, (byte) 4), 100L);
                                return;
                            }
                            o21Var.i = h21Var.b;
                            int i6 = h21Var.c;
                            o21Var.j = i6;
                            g21Var.l += i6;
                            q21Var.x(o21Var.c, i6);
                            q21Var.J.put(str4, Integer.valueOf(o21Var.c));
                            q21Var.i(g21Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                c62 c62Var = (c62) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                c62Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    c62Var.h = -1;
                    an.h3(new n27(c62Var, c62Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = qo6.D0().S0(lowerCase, true, false);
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
                    yz2 yz2Var = (yz2) arrayList.get(i8);
                    c62 c62Var2 = c62Var;
                    String lowerCase2 = b03.m(r7, yz2Var.i, yz2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = qo6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = yz2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = b03.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = qo6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || de9.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || de9.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = yz2Var.m;
                            if (user2 != null && (p = zfe.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !de9.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !de9.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!yz2Var.e.isEmpty() || !yz2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(an.s0(yz2Var.i, yz2Var.j, str5));
                            } else {
                                TLRPC.User user3 = yz2Var.m;
                                if (c == 1) {
                                    arrayList4.add(an.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(an.s0("@" + zfe.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = yz2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(yz2Var);
                            i8++;
                            c62Var = c62Var2;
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
                    c62Var = c62Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                c62 c62Var3 = c62Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User b22 = kq7.w1(i4).b2(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = b03.m(0, b22.first_name, b22.last_name).toLowerCase();
                        String S03 = qo6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !de9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !de9.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = zfe.p(b22);
                                if (p2 != null && p2.startsWith(str7)) {
                                    c3 = 2;
                                }
                            } else {
                                i2 = i11;
                                c3 = 1;
                            }
                            if (c3 != 0 && b22.phone != null) {
                                if (c3 == 1) {
                                    arrayList4.add(an.s0(b22.first_name, b22.last_name, str7));
                                } else {
                                    arrayList4.add(an.s0("@" + zfe.p(b22), null, "@" + str7));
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
                an.h3(new n27(c62Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                s88 s88Var = (s88) obj;
                b98.e(this.b, this.c, s88Var.j(), new o88(s88Var, (byte) 3), (krd) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            case 3:
                ix9 ix9Var = (ix9) obj3;
                qpd qpdVar = (qpd) obj2;
                nw9 nw9Var = (nw9) obj;
                ow9 ow9Var = (ow9) ((us4) obj4).c;
                if (ix9Var.length() >= i4 && ix9Var.getSelectionStart() != ix9Var.getSelectionEnd() && qpdVar.i0(nw9Var.Y0(), 0, i3, i4)) {
                    ow9Var.d = true;
                    ix9Var.setSelection(i4);
                    ow9Var.d = false;
                    return;
                }
                return;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = uge.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = uge.e(i4, str9);
                    if (e == 0) {
                        hashMap.remove(str8);
                        return;
                    } else if ((tLObject instanceof TL_fragment.TL_collectibleInfo) && ((TL_fragment.TL_collectibleInfo) tLObject).bot_allowed) {
                        hashMap.remove(str8);
                        uge.b(i4, str9, e);
                        return;
                    } else {
                        int i13 = i3 + 1;
                        if (i13 < 12) {
                            j = 5000;
                        } else {
                            j = 15000;
                        }
                        uge.f(i4, j, str9, i13);
                        return;
                    }
                }
                return;
        }
    }

    public b21(c62 c62Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = c62Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public b21(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, krd krdVar, s88 s88Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = krdVar;
        this.h = s88Var;
    }

    public b21(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
