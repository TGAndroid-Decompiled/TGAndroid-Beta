package defpackage;

import android.text.TextUtils;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class n6f {
    public static boolean A(long j) {
        if (j != 708513 && j != 1271266957) {
            return false;
        }
        return true;
    }

    public static boolean B(qzc qzcVar) {
        if (qzcVar != null) {
            long j = qzcVar.id;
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

    public static boolean D(qzc qzcVar) {
        if (qzcVar != null) {
            if ((qzcVar instanceof TLRPC.TL_userSelf_old3) || qzcVar.self) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean a(rzc rzcVar, slc slcVar) {
        if (slcVar instanceof tlc) {
            if (rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != 0) {
                rzcVar.contact_require_premium = false;
                rzcVar.flags2 &= -16385;
                rzcVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (slcVar instanceof vlc) {
            if (!rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != 0) {
                rzcVar.contact_require_premium = true;
                rzcVar.flags2 &= -16385;
                rzcVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (slcVar instanceof ulc) {
            long j = ((ulc) slcVar).stars_amount;
            if (rzcVar.contact_require_premium || rzcVar.send_paid_messages_stars != j) {
                rzcVar.contact_require_premium = false;
                rzcVar.flags2 |= 16384;
                rzcVar.send_paid_messages_stars = j;
                return true;
            }
        }
        return false;
    }

    public static boolean b(long j) {
        return c(gj7.w1(b6f.w0).c2(j));
    }

    public static boolean c(rzc rzcVar) {
        lyb lybVar;
        if (rzcVar == null || rzcVar.id == b6f.h(b6f.w0).e() || (lybVar = rzcVar.disallowed_stargifts) == null || !lybVar.disallow_limited_stargifts || !lybVar.disallow_unlimited_stargifts || !lybVar.disallow_unique_stargifts || !lybVar.disallow_premium_gifts) {
            return false;
        }
        return true;
    }

    public static boolean d(slc slcVar, slc slcVar2) {
        if (slcVar instanceof tlc) {
            slcVar = null;
        }
        if (slcVar2 instanceof tlc) {
            slcVar2 = null;
        }
        if (slcVar == null) {
            if (slcVar2 == null) {
                return true;
            }
        } else if (slcVar2 != null) {
            if ((slcVar instanceof vlc) && (slcVar2 instanceof vlc)) {
                return true;
            }
            if (!(slcVar instanceof ulc) || !(slcVar2 instanceof ulc) || ((ulc) slcVar).stars_amount != ((ulc) slcVar2).stars_amount) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String e(qzc qzcVar) {
        String p = p(qzcVar);
        if (p != null) {
            String lowerCase = p.toLowerCase(Locale.ROOT);
            if (lowerCase.endsWith("agent")) {
                return ki6.M0(2131752887, null);
            }
            if (lowerCase.endsWith("game")) {
                return ki6.M0(2131752885, null);
            }
            if (lowerCase.endsWith("app")) {
                return ki6.M0(2131752886, null);
            }
            if (lowerCase.endsWith("ai")) {
                return ki6.M0(2131752888, null);
            }
            if (lowerCase.endsWith("gay")) {
                return ki6.M0(2131752884, null);
            }
        }
        return ki6.M0(2131753111, null);
    }

    public static int f(qzc qzcVar) {
        if (qzcVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = qzcVar.color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return (int) (qzcVar.id % 7);
    }

    public static long g(qzc qzcVar) {
        if (qzcVar != null) {
            TLRPC.PeerColor peerColor = qzcVar.color;
            if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static Long h(qzc qzcVar) {
        if (qzcVar == null) {
            return null;
        }
        return i(qzcVar.emoji_status);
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

    public static String j(qzc qzcVar) {
        return k(qzcVar, true);
    }

    public static String k(qzc qzcVar, boolean z) {
        if (qzcVar != null && !z(qzcVar)) {
            String str = qzcVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = qzcVar.last_name;
            } else if (!z && str.length() <= 2) {
                return hx2.m(0, qzcVar.first_name, qzcVar.last_name);
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return ki6.M0(2131748970, null);
        }
        return "DELETED";
    }

    public static String l(qzc qzcVar) {
        if (qzcVar != null && !z(qzcVar)) {
            String str = qzcVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = qzcVar.last_name;
            }
            if (str == null) {
                return ki6.M0(2131748970, null);
            }
            int indexOf = str.indexOf(" ", 2);
            if (indexOf >= 0) {
                return str.substring(0, indexOf);
            }
            return str;
        }
        return ki6.M0(2131748970, null);
    }

    public static long m(qzc qzcVar) {
        TLRPC.PeerColor peerColor = qzcVar.profile_color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
            return peerColor.background_emoji_id;
        }
        return 0L;
    }

    public static int n(qzc qzcVar) {
        if (qzcVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = qzcVar.profile_color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return -1;
    }

    public static long o(qzc qzcVar) {
        if (qzcVar != null) {
            TLRPC.EmojiStatus emojiStatus = qzcVar.emoji_status;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                return ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id;
            }
            TLRPC.PeerColor peerColor = qzcVar.profile_color;
            if (peerColor != null && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static String p(qzc qzcVar) {
        if (qzcVar != null) {
            if (!TextUtils.isEmpty(qzcVar.username)) {
                return qzcVar.username;
            }
            if (qzcVar.usernames != null) {
                for (int i = 0; i < qzcVar.usernames.size(); i++) {
                    g1d g1dVar = qzcVar.usernames.get(i);
                    if (g1dVar != null && ((g1dVar.active || g1dVar.editable) && !TextUtils.isEmpty(g1dVar.username))) {
                        return g1dVar.username;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static slc q(rzc rzcVar) {
        if (rzcVar.send_paid_messages_stars != 0) {
            ?? tLObject = new TLObject();
            tLObject.stars_amount = rzcVar.send_paid_messages_stars;
            return tLObject;
        } else if (rzcVar.contact_require_premium) {
            return new TLObject();
        } else {
            return null;
        }
    }

    public static String r(qzc qzcVar) {
        if (qzcVar != null && !z(qzcVar)) {
            String G2 = nm.G2(nm.E2(hx2.m(0, qzcVar.first_name, qzcVar.last_name)));
            if (G2.length() == 0 && !TextUtils.isEmpty(qzcVar.phone)) {
                return emb.l(new StringBuilder("+"), qzcVar.phone, sf8.g());
            }
            return G2;
        }
        return ki6.M0(2131748970, null);
    }

    public static boolean s(rzc rzcVar) {
        TLRPC.Photo photo;
        if (rzcVar != null && (photo = rzcVar.fallback_photo) != null && !(photo instanceof TLRPC.TL_photoEmpty)) {
            return true;
        }
        return false;
    }

    public static boolean t(qzc qzcVar, String str) {
        if (qzcVar != null && str != null) {
            if (str.equalsIgnoreCase(qzcVar.username)) {
                return true;
            }
            if (qzcVar.usernames != null) {
                for (int i = 0; i < qzcVar.usernames.size(); i++) {
                    g1d g1dVar = qzcVar.usernames.get(i);
                    if (g1dVar != null && g1dVar.active && str.equalsIgnoreCase(g1dVar.username)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(qzc qzcVar) {
        if (qzcVar != null && qzcVar.id == 2666000) {
            return true;
        }
        return false;
    }

    public static boolean v(qzc qzcVar) {
        if (qzcVar != null && qzcVar.bot) {
            return true;
        }
        return false;
    }

    public static boolean w(qzc qzcVar) {
        if (qzcVar != null && qzcVar.bot_forum_view) {
            return true;
        }
        return false;
    }

    public static boolean x(qzc qzcVar) {
        if (qzcVar != null && qzcVar.bot_forum_view && qzcVar.bot_forum_can_manage_topics) {
            return true;
        }
        return false;
    }

    public static boolean y(qzc qzcVar) {
        if (!(qzcVar instanceof TLRPC.TL_userContact_old2) && !qzcVar.contact && !qzcVar.mutual_contact) {
            return false;
        }
        return true;
    }

    public static boolean z(qzc qzcVar) {
        if (qzcVar != null && !(qzcVar instanceof TLRPC.TL_userDeleted_old2) && !(qzcVar instanceof z0d) && !qzcVar.deleted) {
            return false;
        }
        return true;
    }
}
