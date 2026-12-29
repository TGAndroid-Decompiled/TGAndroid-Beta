package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class qe2 {
    public static boolean A(int i, bxb bxbVar, int i2) {
        return y(i2, E(i, bxbVar));
    }

    public static boolean B(bxb bxbVar) {
        if (T(bxbVar) && !bxbVar.creator) {
            TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
            if (tL_chatAdminRights == null || !tL_chatAdminRights.post_messages) {
                if (bxbVar.broadcast || bxbVar.gigagroup) {
                    if (!bxbVar.gigagroup || !N(bxbVar)) {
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

    public static bxb E(int i, bxb bxbVar) {
        if (bxbVar != null && bxbVar.linked_monoforum_id != 0) {
            if (bxbVar.monoforum) {
                return mk7.w1(i).O0(Long.valueOf(bxbVar.linked_monoforum_id));
            }
            return bxbVar;
        }
        return null;
    }

    public static int F(bxb bxbVar) {
        if (bxbVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = bxbVar.color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return (int) (bxbVar.id % 7);
    }

    public static long G(bxb bxbVar) {
        if (bxbVar != null) {
            TLRPC.PeerColor peerColor = bxbVar.color;
            if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static int H(u3c u3cVar) {
        if ((u3cVar.flags & 128) != 0) {
            return u3cVar.volume;
        }
        return 10000;
    }

    public static int I(bxb bxbVar) {
        if (bxbVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = bxbVar.profile_color;
        if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0) {
            return peerColor.color;
        }
        return -1;
    }

    public static long J(bxb bxbVar) {
        if (bxbVar != null) {
            TLRPC.EmojiStatus emojiStatus = bxbVar.emoji_status;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                return ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id;
            }
            TLRPC.PeerColor peerColor = bxbVar.profile_color;
            if ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 2) != 0) {
                return peerColor.background_emoji_id;
            }
            return 0L;
        }
        return 0L;
    }

    public static String K(bxb bxbVar, boolean z) {
        if (bxbVar != null) {
            if (!TextUtils.isEmpty(bxbVar.username) && !z) {
                return bxbVar.username;
            }
            if (bxbVar.usernames != null) {
                for (int i = 0; i < bxbVar.usernames.size(); i++) {
                    a4d a4dVar = bxbVar.usernames.get(i);
                    if (a4dVar != null && (((a4dVar.active && !z) || a4dVar.editable) && !TextUtils.isEmpty(a4dVar.username))) {
                        return a4dVar.username;
                    }
                }
            }
            if (!TextUtils.isEmpty(bxbVar.username) && z) {
                ArrayList<a4d> arrayList = bxbVar.usernames;
                if (arrayList == null || arrayList.size() <= 0) {
                    return bxbVar.username;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static String L(int i, bxb bxbVar) {
        if (i == 23) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachGifRestrictedForever", null, 2131753922, new Object[0]);
                }
                return fj6.a0("AttachGifRestricted", null, 2131753923, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749204, null);
        } else if (i == 8) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachStickersRestrictedForever", null, 2131753887, new Object[0]);
                }
                return fj6.a0("AttachStickersRestricted", null, 2131753888, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749198, null);
        } else if (i == 16) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachPhotoRestrictedForever", null, 2131753898, new Object[0]);
                }
                return fj6.a0("AttachPhotoRestricted", null, 2131753899, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749201, null);
        } else if (i == 17) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachVideoRestrictedForever", null, 2131753883, new Object[0]);
                }
                return fj6.a0("AttachVideoRestricted", null, 2131753884, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749197, null);
        } else if (i == 19) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachDocumentsRestrictedForever", null, 2131753926, new Object[0]);
                }
                return fj6.a0("AttachDocumentsRestricted", null, 2131753927, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749206, null);
        } else if (i == 7) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]);
                }
                return fj6.a0("AttachMediaRestricted", null, 2131753909, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749202, null);
        } else if (i == 18) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachAudioRestrictedForever", null, 2131753933, new Object[0]);
                }
                return fj6.a0("AttachAudioRestricted", null, 2131753934, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749207, null);
        } else if (i == 22) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachPlainRestrictedForever", null, 2131753896, new Object[0]);
                }
                return fj6.a0("AttachPlainRestricted", null, 2131753897, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749200, null);
        } else if (i == 21) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachRoundRestrictedForever", null, 2131753891, new Object[0]);
                }
                return fj6.a0("AttachRoundRestricted", null, 2131753892, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749199, null);
        } else if (i == 20) {
            if (bxbVar != null && !P(i, bxbVar)) {
                if (nm.F1(bxbVar.banned_rights)) {
                    return fj6.a0("AttachVoiceRestrictedForever", null, 2131753880, new Object[0]);
                }
                return fj6.a0("AttachVoiceRestricted", null, 2131753881, fj6.v(bxbVar.banned_rights.until_date));
            }
            return fj6.M0(2131749196, null);
        } else {
            return "";
        }
    }

    public static long M(bxb bxbVar, dxb dxbVar, boolean z) {
        long j;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ukc ukcVar;
        if (bxbVar != null && dxbVar != null && (ukcVar = dxbVar.default_send_as) != null) {
            long j2 = ukcVar.user_id;
            if (j2 != 0) {
                return j2;
            }
            j = ukcVar.channel_id;
            if (!z) {
                return j;
            }
        } else if (bxbVar != null && (tL_chatAdminRights = bxbVar.admin_rights) != null && tL_chatAdminRights.anonymous) {
            j = bxbVar.id;
            if (!z) {
                return j;
            }
        } else if (bxbVar != null && V(bxbVar) && !bxbVar.signatures) {
            j = bxbVar.id;
            if (!z) {
                return j;
            }
        } else {
            return t9f.h(t9f.w0).e();
        }
        return -j;
    }

    public static boolean N(bxb bxbVar) {
        if (bxbVar != null) {
            if (!bxbVar.creator) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                if (tL_chatAdminRights != null && tL_chatAdminRights.flags != 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean O(bxb bxbVar, String str) {
        if (bxbVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(bxbVar.username)) {
            return bxbVar.username.equalsIgnoreCase(str);
        }
        if (bxbVar.usernames != null) {
            for (int i = 0; i < bxbVar.usernames.size(); i++) {
                a4d a4dVar = bxbVar.usernames.get(i);
                if (a4dVar != null && a4dVar.active && !TextUtils.isEmpty(a4dVar.username) && a4dVar.username.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P(int i, bxb bxbVar) {
        if (bxbVar == null) {
            return false;
        }
        if (C(bxbVar.banned_rights, i) && C(bxbVar.default_banned_rights, i)) {
            return true;
        }
        return C(bxbVar.default_banned_rights, i);
    }

    public static boolean Q(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 12 || i == 13 || i == 15) {
            return true;
        }
        return false;
    }

    public static boolean R(bxb bxbVar) {
        if ((V(bxbVar) || n0(bxbVar)) && !p0(bxbVar)) {
            return true;
        }
        return false;
    }

    public static boolean S(int i, long j) {
        return T(mk7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean T(bxb bxbVar) {
        if (!(bxbVar instanceof fzb) && !(bxbVar instanceof gzb) && !Y(bxbVar)) {
            return false;
        }
        return true;
    }

    public static boolean U(int i, long j) {
        return V(mk7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean V(bxb bxbVar) {
        if (T(bxbVar) && !n0(bxbVar)) {
            return true;
        }
        return false;
    }

    public static boolean W(bxb bxbVar) {
        if (T(bxbVar)) {
            if (!bxbVar.megagroup || bxbVar.gigagroup) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean X(int i, bxb bxbVar) {
        bxb O0;
        if (bxbVar == null || bxbVar.linked_community_id == 0 || (O0 = mk7.w1(i).O0(Long.valueOf(bxbVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) {
            return false;
        }
        return true;
    }

    public static boolean Y(bxb bxbVar) {
        if (!(bxbVar instanceof rzb) && !(bxbVar instanceof szb)) {
            return false;
        }
        return true;
    }

    public static boolean Z(int i, long j) {
        mk7 w1 = mk7.w1(i);
        bxb O0 = w1.O0(Long.valueOf(j));
        dxb P0 = w1.P0(j);
        if (n0(O0) && P0 != null && P0.linked_chat_id != 0) {
            return true;
        }
        return false;
    }

    public static boolean a(bxb bxbVar) {
        if (!apa.m) {
            if (bxbVar == null || !bxbVar.forum_tabs) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean a0(bxb bxbVar) {
        if (!(bxbVar instanceof pzb) && !(bxbVar instanceof gzb) && !(bxbVar instanceof szb)) {
            return false;
        }
        return true;
    }

    public static boolean b(bxb bxbVar) {
        if (T(bxbVar)) {
            if (bxbVar.megagroup) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                if ((tL_chatAdminRights != null && (tL_chatAdminRights.post_messages || tL_chatAdminRights.add_admins)) || bxbVar.creator) {
                    return true;
                }
                return false;
            }
            return false;
        } else if (bxbVar.migrated_to == null) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean b0(int i, long j) {
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.forum;
        }
        return false;
    }

    public static boolean c(bxb bxbVar) {
        return w(27, bxbVar);
    }

    public static boolean c0(bxb bxbVar) {
        if (bxbVar != null && bxbVar.forum) {
            return true;
        }
        return false;
    }

    public static boolean d(bxb bxbVar) {
        return w(1, bxbVar);
    }

    public static boolean d0(int i, long j) {
        if (j > 0) {
            return f0(i, mk7.w1(i).b2(Long.valueOf(j)));
        }
        return e0(i, mk7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean e(int i, bxb bxbVar, TLRPC.TL_forumTopic tL_forumTopic) {
        TLRPC.Message message;
        TLRPC.Message message2;
        int size;
        if (tL_forumTopic == null || tL_forumTopic.id != 1) {
            if (!w(13, bxbVar)) {
                if (q0(i, tL_forumTopic) && (message = tL_forumTopic.topMessage) != null && (message2 = tL_forumTopic.topicStartMessage) != null) {
                    int i2 = message.id - message2.id;
                    ArrayList<dc7> arrayList = tL_forumTopic.groupedMessages;
                    if (arrayList == null) {
                        size = 0;
                    } else {
                        size = arrayList.size();
                    }
                    if (i2 > Math.max(1, size) || !dc7.L5(tL_forumTopic.from_id, tL_forumTopic.topMessage.from_id)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e0(int i, bxb bxbVar) {
        if (bxbVar != null && g0(bxbVar.linked_community_id, i, -bxbVar.id)) {
            return true;
        }
        return false;
    }

    public static boolean f(bxb bxbVar) {
        return w(14, bxbVar);
    }

    public static boolean f0(int i, k2d k2dVar) {
        if (k2dVar != null && g0(k2dVar.linked_community_id, i, k2dVar.id)) {
            return true;
        }
        return false;
    }

    public static boolean g(int i, bxb bxbVar) {
        return A(i, bxbVar, 24);
    }

    public static boolean g0(long j, int i, long j2) {
        dxb P0;
        ArrayList<uzb> arrayList;
        if (j != 0 && j2 != 0 && (P0 = mk7.w1(i).P0(j)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                uzb uzbVar = arrayList.get(i2);
                i2++;
                uzb uzbVar2 = uzbVar;
                if (gj3.n(uzbVar2.peer) == j2 && uvg.a(uzbVar2.flags, 1) && !uzbVar2.visible) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(bxb bxbVar) {
        boolean z;
        if (bxbVar == null) {
            return false;
        }
        if (bxbVar.creator) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = bxbVar.banned_rights;
        if (tL_chatBannedRights == null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = bxbVar.default_banned_rights;
            if (tL_chatBannedRights2 == null) {
                return true;
            }
            z = tL_chatBannedRights2.edit_rank;
        } else {
            z = tL_chatBannedRights.edit_rank;
        }
        return !z;
    }

    public static boolean h0(bxb bxbVar) {
        if (bxbVar != null) {
            return i0(mk7.w1(t9f.w0).P0(bxbVar.id));
        }
        return false;
    }

    public static boolean i(int i, bxb bxbVar, TLRPC.TL_forumTopic tL_forumTopic) {
        if (!y(15, bxbVar) && !q0(i, tL_forumTopic)) {
            return false;
        }
        return true;
    }

    public static boolean i0(dxb dxbVar) {
        int i;
        if (dxbVar != null && (i = dxbVar.boosts_unrestrict) > 0 && dxbVar.boosts_applied - i >= 0) {
            return true;
        }
        return false;
    }

    public static boolean j(bxb bxbVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (!w(0, bxbVar)) {
            if (!T(bxbVar) || bxbVar.megagroup || (tL_chatAdminRights = bxbVar.admin_rights) == null || !tL_chatAdminRights.edit_messages) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean j0(bxb bxbVar) {
        if (bxbVar == null || (bxbVar instanceof nzb) || a0(bxbVar) || bxbVar.left || bxbVar.kicked || bxbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean k(bxb bxbVar) {
        if (T(bxbVar)) {
            if (bxbVar.megagroup || !bxbVar.signatures || !N(bxbVar) || !B(bxbVar)) {
                if (bxbVar.megagroup) {
                    if (t0(bxbVar) || bxbVar.has_geo || bxbVar.has_link) {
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

    public static boolean k0(bxb bxbVar) {
        if (bxbVar != null && !(bxbVar instanceof nzb) && !a0(bxbVar) && !bxbVar.kicked && !bxbVar.deactivated) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights = bxbVar.banned_rights;
            if (tL_chatBannedRights == null || !tL_chatBannedRights.view_messages) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean l(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(19, bxbVar);
    }

    public static boolean l0(bxb bxbVar) {
        if (bxbVar != null && !(bxbVar instanceof nzb) && !a0(bxbVar) && !bxbVar.left && !bxbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean m(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(9, bxbVar);
    }

    public static boolean m0(int i, long j) {
        bxb O0 = mk7.w1(i).O0(Long.valueOf(j));
        if (T(O0) && O0.megagroup) {
            return true;
        }
        return false;
    }

    public static boolean n(bxb bxbVar) {
        if (r0(bxbVar) && bxbVar != null && bxbVar.join_to_send) {
            return false;
        }
        if (h0(bxbVar)) {
            return true;
        }
        return w(6, bxbVar);
    }

    public static boolean n0(bxb bxbVar) {
        if (T(bxbVar) && bxbVar.megagroup) {
            return true;
        }
        return false;
    }

    public static boolean o(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(18, bxbVar);
    }

    public static boolean o0(int i, long j) {
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.monoforum;
        }
        return false;
    }

    public static boolean p(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(16, bxbVar);
    }

    public static boolean p0(bxb bxbVar) {
        if (bxbVar != null && bxbVar.monoforum) {
            return true;
        }
        return false;
    }

    public static boolean q(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(22, bxbVar);
    }

    public static boolean q0(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic != null) {
            if (!tL_forumTopic.my) {
                ukc ukcVar = tL_forumTopic.from_id;
                if ((ukcVar instanceof llc) && ukcVar.user_id == t9f.h(i).n) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean r(bxb bxbVar) {
        if (!p0(bxbVar)) {
            if (h0(bxbVar)) {
                return true;
            }
            return w(10, bxbVar);
        }
        return false;
    }

    public static boolean r0(bxb bxbVar) {
        if (bxbVar != null && !(bxbVar instanceof nzb) && !a0(bxbVar) && !bxbVar.left && !bxbVar.kicked && !bxbVar.deactivated) {
            return false;
        }
        return true;
    }

    public static boolean s(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(21, bxbVar);
    }

    public static boolean s0(bxb bxbVar) {
        dxb P0;
        if (bxbVar == null || (P0 = mk7.w1(t9f.w0).P0(bxbVar.id)) == null || P0.boosts_unrestrict <= 0) {
            return false;
        }
        return true;
    }

    public static boolean t(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(8, bxbVar);
    }

    public static boolean t0(bxb bxbVar) {
        return !TextUtils.isEmpty(K(bxbVar, false));
    }

    public static boolean u(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(17, bxbVar);
    }

    public static boolean u0(bxb bxbVar) {
        if (bxbVar != null) {
            if ((bxbVar.forum && bxbVar.forum_sidebar) || bxbVar.monoforum) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean v(bxb bxbVar) {
        if (h0(bxbVar)) {
            return true;
        }
        return w(20, bxbVar);
    }

    public static boolean v0(int i, k2d k2dVar) {
        bxb O0;
        if (k2dVar == null || k2dVar.linked_community_id == 0 || (O0 = mk7.w1(i).O0(Long.valueOf(k2dVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) {
            return false;
        }
        return true;
    }

    public static boolean w(int i, bxb bxbVar) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        if (bxbVar != null && !y(i, bxbVar)) {
            if (!C(bxbVar.banned_rights, i)) {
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
                if ((bxbVar.admin_rights == null || Q(i)) && ((tL_chatBannedRights = bxbVar.default_banned_rights) != null ? C(tL_chatBannedRights, i) : !((bxbVar instanceof TLRPC.TL_chat_layer92) || (bxbVar instanceof TLRPC.TL_chat_old) || (bxbVar instanceof TLRPC.TL_chat_old2) || (bxbVar instanceof TLRPC.TL_channel_layer92) || (bxbVar instanceof TLRPC.TL_channel_layer77) || (bxbVar instanceof TLRPC.TL_channel_layer72) || (bxbVar instanceof TLRPC.TL_channel_layer67) || (bxbVar instanceof TLRPC.TL_channel_layer48) || (bxbVar instanceof TLRPC.TL_channel_old)))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean w0(dxb dxbVar, String str) {
        yyb yybVar = dxbVar.available_reactions;
        if (yybVar instanceof zyb) {
            return true;
        }
        if (yybVar instanceof bzb) {
            bzb bzbVar = (bzb) yybVar;
            for (int i = 0; i < bzbVar.reactions.size(); i++) {
                if ((bzbVar.reactions.get(i) instanceof TLRPC.TL_reactionEmoji) && TextUtils.equals(((TLRPC.TL_reactionEmoji) bzbVar.reactions.get(i)).emoticon, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean x(defpackage.bxb r6, org.telegram.tgnet.TLRPC.ChannelParticipant r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe2.x(bxb, org.telegram.tgnet.TLRPC$ChannelParticipant, int):boolean");
    }

    public static boolean y(int i, bxb bxbVar) {
        boolean z;
        if (bxbVar != null) {
            if (!bxbVar.creator) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = bxbVar.admin_rights;
                if (tL_chatAdminRights != null) {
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
                                                                    z = tL_chatAdminRights.edit_messages;
                                                                    break;
                                                                case 13:
                                                                    z = tL_chatAdminRights.delete_messages;
                                                                    break;
                                                                case 14:
                                                                    z = tL_chatAdminRights.manage_call;
                                                                    break;
                                                                case 15:
                                                                    z = tL_chatAdminRights.manage_topics;
                                                                    break;
                                                                default:
                                                                    z = false;
                                                                    break;
                                                            }
                                                        } else {
                                                            z = tL_chatAdminRights.manage_welcome_messages;
                                                        }
                                                    } else {
                                                        z = tL_chatAdminRights.manage_linked_peers;
                                                    }
                                                } else {
                                                    z = tL_chatAdminRights.manage_ranks;
                                                }
                                            } else {
                                                z = tL_chatAdminRights.manage_direct_messages;
                                            }
                                        } else {
                                            z = tL_chatAdminRights.post_messages;
                                        }
                                    } else {
                                        z = tL_chatAdminRights.add_admins;
                                    }
                                } else {
                                    z = tL_chatAdminRights.invite_users;
                                }
                            } else {
                                z = tL_chatAdminRights.ban_users;
                            }
                        } else {
                            z = tL_chatAdminRights.change_info;
                        }
                    } else {
                        z = tL_chatAdminRights.pin_messages;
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
        return y(i2, E(i, mk7.w1(i).O0(Long.valueOf(-j))));
    }
}
