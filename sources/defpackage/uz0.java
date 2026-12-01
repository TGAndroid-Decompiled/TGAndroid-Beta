package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class uz0 implements Runnable {
    public final byte a = 2;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public uz0(j01 j01Var, int i, h01 h01Var, int i2, zz0 zz0Var, a01 a01Var) {
        this.d = j01Var;
        this.b = i;
        this.e = h01Var;
        this.c = i2;
        this.f = zz0Var;
        this.h = a01Var;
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
                j01 j01Var = (j01) obj4;
                h01 h01Var = (h01) obj3;
                zz0 zz0Var = (zz0) obj2;
                a01 a01Var = (a01) obj;
                if (i4 == j01Var.b) {
                    int i5 = h01Var.f;
                    String str4 = h01Var.a;
                    if (i5 == i3) {
                        TreeMap treeMap = j01Var.d;
                        long j = zz0Var.a;
                        if (treeMap.get(Long.valueOf(j)) == zz0Var && zz0Var.k.get(str4) == h01Var && h01Var.d != null) {
                            yz0 yz0Var = j01Var.a;
                            long h = yz0Var.h();
                            h01Var.d = null;
                            j01Var.v--;
                            byte b2 = a01Var.a;
                            if (b2 != 0) {
                                if (b2 != 1) {
                                    if (b2 != 2) {
                                        if (b2 == 3) {
                                            yz0Var.c("rejoin needed at video " + j);
                                            j01Var.e(false);
                                            j01Var.c = (byte) 3;
                                            j01Var.o = h;
                                            yz0Var.f();
                                            return;
                                        }
                                        return;
                                    }
                                    StringBuilder o = yo8.o(j, "resync at video ", " ch ");
                                    o.append(h01Var.b);
                                    yz0Var.c(o.toString());
                                    j01Var.z(a01Var.d);
                                    return;
                                }
                                j01Var.A(h01Var.g, h, h01Var.h);
                                h01Var.e = yz0Var.j(new fv0(j01Var, zz0Var, h01Var, (byte) 5), 100L);
                                return;
                            }
                            h01Var.i = a01Var.b;
                            int i6 = a01Var.c;
                            h01Var.j = i6;
                            zz0Var.l += i6;
                            j01Var.x(h01Var.c, i6);
                            j01Var.J.put(str4, Integer.valueOf(h01Var.c));
                            j01Var.i(zz0Var, h);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                s32 s32Var = (s32) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                s32Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    s32Var.h = -1;
                    gl.d3(new ls6(s32Var, s32Var.h, new ArrayList(), new ArrayList(), (byte) 14));
                    return;
                }
                String S0 = ve6.D0().S0(lowerCase, true, false);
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
                    mw2 mw2Var = (mw2) arrayList.get(i8);
                    s32 s32Var2 = s32Var;
                    String lowerCase2 = pw2.m(r7, mw2Var.i, mw2Var.j).toLowerCase();
                    ArrayList arrayList5 = arrayList;
                    String S02 = ve6.D0().S0(lowerCase2, true, r7);
                    TLRPC.User user = mw2Var.m;
                    String[] strArr2 = strArr;
                    if (user != null) {
                        String lowerCase3 = pw2.m(r7, user.first_name, user.last_name).toLowerCase();
                        str2 = ve6.D0().S0(lowerCase2, true, r7);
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
                        if ((str != null && (str.startsWith(str5) || mm9.s(" ", str5, str))) || (str2 != null && (str2.startsWith(str5) || mm9.s(" ", str5, str2)))) {
                            str3 = str;
                            c = 1;
                        } else {
                            str3 = str;
                            TLRPC.User user2 = mw2Var.m;
                            if (user2 != null && (p = ogc.p(user2)) != null && p.startsWith(str5)) {
                                c = 2;
                            } else if (!lowerCase2.startsWith(str5) && !mm9.s(" ", str5, lowerCase2) && (S02 == null || (!S02.startsWith(str5) && !mm9.s(" ", str5, S02)))) {
                                c = c2;
                            } else {
                                c = 3;
                            }
                        }
                        String str6 = lowerCase2;
                        if (c != 0 && (!mw2Var.e.isEmpty() || !mw2Var.g.isEmpty())) {
                            if (c == 3) {
                                arrayList4.add(gl.s0(mw2Var.i, mw2Var.j, str5));
                            } else {
                                TLRPC.User user3 = mw2Var.m;
                                if (c == 1) {
                                    arrayList4.add(gl.s0(user3.first_name, user3.last_name, str5));
                                } else {
                                    arrayList4.add(gl.s0("@" + ogc.p(user3), null, "@" + str5));
                                }
                            }
                            TLRPC.User user4 = mw2Var.m;
                            if (user4 != null) {
                                longSparseIntArray.put(user4.id, 1);
                            }
                            arrayList3.add(mw2Var);
                            i8++;
                            s32Var = s32Var2;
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
                    s32Var = s32Var2;
                    arrayList = arrayList5;
                    strArr = strArr2;
                    r7 = 0;
                }
                s32 s32Var3 = s32Var;
                String[] strArr3 = strArr;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i11);
                    if (longSparseIntArray.indexOfKey(tL_contact.user_id) < 0) {
                        TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(tL_contact.user_id));
                        String lowerCase4 = pw2.m(0, X1.first_name, X1.last_name).toLowerCase();
                        String S03 = ve6.D0().S0(lowerCase4, true, false);
                        if (lowerCase4.equals(S03)) {
                            S03 = null;
                        }
                        int i12 = 0;
                        char c3 = 0;
                        while (i12 < i7) {
                            String str7 = strArr3[i12];
                            if (!lowerCase4.startsWith(str7) && !mm9.s(" ", str7, lowerCase4) && (S03 == null || (!S03.startsWith(str7) && !mm9.s(" ", str7, S03)))) {
                                i2 = i11;
                                String p2 = ogc.p(X1);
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
                                    arrayList4.add(gl.s0("@" + ogc.p(X1), null, "@" + str7));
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
                gl.d3(new ls6(s32Var3, this.c, arrayList3, arrayList4, (byte) 14));
                return;
            case 2:
                tw7 tw7Var = (tw7) obj;
                cx7.e(this.b, this.c, tw7Var.j(), new pw7(tw7Var, (byte) 3), (ysb) obj2, (Context) obj4, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj3);
                return;
            default:
                wk9 wk9Var = (wk9) obj3;
                erb erbVar = (erb) obj2;
                bk9 bk9Var = (bk9) obj;
                ck9 ck9Var = (ck9) ((ap4) obj4).c;
                if (wk9Var.length() >= i4 && wk9Var.getSelectionStart() != wk9Var.getSelectionEnd() && erbVar.i0(bk9Var.Y0(), 0, i3, i4)) {
                    ck9Var.d = true;
                    wk9Var.setSelection(i4);
                    ck9Var.d = false;
                    return;
                }
                return;
        }
    }

    public uz0(s32 s32Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.d = s32Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public uz0(ap4 ap4Var, wk9 wk9Var, int i, erb erbVar, bk9 bk9Var, int i2) {
        this.d = ap4Var;
        this.e = wk9Var;
        this.b = i;
        this.f = erbVar;
        this.h = bk9Var;
        this.c = i2;
    }

    public uz0(Context context, int i, int i2, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer, ysb ysbVar, tw7 tw7Var) {
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = tL_messageActionStarGiftOnchainOffer;
        this.f = ysbVar;
        this.h = tw7Var;
    }
}
