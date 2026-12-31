package defpackage;

import android.text.TextUtils;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class iif {
    public static boolean A(long j) {
        if (j != 708513 && j != 1271266957) {
            return false;
        }
        return true;
    }

    public static boolean B(s8d s8dVar) {
        if (s8dVar != null) {
            long j = s8dVar.id;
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

    public static boolean D(s8d s8dVar) {
        if (s8dVar != null) {
            if ((s8dVar instanceof TLRPC.TL_userSelf_old3) || s8dVar.self) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean a(t8d t8dVar, nrc nrcVar) {
        if (nrcVar instanceof orc) {
            if (t8dVar.contact_require_premium || t8dVar.send_paid_messages_stars != 0) {
                t8dVar.contact_require_premium = false;
                t8dVar.flags2 &= -16385;
                t8dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (nrcVar instanceof qrc) {
            if (!t8dVar.contact_require_premium || t8dVar.send_paid_messages_stars != 0) {
                t8dVar.contact_require_premium = true;
                t8dVar.flags2 &= -16385;
                t8dVar.send_paid_messages_stars = 0L;
                return true;
            }
        } else if (nrcVar instanceof prc) {
            long j = ((prc) nrcVar).stars_amount;
            if (t8dVar.contact_require_premium || t8dVar.send_paid_messages_stars != j) {
                t8dVar.contact_require_premium = false;
                t8dVar.flags2 |= 16384;
                t8dVar.send_paid_messages_stars = j;
                return true;
            }
        }
        return false;
    }

    public static boolean b(long j) {
        return c(gg7.w1(zhf.w0).c2(j));
    }

    public static boolean c(t8d t8dVar) {
        ivb ivbVar;
        if (t8dVar == null || t8dVar.id == zhf.h(zhf.w0).e() || (ivbVar = t8dVar.disallowed_stargifts) == null || !ivbVar.disallow_limited_stargifts || !ivbVar.disallow_unlimited_stargifts || !ivbVar.disallow_unique_stargifts || !ivbVar.disallow_premium_gifts) {
            return false;
        }
        return true;
    }

    public static boolean d(nrc nrcVar, nrc nrcVar2) {
        if (nrcVar instanceof orc) {
            nrcVar = null;
        }
        if (nrcVar2 instanceof orc) {
            nrcVar2 = null;
        }
        if (nrcVar == null) {
            if (nrcVar2 == null) {
                return true;
            }
        } else if (nrcVar2 != null) {
            if ((nrcVar instanceof qrc) && (nrcVar2 instanceof qrc)) {
                return true;
            }
            if (!(nrcVar instanceof prc) || !(nrcVar2 instanceof prc) || ((prc) nrcVar).stars_amount != ((prc) nrcVar2).stars_amount) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static String e(s8d s8dVar) {
        String p = p(s8dVar);
        if (p != null) {
            String lowerCase = p.toLowerCase(Locale.ROOT);
            if (lowerCase.endsWith("agent")) {
                return rf6.M0(2131752887, null);
            }
            if (lowerCase.endsWith("game")) {
                return rf6.M0(2131752885, null);
            }
            if (lowerCase.endsWith("app")) {
                return rf6.M0(2131752886, null);
            }
            if (lowerCase.endsWith("ai")) {
                return rf6.M0(2131752888, null);
            }
            if (lowerCase.endsWith("gay")) {
                return rf6.M0(2131752884, null);
            }
        }
        return rf6.M0(2131753111, null);
    }

    public static int f(s8d s8dVar) {
        if (s8dVar == null) {
            return 0;
        }
        dnc dncVar = s8dVar.color;
        if ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0) {
            return dncVar.color;
        }
        return (int) (s8dVar.id % 7);
    }

    public static long g(s8d s8dVar) {
        if (s8dVar != null) {
            dnc dncVar = s8dVar.color;
            if ((dncVar instanceof fnc) && (dncVar.flags & 2) != 0) {
                return dncVar.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static Long h(rwb rwbVar) {
        if (rwbVar == null) {
            return null;
        }
        if (rwbVar instanceof swb) {
            swb swbVar = (swb) rwbVar;
            if ((swbVar.flags & 1) != 0 && swbVar.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return null;
            }
            return Long.valueOf(swbVar.document_id);
        } else if (!(rwbVar instanceof twb)) {
            return null;
        } else {
            twb twbVar = (twb) rwbVar;
            if ((twbVar.flags & 1) != 0 && twbVar.until <= ((int) (System.currentTimeMillis() / 1000))) {
                return null;
            }
            return Long.valueOf(twbVar.document_id);
        }
    }

    public static Long i(s8d s8dVar) {
        if (s8dVar == null) {
            return null;
        }
        return h(s8dVar.emoji_status);
    }

    public static String j(s8d s8dVar) {
        return k(s8dVar, true);
    }

    public static String k(s8d s8dVar, boolean z) {
        if (s8dVar != null && !z(s8dVar)) {
            String str = s8dVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = s8dVar.last_name;
            } else if (!z && str.length() <= 2) {
                return uv2.m(0, s8dVar.first_name, s8dVar.last_name);
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return rf6.M0(2131748970, null);
        }
        return "DELETED";
    }

    public static String l(s8d s8dVar) {
        if (s8dVar != null && !z(s8dVar)) {
            String str = s8dVar.first_name;
            if (TextUtils.isEmpty(str)) {
                str = s8dVar.last_name;
            }
            if (str == null) {
                return rf6.M0(2131748970, null);
            }
            int indexOf = str.indexOf(" ", 2);
            if (indexOf >= 0) {
                return str.substring(0, indexOf);
            }
            return str;
        }
        return rf6.M0(2131748970, null);
    }

    public static long m(s8d s8dVar) {
        dnc dncVar = s8dVar.profile_color;
        if ((dncVar instanceof fnc) && (dncVar.flags & 2) != 0) {
            return dncVar.background_emoji_id;
        }
        return 0L;
    }

    public static int n(s8d s8dVar) {
        if (s8dVar == null) {
            return 0;
        }
        dnc dncVar = s8dVar.profile_color;
        if ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0) {
            return dncVar.color;
        }
        return -1;
    }

    public static long o(s8d s8dVar) {
        if (s8dVar != null) {
            rwb rwbVar = s8dVar.emoji_status;
            if (rwbVar instanceof twb) {
                return ((twb) rwbVar).pattern_document_id;
            }
            dnc dncVar = s8dVar.profile_color;
            if (dncVar != null && (dncVar.flags & 2) != 0) {
                return dncVar.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static String p(s8d s8dVar) {
        if (s8dVar != null) {
            if (!TextUtils.isEmpty(s8dVar.username)) {
                return s8dVar.username;
            }
            if (s8dVar.usernames != null) {
                for (int i = 0; i < s8dVar.usernames.size(); i++) {
                    sad sadVar = s8dVar.usernames.get(i);
                    if (sadVar != null && ((sadVar.active || sadVar.editable) && !TextUtils.isEmpty(sadVar.username))) {
                        return sadVar.username;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static nrc q(t8d t8dVar) {
        if (t8dVar.send_paid_messages_stars != 0) {
            ?? tLObject = new TLObject();
            tLObject.stars_amount = t8dVar.send_paid_messages_stars;
            return tLObject;
        } else if (t8dVar.contact_require_premium) {
            return new TLObject();
        } else {
            return null;
        }
    }

    public static String r(s8d s8dVar) {
        if (s8dVar != null && !z(s8dVar)) {
            String G2 = pm.G2(pm.E2(uv2.m(0, s8dVar.first_name, s8dVar.last_name)));
            if (G2.length() == 0 && !TextUtils.isEmpty(s8dVar.phone)) {
                return loa.m(new StringBuilder("+"), s8dVar.phone, oc8.g());
            }
            return G2;
        }
        return rf6.M0(2131748970, null);
    }

    public static boolean s(t8d t8dVar) {
        TLRPC.Photo photo;
        if (t8dVar != null && (photo = t8dVar.fallback_photo) != null && !(photo instanceof TLRPC.TL_photoEmpty)) {
            return true;
        }
        return false;
    }

    public static boolean t(s8d s8dVar, String str) {
        if (s8dVar != null && str != null) {
            if (str.equalsIgnoreCase(s8dVar.username)) {
                return true;
            }
            if (s8dVar.usernames != null) {
                for (int i = 0; i < s8dVar.usernames.size(); i++) {
                    sad sadVar = s8dVar.usernames.get(i);
                    if (sadVar != null && sadVar.active && str.equalsIgnoreCase(sadVar.username)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(s8d s8dVar) {
        if (s8dVar != null && s8dVar.id == 2666000) {
            return true;
        }
        return false;
    }

    public static boolean v(s8d s8dVar) {
        if (s8dVar != null && s8dVar.bot) {
            return true;
        }
        return false;
    }

    public static boolean w(s8d s8dVar) {
        if (s8dVar != null && s8dVar.bot_forum_view) {
            return true;
        }
        return false;
    }

    public static boolean x(s8d s8dVar) {
        if (s8dVar != null && s8dVar.bot_forum_view && s8dVar.bot_forum_can_manage_topics) {
            return true;
        }
        return false;
    }

    public static boolean y(s8d s8dVar) {
        if (!(s8dVar instanceof TLRPC.TL_userContact_old2) && !s8dVar.contact && !s8dVar.mutual_contact) {
            return false;
        }
        return true;
    }

    public static boolean z(s8d s8dVar) {
        if (s8dVar != null && !(s8dVar instanceof TLRPC.TL_userDeleted_old2) && !(s8dVar instanceof fad) && !s8dVar.deleted) {
            return false;
        }
        return true;
    }
}
