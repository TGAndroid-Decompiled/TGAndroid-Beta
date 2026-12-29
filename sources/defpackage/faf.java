package defpackage;

import android.text.TextUtils;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class faf {
    public static boolean A(long j) {
        if (j != 708513 && j != 1271266957) {
            return false;
        }
        return true;
    }

    public static boolean B(k2d k2dVar) {
        if (k2dVar != null) {
            long j = k2dVar.id;
            if (j == 708513 || j == 1271266957) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean C(long j) {
        if (j != 333000 && j != 777000 && j != 42777) {
            return false;
        }
        return true;
    }

    public static boolean D(k2d k2dVar) {
        if (k2dVar != null) {
            if ((k2dVar instanceof TLRPC.TL_userSelf_old3) || k2dVar.self) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean a(l2d l2dVar, koc kocVar) {
        if (kocVar instanceof loc) {
            if (l2dVar.contact_require_premium || l2dVar.send_paid_messages_stars != 0) {
                l2dVar.contact_require_premium = false;
                l2dVar.flags2 &= -16385;
                l2dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (kocVar instanceof noc) {
            if (!l2dVar.contact_require_premium || l2dVar.send_paid_messages_stars != 0) {
                l2dVar.contact_require_premium = true;
                l2dVar.flags2 &= -16385;
                l2dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (kocVar instanceof moc) {
            long j = ((moc) kocVar).stars_amount;
            if (l2dVar.contact_require_premium || l2dVar.send_paid_messages_stars != j) {
                l2dVar.contact_require_premium = false;
                l2dVar.flags2 |= 16384;
                l2dVar.send_paid_messages_stars = j;
                return true;
            }
        }
        return false;
    }

    public static boolean b(long j) {
        return c(mk7.w1(t9f.w0).c2(j));
    }

    public static boolean c(l2d l2dVar) {
        t0c t0cVar;
        if (l2dVar == null || l2dVar.id == t9f.h(t9f.w0).e() || (t0cVar = l2dVar.disallowed_stargifts) == null || !t0cVar.disallow_limited_stargifts || !t0cVar.disallow_unlimited_stargifts || !t0cVar.disallow_unique_stargifts || !t0cVar.disallow_premium_gifts) {
            return false;
        }
        return true;
    }

    public static boolean d(koc kocVar, koc kocVar2) {
        if (kocVar instanceof loc) {
            kocVar = null;
        }
        if (kocVar2 instanceof loc) {
            kocVar2 = null;
        }
        if (kocVar == null) {
            if (kocVar2 == null) {
                return true;
            }
        } else if (kocVar2 != null) {
            if ((kocVar instanceof noc) && (kocVar2 instanceof noc)) {
                return true;
            }
            if (!(kocVar instanceof moc) || !(kocVar2 instanceof moc) || ((moc) kocVar).stars_amount != ((moc) kocVar2).stars_amount) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String e(k2d k2dVar) {
        String p = p(k2dVar);
        if (p != null) {
            String lowerCase = p.toLowerCase(Locale.ROOT);
            if (lowerCase.endsWith("agent")) {
                return fj6.M0(2131752887, null);
            }
            if (lowerCase.endsWith("game")) {
                return fj6.M0(2131752885, null);
            }
            if (lowerCase.endsWith("app")) {
                return fj6.M0(2131752886, null);
            }
            if (lowerCase.endsWith("ai")) {
                return fj6.M0(2131752888, null);
            }
            if (lowerCase.endsWith("gay")) {
                return fj6.M0(2131752884, null);
            }
        }
        return fj6.M0(2131753111, null);
    }

    public static int f(k2d k2dVar) {
        if (k2dVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = k2dVar.color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return (int) (k2dVar.id % 7);
    }

    public static long g(k2d k2dVar) {
        if (k2dVar != null) {
            TLRPC.PeerColor peerColor = k2dVar.color;
            if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static Long h(k2d k2dVar) {
        if (k2dVar == null) {
            return null;
        }
        return i(k2dVar.emoji_status);
    }

    public static Long i(TLRPC.EmojiStatus emojiStatus) {
        if (emojiStatus == null) {
            return null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatus) {
            TLRPC.TL_emojiStatus tL_emojiStatus = (TLRPC.TL_emojiStatus) emojiStatus;
            if ((tL_emojiStatus.flags & 1) != 0 && tL_emojiStatus.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return null;
            }
            return Long.valueOf(tL_emojiStatus.document_id);
        } else if (!(emojiStatus instanceof TLRPC.TL_emojiStatusCollectible)) {
            return null;
        } else {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            if ((tL_emojiStatusCollectible.flags & 1) != 0 && tL_emojiStatusCollectible.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return null;
            }
            return Long.valueOf(tL_emojiStatusCollectible.document_id);
        }
    }

    public static String j(k2d k2dVar) {
        return k(k2dVar, true);
    }

    public static String k(k2d k2dVar, boolean z) {
        if (k2dVar != null && !z(k2dVar)) {
            String str = k2dVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = k2dVar.last_name;
            } else if (!z && str.length() <= 2) {
                return jx2.m(0, k2dVar.first_name, k2dVar.last_name);
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return fj6.M0(2131748970, null);
        }
        return "DELETED";
    }

    public static String l(k2d k2dVar) {
        if (k2dVar != null && !z(k2dVar)) {
            String str = k2dVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = k2dVar.last_name;
            }
            if (str == null) {
                return fj6.M0(2131748970, null);
            }
            int indexOf = str.indexOf(" ", 2);
            if (indexOf >= 0) {
                return str.substring(0, indexOf);
            }
            return str;
        }
        return fj6.M0(2131748970, null);
    }

    public static long m(k2d k2dVar) {
        TLRPC.PeerColor peerColor = k2dVar.profile_color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
            return peerColor.background_emoji_id;
        }
        return 0L;
    }

    public static int n(k2d k2dVar) {
        if (k2dVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = k2dVar.profile_color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return -1;
    }

    public static long o(k2d k2dVar) {
        if (k2dVar != null) {
            TLRPC.EmojiStatus emojiStatus = k2dVar.emoji_status;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                return ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id;
            }
            TLRPC.PeerColor peerColor = k2dVar.profile_color;
            if (peerColor != null && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static String p(k2d k2dVar) {
        if (k2dVar != null) {
            if (!TextUtils.isEmpty(k2dVar.username)) {
                return k2dVar.username;
            }
            if (k2dVar.usernames != null) {
                for (int i = 0; i < k2dVar.usernames.size(); i++) {
                    a4d a4dVar = k2dVar.usernames.get(i);
                    if (a4dVar != null && ((a4dVar.active || a4dVar.editable) && !TextUtils.isEmpty(a4dVar.username))) {
                        return a4dVar.username;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static koc q(l2d l2dVar) {
        if (l2dVar.send_paid_messages_stars != 0) {
            ?? tLObject = new TLObject();
            tLObject.stars_amount = l2dVar.send_paid_messages_stars;
            return tLObject;
        } else if (l2dVar.contact_require_premium) {
            return new TLObject();
        } else {
            return null;
        }
    }

    public static String r(k2d k2dVar) {
        if (k2dVar != null && !z(k2dVar)) {
            String G2 = nm.G2(nm.E2(jx2.m(0, k2dVar.first_name, k2dVar.last_name)));
            if (G2.length() == 0 && !TextUtils.isEmpty(k2dVar.phone)) {
                return mob.l(new StringBuilder("+"), k2dVar.phone, kh8.g());
            }
            return G2;
        }
        return fj6.M0(2131748970, null);
    }

    public static boolean s(l2d l2dVar) {
        TLRPC.Photo photo;
        if (l2dVar != null && (photo = l2dVar.fallback_photo) != null && !(photo instanceof TLRPC.TL_photoEmpty)) {
            return true;
        }
        return false;
    }

    public static boolean t(k2d k2dVar, String str) {
        if (k2dVar != null && str != null) {
            if (str.equalsIgnoreCase(k2dVar.username)) {
                return true;
            }
            if (k2dVar.usernames != null) {
                for (int i = 0; i < k2dVar.usernames.size(); i++) {
                    a4d a4dVar = k2dVar.usernames.get(i);
                    if (a4dVar != null && a4dVar.active && str.equalsIgnoreCase(a4dVar.username)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(k2d k2dVar) {
        if (k2dVar != null && k2dVar.id == 2666000) {
            return true;
        }
        return false;
    }

    public static boolean v(k2d k2dVar) {
        if (k2dVar != null && k2dVar.bot) {
            return true;
        }
        return false;
    }

    public static boolean w(k2d k2dVar) {
        if (k2dVar != null && k2dVar.bot_forum_view) {
            return true;
        }
        return false;
    }

    public static boolean x(k2d k2dVar) {
        if (k2dVar != null && k2dVar.bot_forum_view && k2dVar.bot_forum_can_manage_topics) {
            return true;
        }
        return false;
    }

    public static boolean y(k2d k2dVar) {
        if (!(k2dVar instanceof TLRPC.TL_userContact_old2) && !k2dVar.contact && !k2dVar.mutual_contact) {
            return false;
        }
        return true;
    }

    public static boolean z(k2d k2dVar) {
        if (k2dVar != null && !(k2dVar instanceof TLRPC.TL_userDeleted_old2) && !(k2dVar instanceof t3d) && !k2dVar.deleted) {
            return false;
        }
        return true;
    }
}
