package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class gj3 {
    public static boolean A(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return false;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
            return false;
        }
        return true;
    }

    public static boolean B(long j) {
        if ((4611686018427387904L & j) != 0 && (j & Long.MIN_VALUE) == 0) {
            return true;
        }
        return false;
    }

    public static boolean C(long j) {
        if ((2305843009213693952L & j) != 0 && (j & Long.MIN_VALUE) == 0) {
            return true;
        }
        return false;
    }

    public static boolean D(long j) {
        if (!B(j) && !C(j) && j > 0) {
            return true;
        }
        return false;
    }

    public static long E(long j) {
        return (j & 4294967295L) | 4611686018427387904L;
    }

    public static long F(int i) {
        return i | 2305843009213693952L;
    }

    public static String G(ImageReceiver imageReceiver, sd0 sd0Var, TLObject tLObject) {
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            if (faf.B(k2dVar)) {
                String M0 = fj6.M0(2131745795, null);
                if (sd0Var != null) {
                    sd0Var.f(12);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(null, sd0Var, null);
                }
                return M0;
            } else if (faf.D(k2dVar)) {
                String M02 = fj6.M0(2131745430, null);
                if (sd0Var != null) {
                    sd0Var.f(1);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(null, sd0Var, null);
                }
                return M02;
            } else {
                String r = faf.r(k2dVar);
                if (sd0Var != null) {
                    sd0Var.p(k2dVar);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(tLObject, sd0Var, null);
                }
                return r;
            }
        } else if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            String str = bxbVar.title;
            if (sd0Var != null) {
                sd0Var.o(bxbVar);
            }
            if (imageReceiver != null) {
                imageReceiver.S(tLObject, sd0Var, null);
            }
            return str;
        } else {
            return "";
        }
    }

    public static double H(String str, String str2) {
        if (str.length() < str2.length()) {
            str2 = str;
            str = str2;
        }
        int length = str.length();
        if (length == 0) {
            return 1.0d;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        int[] iArr = new int[lowerCase2.length() + 1];
        for (int i = 0; i <= lowerCase.length(); i++) {
            int i2 = i;
            for (int i3 = 0; i3 <= lowerCase2.length(); i3++) {
                if (i == 0) {
                    iArr[i3] = i3;
                } else if (i3 > 0) {
                    int i4 = i3 - 1;
                    int i5 = iArr[i4];
                    if (lowerCase.charAt(i - 1) != lowerCase2.charAt(i4)) {
                        i5 = Math.min(Math.min(i5, i2), iArr[i3]) + 1;
                    }
                    iArr[i4] = i2;
                    i2 = i5;
                }
            }
            if (i > 0) {
                iArr[lowerCase2.length()] = i2;
            }
        }
        return (length - iArr[lowerCase2.length()]) / length;
    }

    public static boolean a(TLRPC.EmojiStatus emojiStatus, TLRPC.EmojiStatus emojiStatus2) {
        if (f(emojiStatus) == f(emojiStatus2) && e(emojiStatus) == e(emojiStatus2) && g(emojiStatus) == g(emojiStatus2)) {
            return true;
        }
        return false;
    }

    public static a4d b(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a4d a4dVar = (a4d) obj;
            if (a4dVar != null && TextUtils.equals(a4dVar.username, str)) {
                return a4dVar;
            }
        }
        return null;
    }

    public static long c(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).bot_verification_icon;
        }
        if (tLObject instanceof bxb) {
            return ((bxb) tLObject).bot_verification_icon;
        }
        return 0L;
    }

    public static long d(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).id;
        }
        if (tLObject instanceof bxb) {
            return -((bxb) tLObject).id;
        }
        return 0L;
    }

    public static long e(TLRPC.EmojiStatus emojiStatus) {
        if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return 0L;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
        if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
            return 0L;
        }
        return tL_emojiStatusCollectible.collectible_id;
    }

    public static long f(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return 0L;
            }
            return tL_emojiStatus.document_id;
        } else if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return 0L;
        } else {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return 0L;
            }
            return tL_emojiStatusCollectible.document_id;
        }
    }

    public static int g(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0) {
                return tL_emojiStatus.until;
            }
            return 0;
        } else if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0) {
                return tL_emojiStatusCollectible.until;
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static int h(long j) {
        return (int) (j & 4294967295L);
    }

    public static long i(g0c g0cVar, d1c d1cVar) {
        int i;
        if (d1cVar != null && (i = d1cVar.date) >= g0cVar.last_message_date) {
            return i;
        }
        return g0cVar.last_message_date;
    }

    public static long j(koc kocVar) {
        if (kocVar instanceof moc) {
            return ((moc) kocVar).stars_amount;
        }
        return 0L;
    }

    public static String k(int i, long j) {
        return l(mk7.w1(i).f2(j));
    }

    public static String l(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return nm.G2(nm.E2(faf.r((k2d) tLObject)));
        }
        if (tLObject instanceof bxb) {
            return ((bxb) tLObject).title;
        }
        return "";
    }

    public static long m(g8c g8cVar) {
        if (g8cVar == null) {
            return 0L;
        }
        long j = g8cVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = g8cVar.chat_id;
        if (j2 != 0) {
            return -j2;
        }
        return -g8cVar.channel_id;
    }

    public static long n(ukc ukcVar) {
        if (ukcVar == null) {
            return 0L;
        }
        long j = ukcVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = ukcVar.chat_id;
        if (j2 != 0) {
            return -j2;
        }
        return -ukcVar.channel_id;
    }

    public static String o(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a4d a4dVar = (a4d) arrayList.get(i);
                if (a4dVar != null && ((a4dVar.active || a4dVar.editable) && !TextUtils.isEmpty(a4dVar.username))) {
                    return a4dVar.username;
                }
            }
        }
        TextUtils.isEmpty(str);
        return null;
    }

    public static String p(String str, TLObject tLObject) {
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            String str2 = bxbVar.username;
            ArrayList<a4d> arrayList = bxbVar.usernames;
            if (str == null) {
                return o(str2, arrayList);
            }
            return u(str2, arrayList, str);
        } else if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            String str3 = k2dVar.username;
            ArrayList<a4d> arrayList2 = k2dVar.usernames;
            if (str == null) {
                return o(str3, arrayList2);
            }
            return u(str3, arrayList2, str);
        } else {
            return null;
        }
    }

    public static String q(TLObject tLObject) {
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            return o(bxbVar.username, bxbVar.usernames);
        } else if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            return o(k2dVar.username, k2dVar.usernames);
        } else {
            return null;
        }
    }

    public static String r(int i, long j) {
        return t(mk7.w1(i).f2(j));
    }

    public static String s(long j) {
        return t(mk7.w1(t9f.w0).f2(j));
    }

    public static String t(TLObject tLObject) {
        if (tLObject instanceof k2d) {
            return nm.G2(nm.E2(faf.l((k2d) tLObject)));
        }
        if (tLObject instanceof bxb) {
            return nm.G2(nm.E2(((bxb) tLObject).title));
        }
        return "";
    }

    public static String u(String str, ArrayList arrayList, String str2) {
        double H;
        double d = 0.0d;
        double d2 = -1.0d;
        String str3 = null;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a4d a4dVar = (a4d) arrayList.get(i);
                if (a4dVar != null && a4dVar.active && !TextUtils.isEmpty(a4dVar.username)) {
                    if (d2 < 0.0d) {
                        H = 0.0d;
                    } else {
                        H = H(a4dVar.username, str2);
                    }
                    if (H > d2) {
                        str3 = a4dVar.username;
                        d2 = H;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (d2 >= 0.0d) {
                d = H(str, str2);
            }
            if (d > d2) {
                return str;
            }
        }
        return str3;
    }

    public static String v(long j) {
        int i = t9f.w0;
        TLObject f2 = mk7.w1(i).f2(j);
        if (f2 instanceof k2d) {
            return fj6.d0(i, (k2d) f2, null, null);
        }
        if (f2 instanceof bxb) {
            bxb bxbVar = (bxb) f2;
            if (bxbVar.participants_count > 1) {
                boolean V = qe2.V(bxbVar);
                int i2 = bxbVar.participants_count;
                if (V) {
                    return fj6.H(',', "Subscribers", i2);
                }
                return fj6.H(',', "Members", i2);
            } else if (qe2.V(bxbVar)) {
                return fj6.M0(2131751313, null);
            } else {
                return fj6.M0(2131754872, null);
            }
        }
        return "";
    }

    public static void w(g0c g0cVar) {
        if (g0cVar != null && g0cVar.id == 0) {
            if (g0cVar instanceof q0c) {
                ukc ukcVar = g0cVar.peer;
                if (ukcVar != null) {
                    long j = ukcVar.user_id;
                    if (j != 0) {
                        g0cVar.id = j;
                        return;
                    }
                    long j2 = ukcVar.chat_id;
                    if (j2 != 0) {
                        g0cVar.id = -j2;
                    } else {
                        g0cVar.id = -ukcVar.channel_id;
                    }
                }
            } else if (g0cVar instanceof s0c) {
                g0cVar.id = ((s0c) g0cVar).folder.id | 2305843009213693952L;
            } else if (g0cVar instanceof r0c) {
                g0cVar.id = -g0cVar.community_id;
            }
        }
    }

    public static boolean x(g0c g0cVar) {
        if (g0cVar != null && (g0cVar.flags & 1) != 0) {
            return true;
        }
        return false;
    }

    public static boolean y(long j) {
        if (!B(j) && !C(j) && j < 0) {
            return true;
        }
        return false;
    }

    public static boolean z() {
        k2d b2 = mk7.w1(t9f.w0).b2(0L);
        if (b2 == null) {
            return false;
        }
        return A(b2.emoji_status);
    }
}
