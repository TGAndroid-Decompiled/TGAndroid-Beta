package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class gd2 {
    public static boolean A(int i, iqb iqbVar, int i2) {
        return y(i2, E(i, iqbVar));
    }

    public static boolean B(iqb iqbVar) {
        if (T(iqbVar) && !iqbVar.creator) {
            jqb jqbVar = iqbVar.admin_rights;
            if (jqbVar == null || !jqbVar.post_messages) {
                if (iqbVar.broadcast || iqbVar.gigagroup) {
                    if (!iqbVar.gigagroup || !N(iqbVar)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static boolean C(TLRPC.TL_chatBannedRights tL_chatBannedRights, int i) {
        if (tL_chatBannedRights != null) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 3) {
                        if (i != 26) {
                            if (i != 27) {
                                switch (i) {
                                    case 6:
                                        return tL_chatBannedRights.send_messages;
                                    case 7:
                                        return tL_chatBannedRights.send_media;
                                    case 8:
                                        return tL_chatBannedRights.send_stickers;
                                    case 9:
                                        return tL_chatBannedRights.embed_links;
                                    case 10:
                                        return tL_chatBannedRights.send_polls;
                                    case 11:
                                        return tL_chatBannedRights.view_messages;
                                    default:
                                        switch (i) {
                                            case 15:
                                                return tL_chatBannedRights.manage_topics;
                                            case 16:
                                                return tL_chatBannedRights.send_photos;
                                            case 17:
                                                return tL_chatBannedRights.send_videos;
                                            case 18:
                                                return tL_chatBannedRights.send_audios;
                                            case 19:
                                                return tL_chatBannedRights.send_docs;
                                            case 20:
                                                return tL_chatBannedRights.send_voices;
                                            case 21:
                                                return tL_chatBannedRights.send_roundvideos;
                                            case 22:
                                                return tL_chatBannedRights.send_plain;
                                            default:
                                                return false;
                                        }
                                }
                            }
                            return tL_chatBannedRights.manage_linked_peers;
                        }
                        return tL_chatBannedRights.send_reactions;
                    }
                    return tL_chatBannedRights.invite_users;
                }
                return tL_chatBannedRights.change_info;
            }
            return tL_chatBannedRights.pin_messages;
        }
        return false;
    }

    public static String D(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        StringBuilder sb = new StringBuilder(String.valueOf(tL_chatBannedRights.view_messages ? 1 : 0) + (tL_chatBannedRights.send_messages ? 1 : 0));
        sb.append(tL_chatBannedRights.send_media ? 1 : 0);
        StringBuilder sb2 = new StringBuilder(sb.toString() + (tL_chatBannedRights.send_stickers ? 1 : 0));
        sb2.append(tL_chatBannedRights.send_gifs ? 1 : 0);
        StringBuilder sb3 = new StringBuilder(sb2.toString() + (tL_chatBannedRights.send_games ? 1 : 0));
        sb3.append(tL_chatBannedRights.send_inline ? 1 : 0);
        StringBuilder sb4 = new StringBuilder(sb3.toString() + (tL_chatBannedRights.embed_links ? 1 : 0));
        sb4.append(tL_chatBannedRights.send_polls ? 1 : 0);
        StringBuilder sb5 = new StringBuilder(sb4.toString() + (tL_chatBannedRights.invite_users ? 1 : 0));
        sb5.append(tL_chatBannedRights.change_info ? 1 : 0);
        StringBuilder sb6 = new StringBuilder(sb5.toString() + (tL_chatBannedRights.pin_messages ? 1 : 0));
        sb6.append(tL_chatBannedRights.manage_topics ? 1 : 0);
        StringBuilder sb7 = new StringBuilder(sb6.toString() + (tL_chatBannedRights.send_photos ? 1 : 0));
        sb7.append(tL_chatBannedRights.send_videos ? 1 : 0);
        StringBuilder sb8 = new StringBuilder(sb7.toString() + (tL_chatBannedRights.send_roundvideos ? 1 : 0));
        sb8.append(tL_chatBannedRights.send_voices ? 1 : 0);
        StringBuilder sb9 = new StringBuilder(sb8.toString() + (tL_chatBannedRights.send_audios ? 1 : 0));
        sb9.append(tL_chatBannedRights.send_docs ? 1 : 0);
        StringBuilder sb10 = new StringBuilder(sb9.toString() + (tL_chatBannedRights.send_plain ? 1 : 0));
        sb10.append(tL_chatBannedRights.edit_rank ? 1 : 0);
        StringBuilder sb11 = new StringBuilder(sb10.toString() + (tL_chatBannedRights.send_reactions ? 1 : 0));
        sb11.append(tL_chatBannedRights.manage_linked_peers ? 1 : 0);
        return sb11.toString() + tL_chatBannedRights.until_date;
    }

    public static iqb E(int i, iqb iqbVar) {
        if (iqbVar != null && iqbVar.linked_monoforum_id != 0) {
            if (iqbVar.monoforum) {
                return gg7.w1(i).O0(Long.valueOf(iqbVar.linked_monoforum_id));
            }
            return iqbVar;
        }
        return null;
    }

    public static int F(iqb iqbVar) {
        if (iqbVar == null) {
            return 0;
        }
        dnc dncVar = iqbVar.color;
        if ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0) {
            return dncVar.color;
        }
        return (int) (iqbVar.id % 7);
    }

    public static long G(iqb iqbVar) {
        if (iqbVar != null) {
            dnc dncVar = iqbVar.color;
            if ((dncVar instanceof fnc) && (dncVar.flags & 2) != 0) {
                return dncVar.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static int H(xyb xybVar) {
        if ((xybVar.flags & 128) != 0) {
            return xybVar.volume;
        }
        return 10000;
    }

    public static int I(iqb iqbVar) {
        if (iqbVar == null) {
            return 0;
        }
        dnc dncVar = iqbVar.profile_color;
        if ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0) {
            return dncVar.color;
        }
        return -1;
    }

    public static long J(iqb iqbVar) {
        if (iqbVar != null) {
            rwb rwbVar = iqbVar.emoji_status;
            if (rwbVar instanceof twb) {
                return ((twb) rwbVar).pattern_document_id;
            }
            dnc dncVar = iqbVar.profile_color;
            if ((dncVar instanceof fnc) && (dncVar.flags & 2) != 0) {
                return dncVar.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static String K(boolean z, iqb iqbVar) {
        if (iqbVar != null) {
            if (!TextUtils.isEmpty(iqbVar.username) && !z) {
                return iqbVar.username;
            }
            if (iqbVar.usernames != null) {
                for (int i = 0; i < iqbVar.usernames.size(); i++) {
                    sad sadVar = iqbVar.usernames.get(i);
                    if (sadVar != null && (((sadVar.active && !z) || sadVar.editable) && !TextUtils.isEmpty(sadVar.username))) {
                        return sadVar.username;
                    }
                }
            }
            if (!TextUtils.isEmpty(iqbVar.username) && z) {
                ArrayList<sad> arrayList = iqbVar.usernames;
                if (arrayList == null || arrayList.size() <= 0) {
                    return iqbVar.username;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static String L(int i, iqb iqbVar) {
        if (i == 23) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachGifRestrictedForever", null, 2131753922, new Object[0]);
                }
                return rf6.a0("AttachGifRestricted", null, 2131753923, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749204, null);
        } else if (i == 8) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachStickersRestrictedForever", null, 2131753887, new Object[0]);
                }
                return rf6.a0("AttachStickersRestricted", null, 2131753888, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749198, null);
        } else if (i == 16) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachPhotoRestrictedForever", null, 2131753898, new Object[0]);
                }
                return rf6.a0("AttachPhotoRestricted", null, 2131753899, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749201, null);
        } else if (i == 17) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachVideoRestrictedForever", null, 2131753883, new Object[0]);
                }
                return rf6.a0("AttachVideoRestricted", null, 2131753884, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749197, null);
        } else if (i == 19) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachDocumentsRestrictedForever", null, 2131753926, new Object[0]);
                }
                return rf6.a0("AttachDocumentsRestricted", null, 2131753927, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749206, null);
        } else if (i == 7) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]);
                }
                return rf6.a0("AttachMediaRestricted", null, 2131753909, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749202, null);
        } else if (i == 18) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachAudioRestrictedForever", null, 2131753933, new Object[0]);
                }
                return rf6.a0("AttachAudioRestricted", null, 2131753934, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749207, null);
        } else if (i == 22) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachPlainRestrictedForever", null, 2131753896, new Object[0]);
                }
                return rf6.a0("AttachPlainRestricted", null, 2131753897, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749200, null);
        } else if (i == 21) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachRoundRestrictedForever", null, 2131753891, new Object[0]);
                }
                return rf6.a0("AttachRoundRestricted", null, 2131753892, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749199, null);
        } else if (i == 20) {
            if (iqbVar != null && !P(i, iqbVar)) {
                if (pm.F1(iqbVar.banned_rights)) {
                    return rf6.a0("AttachVoiceRestrictedForever", null, 2131753880, new Object[0]);
                }
                return rf6.a0("AttachVoiceRestricted", null, 2131753881, rf6.v(iqbVar.banned_rights.until_date));
            }
            return rf6.M0(2131749196, null);
        } else {
            return "";
        }
    }

    public static long M(iqb iqbVar, lqb lqbVar, boolean z) {
        long j;
        jqb jqbVar;
        bnc bncVar;
        if (iqbVar != null && lqbVar != null && (bncVar = lqbVar.default_send_as) != null) {
            long j2 = bncVar.user_id;
            if (j2 != 0) {
                return j2;
            }
            j = bncVar.channel_id;
            if (!z) {
                return j;
            }
        } else if (iqbVar != null && (jqbVar = iqbVar.admin_rights) != null && jqbVar.anonymous) {
            j = iqbVar.id;
            if (!z) {
                return j;
            }
        } else if (iqbVar != null && V(iqbVar) && !iqbVar.signatures) {
            j = iqbVar.id;
            if (!z) {
                return j;
            }
        } else {
            return zhf.h(zhf.w0).e();
        }
        return -j;
    }

    public static boolean N(iqb iqbVar) {
        if (iqbVar != null) {
            if (!iqbVar.creator) {
                jqb jqbVar = iqbVar.admin_rights;
                if (jqbVar != null && jqbVar.flags != 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean O(iqb iqbVar, String str) {
        if (iqbVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(iqbVar.username)) {
            return iqbVar.username.equalsIgnoreCase(str);
        }
        if (iqbVar.usernames != null) {
            for (int i = 0; i < iqbVar.usernames.size(); i++) {
                sad sadVar = iqbVar.usernames.get(i);
                if (sadVar != null && sadVar.active && !TextUtils.isEmpty(sadVar.username) && sadVar.username.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P(int i, iqb iqbVar) {
        if (iqbVar == null) {
            return false;
        }
        if (C(iqbVar.banned_rights, i) && C(iqbVar.default_banned_rights, i)) {
            return true;
        }
        return C(iqbVar.default_banned_rights, i);
    }

    public static boolean Q(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 12 || i == 13 || i == 15) {
            return true;
        }
        return false;
    }

    public static boolean R(iqb iqbVar) {
        if ((V(iqbVar) || n0(iqbVar)) && !p0(iqbVar)) {
            return true;
        }
        return false;
    }

    public static boolean S(int i, long j) {
        return T(gg7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean T(iqb iqbVar) {
        if (!(iqbVar instanceof gtb) && !(iqbVar instanceof htb) && !Y(iqbVar)) {
            return false;
        }
        return true;
    }

    public static boolean U(int i, long j) {
        return V(gg7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean V(iqb iqbVar) {
        if (T(iqbVar) && !n0(iqbVar)) {
            return true;
        }
        return false;
    }

    public static boolean W(iqb iqbVar) {
        if (T(iqbVar)) {
            if (!iqbVar.megagroup || iqbVar.gigagroup) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean X(int i, iqb iqbVar) {
        iqb O0;
        if (iqbVar == null || iqbVar.linked_community_id == 0 || (O0 = gg7.w1(i).O0(Long.valueOf(iqbVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) {
            return false;
        }
        return true;
    }

    public static boolean Y(iqb iqbVar) {
        if (!(iqbVar instanceof bub) && !(iqbVar instanceof cub)) {
            return false;
        }
        return true;
    }

    public static boolean Z(int i, long j) {
        gg7 w1 = gg7.w1(i);
        iqb O0 = w1.O0(Long.valueOf(j));
        lqb P0 = w1.P0(j);
        if (n0(O0) && P0 != null && P0.linked_chat_id != 0) {
            return true;
        }
        return false;
    }

    public static boolean a(iqb iqbVar) {
        if (!oia.m) {
            if (iqbVar == null || !iqbVar.forum_tabs) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean a0(iqb iqbVar) {
        if (!(iqbVar instanceof ztb) && !(iqbVar instanceof htb) && !(iqbVar instanceof cub)) {
            return false;
        }
        return true;
    }

    public static boolean b(iqb iqbVar) {
        if (T(iqbVar)) {
            if (iqbVar.megagroup) {
                jqb jqbVar = iqbVar.admin_rights;
                if ((jqbVar != null && (jqbVar.post_messages || jqbVar.add_admins)) || iqbVar.creator) {
                    return true;
                }
                return false;
            }
            return false;
        } else if (iqbVar.migrated_to == null) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean b0(int i, long j) {
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.forum;
        }
        return false;
    }

    public static boolean c(iqb iqbVar) {
        return w(27, iqbVar);
    }

    public static boolean c0(iqb iqbVar) {
        if (iqbVar != null && iqbVar.forum) {
            return true;
        }
        return false;
    }

    public static boolean d(iqb iqbVar) {
        return w(1, iqbVar);
    }

    public static boolean d0(int i, long j) {
        if (j > 0) {
            return f0(i, gg7.w1(i).b2(Long.valueOf(j)));
        }
        return e0(i, gg7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean e(int i, iqb iqbVar, fyb fybVar) {
        fac facVar;
        fac facVar2;
        int size;
        if (fybVar == null || fybVar.id != 1) {
            if (!w(13, iqbVar)) {
                if (q0(i, fybVar) && (facVar = fybVar.topMessage) != null && (facVar2 = fybVar.topicStartMessage) != null) {
                    int i2 = facVar.id - facVar2.id;
                    ArrayList<z77> arrayList = fybVar.groupedMessages;
                    if (arrayList == null) {
                        size = 0;
                    } else {
                        size = arrayList.size();
                    }
                    if (i2 > Math.max(1, size) || !z77.L5(fybVar.from_id, fybVar.topMessage.from_id)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e0(int i, iqb iqbVar) {
        if (iqbVar != null && g0(iqbVar.linked_community_id, i, -iqbVar.id)) {
            return true;
        }
        return false;
    }

    public static boolean f(iqb iqbVar) {
        return w(14, iqbVar);
    }

    public static boolean f0(int i, s8d s8dVar) {
        if (s8dVar != null && g0(s8dVar.linked_community_id, i, s8dVar.id)) {
            return true;
        }
        return false;
    }

    public static boolean g(int i, iqb iqbVar) {
        return A(i, iqbVar, 24);
    }

    public static boolean g0(long j, int i, long j2) {
        lqb P0;
        ArrayList<eub> arrayList;
        if (j != 0 && j2 != 0 && (P0 = gg7.w1(i).P0(j)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                eub eubVar = arrayList.get(i2);
                i2++;
                eub eubVar2 = eubVar;
                if (nth.n(eubVar2.peer) == j2 && o3h.a(eubVar2.flags, 1) && !eubVar2.visible) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(iqb iqbVar) {
        boolean z;
        if (iqbVar == null) {
            return false;
        }
        if (iqbVar.creator) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = iqbVar.banned_rights;
        if (tL_chatBannedRights == null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = iqbVar.default_banned_rights;
            if (tL_chatBannedRights2 == null) {
                return true;
            }
            z = tL_chatBannedRights2.edit_rank;
        } else {
            z = tL_chatBannedRights.edit_rank;
        }
        return !z;
    }

    public static boolean h0(iqb iqbVar) {
        if (iqbVar != null) {
            return i0(gg7.w1(zhf.w0).P0(iqbVar.id));
        }
        return false;
    }

    public static boolean i(int i, iqb iqbVar, fyb fybVar) {
        if (!y(15, iqbVar) && !q0(i, fybVar)) {
            return false;
        }
        return true;
    }

    public static boolean i0(lqb lqbVar) {
        int i;
        if (lqbVar != null && (i = lqbVar.boosts_unrestrict) > 0 && lqbVar.boosts_applied - i >= 0) {
            return true;
        }
        return false;
    }

    public static boolean j(iqb iqbVar) {
        jqb jqbVar;
        if (!w(0, iqbVar)) {
            if (!T(iqbVar) || iqbVar.megagroup || (jqbVar = iqbVar.admin_rights) == null || !jqbVar.edit_messages) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean j0(iqb iqbVar) {
        if (iqbVar == null || (iqbVar instanceof xtb) || a0(iqbVar) || iqbVar.left || iqbVar.kicked || iqbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean k(iqb iqbVar) {
        if (T(iqbVar)) {
            if (iqbVar.megagroup || !iqbVar.signatures || !N(iqbVar) || !B(iqbVar)) {
                if (iqbVar.megagroup) {
                    if (t0(iqbVar) || iqbVar.has_geo || iqbVar.has_link) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean k0(iqb iqbVar) {
        if (iqbVar != null && !(iqbVar instanceof xtb) && !a0(iqbVar) && !iqbVar.kicked && !iqbVar.deactivated) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights = iqbVar.banned_rights;
            if (tL_chatBannedRights == null || !tL_chatBannedRights.view_messages) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean l(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(19, iqbVar);
    }

    public static boolean l0(iqb iqbVar) {
        if (iqbVar != null && !(iqbVar instanceof xtb) && !a0(iqbVar) && !iqbVar.left && !iqbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean m(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(9, iqbVar);
    }

    public static boolean m0(int i, long j) {
        iqb O0 = gg7.w1(i).O0(Long.valueOf(j));
        if (T(O0) && O0.megagroup) {
            return true;
        }
        return false;
    }

    public static boolean n(iqb iqbVar) {
        if (r0(iqbVar) && iqbVar != null && iqbVar.join_to_send) {
            return false;
        }
        if (h0(iqbVar)) {
            return true;
        }
        return w(6, iqbVar);
    }

    public static boolean n0(iqb iqbVar) {
        if (T(iqbVar) && iqbVar.megagroup) {
            return true;
        }
        return false;
    }

    public static boolean o(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(18, iqbVar);
    }

    public static boolean o0(int i, long j) {
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.monoforum;
        }
        return false;
    }

    public static boolean p(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(16, iqbVar);
    }

    public static boolean p0(iqb iqbVar) {
        if (iqbVar != null && iqbVar.monoforum) {
            return true;
        }
        return false;
    }

    public static boolean q(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(22, iqbVar);
    }

    public static boolean q0(int i, fyb fybVar) {
        if (fybVar != null) {
            if (!fybVar.my) {
                bnc bncVar = fybVar.from_id;
                if ((bncVar instanceof wnc) && bncVar.user_id == zhf.h(i).n) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean r(iqb iqbVar) {
        if (!p0(iqbVar)) {
            if (h0(iqbVar)) {
                return true;
            }
            return w(10, iqbVar);
        }
        return false;
    }

    public static boolean r0(iqb iqbVar) {
        if (iqbVar != null && !(iqbVar instanceof xtb) && !a0(iqbVar) && !iqbVar.left && !iqbVar.kicked && !iqbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean s(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(21, iqbVar);
    }

    public static boolean s0(iqb iqbVar) {
        lqb P0;
        if (iqbVar == null || (P0 = gg7.w1(zhf.w0).P0(iqbVar.id)) == null || P0.boosts_unrestrict <= 0) {
            return false;
        }
        return true;
    }

    public static boolean t(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(8, iqbVar);
    }

    public static boolean t0(iqb iqbVar) {
        return !TextUtils.isEmpty(K(false, iqbVar));
    }

    public static boolean u(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(17, iqbVar);
    }

    public static boolean u0(iqb iqbVar) {
        if (iqbVar != null) {
            if ((iqbVar.forum && iqbVar.forum_sidebar) || iqbVar.monoforum) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean v(iqb iqbVar) {
        if (h0(iqbVar)) {
            return true;
        }
        return w(20, iqbVar);
    }

    public static boolean v0(int i, s8d s8dVar) {
        iqb O0;
        if (s8dVar == null || s8dVar.linked_community_id == 0 || (O0 = gg7.w1(i).O0(Long.valueOf(s8dVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) {
            return false;
        }
        return true;
    }

    public static boolean w(int i, iqb iqbVar) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        if (iqbVar != null && !y(i, iqbVar)) {
            if (!C(iqbVar.banned_rights, i)) {
                if (i != 0 && i != 1 && i != 3 && i != 26 && i != 27) {
                    switch (i) {
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                            break;
                        default:
                            switch (i) {
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                    break;
                                default:
                                    return false;
                            }
                    }
                }
                if ((iqbVar.admin_rights == null || Q(i)) && ((tL_chatBannedRights = iqbVar.default_banned_rights) != null ? C(tL_chatBannedRights, i) : !((iqbVar instanceof TLRPC.TL_chat_layer92) || (iqbVar instanceof TLRPC.TL_chat_old) || (iqbVar instanceof TLRPC.TL_chat_old2) || (iqbVar instanceof TLRPC.TL_channel_layer92) || (iqbVar instanceof TLRPC.TL_channel_layer77) || (iqbVar instanceof TLRPC.TL_channel_layer72) || (iqbVar instanceof TLRPC.TL_channel_layer67) || (iqbVar instanceof TLRPC.TL_channel_layer48) || (iqbVar instanceof TLRPC.TL_channel_old)))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean w0(lqb lqbVar, String str) {
        zsb zsbVar = lqbVar.available_reactions;
        if (zsbVar instanceof atb) {
            return true;
        }
        if (zsbVar instanceof ctb) {
            ctb ctbVar = (ctb) zsbVar;
            for (int i = 0; i < ctbVar.reactions.size(); i++) {
                if ((ctbVar.reactions.get(i) instanceof vqc) && TextUtils.equals(((vqc) ctbVar.reactions.get(i)).emoticon, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean x(defpackage.iqb r6, org.telegram.tgnet.TLRPC.ChannelParticipant r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd2.x(iqb, org.telegram.tgnet.TLRPC$ChannelParticipant, int):boolean");
    }

    public static boolean y(int i, iqb iqbVar) {
        boolean z;
        if (iqbVar != null) {
            if (!iqbVar.creator) {
                jqb jqbVar = iqbVar.admin_rights;
                if (jqbVar != null) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            if (i != 24) {
                                                if (i != 25) {
                                                    if (i != 27) {
                                                        if (i != 28) {
                                                            switch (i) {
                                                                case 12:
                                                                    z = jqbVar.edit_messages;
                                                                    break;
                                                                case 13:
                                                                    z = jqbVar.delete_messages;
                                                                    break;
                                                                case 14:
                                                                    z = jqbVar.manage_call;
                                                                    break;
                                                                case 15:
                                                                    z = jqbVar.manage_topics;
                                                                    break;
                                                                default:
                                                                    z = false;
                                                                    break;
                                                            }
                                                        } else {
                                                            z = jqbVar.manage_welcome_messages;
                                                        }
                                                    } else {
                                                        z = jqbVar.manage_linked_peers;
                                                    }
                                                } else {
                                                    z = jqbVar.manage_ranks;
                                                }
                                            } else {
                                                z = jqbVar.manage_direct_messages;
                                            }
                                        } else {
                                            z = jqbVar.post_messages;
                                        }
                                    } else {
                                        z = jqbVar.add_admins;
                                    }
                                } else {
                                    z = jqbVar.invite_users;
                                }
                            } else {
                                z = jqbVar.ban_users;
                            }
                        } else {
                            z = jqbVar.change_info;
                        }
                    } else {
                        z = jqbVar.pin_messages;
                    }
                    if (z) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean z(int i, int i2, long j) {
        return y(i2, E(i, gg7.w1(i).O0(Long.valueOf(-j))));
    }
}
