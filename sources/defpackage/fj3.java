package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class fj3 {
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
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            if (n6f.B(qzcVar)) {
                String M0 = ki6.M0(2131745828, null);
                if (sd0Var != null) {
                    sd0Var.f(12);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(null, sd0Var, null);
                }
                return M0;
            } else if (n6f.D(qzcVar)) {
                String M02 = ki6.M0(2131745463, null);
                if (sd0Var != null) {
                    sd0Var.f(1);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(null, sd0Var, null);
                }
                return M02;
            } else {
                String r = n6f.r(qzcVar);
                if (sd0Var != null) {
                    sd0Var.p(qzcVar);
                }
                if (imageReceiver != null) {
                    imageReceiver.S(tLObject, sd0Var, null);
                }
                return r;
            }
        } else if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            String str = tubVar.title;
            if (sd0Var != null) {
                sd0Var.o(tubVar);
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

    public static g1d b(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g1d g1dVar = (g1d) obj;
            if (g1dVar != null && TextUtils.equals(g1dVar.username, str)) {
                return g1dVar;
            }
        }
        return null;
    }

    public static long c(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return ((qzc) tLObject).bot_verification_icon;
        }
        if (tLObject instanceof tub) {
            return ((tub) tLObject).bot_verification_icon;
        }
        return 0L;
    }

    public static long d(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return ((qzc) tLObject).id;
        }
        if (tLObject instanceof tub) {
            return -((tub) tLObject).id;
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

    public static long i(yxb yxbVar, myb mybVar) {
        int i;
        if (mybVar != null && (i = mybVar.date) >= yxbVar.last_message_date) {
            return i;
        }
        return yxbVar.last_message_date;
    }

    public static long j(slc slcVar) {
        if (slcVar instanceof ulc) {
            return ((ulc) slcVar).stars_amount;
        }
        return 0L;
    }

    public static String k(int i, long j) {
        return l(gj7.w1(i).f2(j));
    }

    public static String l(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return nm.G2(nm.E2(n6f.r((qzc) tLObject)));
        }
        if (tLObject instanceof tub) {
            return ((tub) tLObject).title;
        }
        return "";
    }

    public static long m(p5c p5cVar) {
        if (p5cVar == null) {
            return 0L;
        }
        long j = p5cVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = p5cVar.chat_id;
        if (j2 != 0) {
            return -j2;
        }
        return -p5cVar.channel_id;
    }

    public static long n(cic cicVar) {
        if (cicVar == null) {
            return 0L;
        }
        long j = cicVar.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = cicVar.chat_id;
        if (j2 != 0) {
            return -j2;
        }
        return -cicVar.channel_id;
    }

    public static String o(String str, ArrayList arrayList) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                g1d g1dVar = (g1d) arrayList.get(i);
                if (g1dVar != null && ((g1dVar.active || g1dVar.editable) && !TextUtils.isEmpty(g1dVar.username))) {
                    return g1dVar.username;
                }
            }
        }
        TextUtils.isEmpty(str);
        return null;
    }

    public static String p(String str, TLObject tLObject) {
        if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            String str2 = tubVar.username;
            ArrayList<g1d> arrayList = tubVar.usernames;
            if (str == null) {
                return o(str2, arrayList);
            }
            return u(str2, arrayList, str);
        } else if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            String str3 = qzcVar.username;
            ArrayList<g1d> arrayList2 = qzcVar.usernames;
            if (str == null) {
                return o(str3, arrayList2);
            }
            return u(str3, arrayList2, str);
        } else {
            return null;
        }
    }

    public static String q(TLObject tLObject) {
        if (tLObject instanceof tub) {
            tub tubVar = (tub) tLObject;
            return o(tubVar.username, tubVar.usernames);
        } else if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            return o(qzcVar.username, qzcVar.usernames);
        } else {
            return null;
        }
    }

    public static String r(int i, long j) {
        return t(gj7.w1(i).f2(j));
    }

    public static String s(long j) {
        return t(gj7.w1(b6f.w0).f2(j));
    }

    public static String t(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return nm.G2(nm.E2(n6f.l((qzc) tLObject)));
        }
        if (tLObject instanceof tub) {
            return nm.G2(nm.E2(((tub) tLObject).title));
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
                g1d g1dVar = (g1d) arrayList.get(i);
                if (g1dVar != null && g1dVar.active && !TextUtils.isEmpty(g1dVar.username)) {
                    if (d2 < 0.0d) {
                        H = 0.0d;
                    } else {
                        H = H(g1dVar.username, str2);
                    }
                    if (H > d2) {
                        str3 = g1dVar.username;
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
        int i = b6f.w0;
        TLObject f2 = gj7.w1(i).f2(j);
        if (f2 instanceof qzc) {
            return ki6.d0(i, (qzc) f2, null, null);
        }
        if (f2 instanceof tub) {
            tub tubVar = (tub) f2;
            if (tubVar.participants_count > 1) {
                boolean V = pe2.V(tubVar);
                int i2 = tubVar.participants_count;
                if (V) {
                    return ki6.H(',', "Subscribers", i2);
                }
                return ki6.H(',', "Members", i2);
            } else if (pe2.V(tubVar)) {
                return ki6.M0(2131751313, null);
            } else {
                return ki6.M0(2131754872, null);
            }
        }
        return "";
    }

    public static void w(yxb yxbVar) {
        if (yxbVar != null && yxbVar.id == 0) {
            if (yxbVar instanceof iyb) {
                cic cicVar = yxbVar.peer;
                if (cicVar != null) {
                    long j = cicVar.user_id;
                    if (j != 0) {
                        yxbVar.id = j;
                        return;
                    }
                    long j2 = cicVar.chat_id;
                    if (j2 != 0) {
                        yxbVar.id = -j2;
                    } else {
                        yxbVar.id = -cicVar.channel_id;
                    }
                }
            } else if (yxbVar instanceof kyb) {
                yxbVar.id = ((kyb) yxbVar).folder.id | 2305843009213693952L;
            } else if (yxbVar instanceof jyb) {
                yxbVar.id = -yxbVar.community_id;
            }
        }
    }

    public static boolean x(yxb yxbVar) {
        if (yxbVar != null && (yxbVar.flags & 1) != 0) {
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
        qzc b2 = gj7.w1(b6f.w0).b2(0L);
        if (b2 == null) {
            return false;
        }
        return A(b2.emoji_status);
    }
}
