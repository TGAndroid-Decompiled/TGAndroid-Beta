package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.text.SpannableString;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
public final class ch2 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ch2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        kt3 kt3Var;
        Object[] objArr;
        int i;
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sv7 f2 = sv7.f(((hh2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f2.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                return;
            case 1:
                by2 by2Var = (by2) obj2;
                by2Var.E = false;
                SharedPreferences.Editor edit = mj7.s1(by2Var.currentAccount).a4.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                by2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                return;
            case 2:
                lt3 lt3Var = (lt3) obj2;
                TLObject tLObject = (TLObject) obj;
                kt3 kt3Var2 = lt3Var.P;
                kt3 kt3Var3 = lt3Var.O;
                kt3 kt3Var4 = lt3Var.N;
                kt3 kt3Var5 = lt3Var.M;
                kt3 kt3Var6 = lt3Var.L;
                kt3 kt3Var7 = lt3Var.K;
                lt3Var.F = false;
                lt3Var.getUserConfig().b0 = System.currentTimeMillis();
                lt3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    kt3Var7.d(autodownloadsettings.low);
                    kt3Var7.e = false;
                    kt3Var6.d(autodownloadsettings.medium);
                    kt3Var5.d(autodownloadsettings.high);
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (i2 == 0) {
                            kt3Var = kt3Var4;
                        } else if (i2 == 1) {
                            kt3Var = kt3Var3;
                        } else {
                            kt3Var = kt3Var2;
                        }
                        if (kt3Var.a(kt3Var7)) {
                            kt3Var.d(autodownloadsettings.low);
                            kt3Var.e = false;
                        } else if (kt3Var.a(kt3Var6)) {
                            kt3Var.d(autodownloadsettings.medium);
                        } else if (kt3Var.a(kt3Var5)) {
                            kt3Var.d(autodownloadsettings.high);
                        }
                    }
                    SharedPreferences.Editor edit2 = mj7.s1(lt3Var.currentAccount).a4.edit();
                    edit2.putString("mobilePreset", kt3Var4.toString());
                    edit2.putString("wifiPreset", kt3Var3.toString());
                    edit2.putString("roamingPreset", kt3Var2.toString());
                    edit2.putString("preset0", kt3Var7.toString());
                    edit2.putString("preset1", kt3Var6.toString());
                    edit2.putString("preset2", kt3Var5.toString());
                    edit2.commit();
                    kt3Var7.toString();
                    kt3Var6.toString();
                    kt3Var5.toString();
                    lt3Var.g();
                    return;
                }
                return;
            case 3:
                lt3 lt3Var2 = (lt3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = lt3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((bb7) arrayList.get(i3)).F0().dc_id);
                        executeFast.bindLong(2, ((bb7) arrayList.get(i3)).F0().id);
                        executeFast.step();
                        try {
                            xf4.H(lt3Var2.currentAccount);
                            xf4.O(((bb7) arrayList.get(i3)).k, false, true).delete();
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 4:
                mj7.s1(((f05) obj2).currentAccount).Z3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                return;
            case 5:
                mj7 mj7Var = (mj7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                rga sendMessagesHelper = mj7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (message.reply_markup != null) {
                    List<String> list = (List) sendMessagesHelper.s.remove(message.dialog_id + "_" + message.id);
                    if (list != null) {
                        for (String str2 : list) {
                            sendMessagesHelper.r.remove(str2);
                        }
                    }
                }
                if (!message.out && message.dialog_id == 777000) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                        TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                        if (tL_messageActionWalletTonConnectRequest.accepted || tL_messageActionWalletTonConnectRequest.declined) {
                            c.D(mj7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ii6 D0 = ii6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i4 = ((mj7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = tL_langPackDifference.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, tL_langPackDifference, i4, false, null);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ii6.D0().Z0(((mj7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                return;
            case 8:
                mj7 mj7Var2 = (mj7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                mj7Var2.getDownloadController().s(false);
                mj7Var2.a3(true);
                mj7Var2.K(true);
                mj7Var2.F3 = true;
                mj7Var2.S2 = tL_config.megagroup_size_max;
                mj7Var2.Q2 = tL_config.chat_size_max;
                mj7Var2.T2 = tL_config.edit_time_limit;
                mj7Var2.U2 = tL_config.rating_e_decay;
                mj7Var2.Y2 = tL_config.stickers_recent_limit;
                mj7Var2.V2 = tL_config.revoke_time_limit;
                mj7Var2.W2 = tL_config.revoke_pm_time_limit;
                mj7Var2.X2 = tL_config.revoke_pm_inbox;
                mj7Var2.G3 = tL_config.fpnv_allowed;
                String str3 = tL_config.me_url_prefix;
                mj7Var2.P2 = str3;
                boolean z = tL_config.force_try_ipv6;
                if (str3.endsWith("/")) {
                    mj7Var2.P2 = zu2.l(1, 0, mj7Var2.P2);
                }
                boolean startsWith = mj7Var2.P2.startsWith("https://");
                String str4 = mj7Var2.P2;
                if (startsWith) {
                    mj7Var2.P2 = str4.substring(8);
                } else if (str4.startsWith("http://")) {
                    mj7Var2.P2 = mj7Var2.P2.substring(7);
                }
                mj7Var2.b3 = tL_config.call_receive_timeout_ms;
                mj7Var2.c3 = tL_config.call_ring_timeout_ms;
                mj7Var2.d3 = tL_config.call_connect_timeout_ms;
                mj7Var2.e3 = tL_config.call_packet_timeout_ms;
                mj7Var2.l3 = tL_config.message_length_max;
                mj7Var2.m3 = tL_config.caption_length_max;
                mj7Var2.o3 = tL_config.preload_featured_stickers;
                String str5 = tL_config.gif_search_username;
                if (str5 != null) {
                    mj7Var2.r3 = str5;
                }
                if (mj7Var2.s3 != null) {
                    mj7Var2.s3 = tL_config.img_search_username;
                }
                mj7Var2.n3 = tL_config.blocked_mode;
                mj7Var2.t3 = tL_config.dc_txt_domain_name;
                mj7Var2.u3 = tL_config.webfile_dc_id;
                String str6 = tL_config.suggested_lang_code;
                if (str6 != null) {
                    String str7 = mj7Var2.v3;
                    if (str7 != null && str7.equals(str6)) {
                        objArr = null;
                    } else {
                        objArr = 1;
                    }
                    mj7Var2.v3 = tL_config.suggested_lang_code;
                    if (objArr != null) {
                        ii6.D0().V0(mj7Var2.currentAccount, true);
                    }
                }
                eyb.k1(mj7Var2.currentAccount, false);
                eyb.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                mj7Var2.k3 = null;
                mj7Var2.h3 = 2;
                mj7Var2.i3 = 0;
                qs9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i5 = 0; i5 < split.length; i5++) {
                    String[] split2 = split[i5].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i5 == 0) {
                                    if (split2.length > 1) {
                                        mj7Var2.h3 = 3;
                                    } else {
                                        mj7Var2.h3 = 1;
                                    }
                                }
                                mj7Var2.i3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i5 == 0 && split2.length > 1) {
                                    mj7Var2.h3 = 4;
                                }
                                mj7Var2.i3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i5 == 0) {
                                    mj7Var2.h3 = 2;
                                }
                                mj7Var2.i3 |= 2;
                            }
                            if (split3.length > 1) {
                                mj7Var2.k3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = mj7Var2.a4.edit();
                edit3.putBoolean("remoteConfigLoaded", mj7Var2.F3);
                edit3.putInt("maxGroupCount", mj7Var2.Q2);
                edit3.putInt("maxMegagroupCount", mj7Var2.S2);
                edit3.putInt("maxEditTime", mj7Var2.T2);
                edit3.putInt("ratingDecay", mj7Var2.U2);
                edit3.putInt("maxRecentGifsCount", mj7Var2.a3);
                edit3.putInt("maxRecentStickersCount", mj7Var2.Y2);
                edit3.putInt("maxFaveStickersCount", mj7Var2.Z2);
                edit3.putInt("callReceiveTimeout", mj7Var2.b3);
                edit3.putInt("callRingTimeout", mj7Var2.c3);
                edit3.putInt("callConnectTimeout", mj7Var2.d3);
                edit3.putInt("callPacketTimeout", mj7Var2.e3);
                edit3.putString("linkPrefix", mj7Var2.P2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", mj7Var2.f3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", mj7Var2.g3);
                edit3.putInt("maxMessageLength", mj7Var2.l3);
                edit3.putInt("maxCaptionLength", mj7Var2.m3);
                edit3.putBoolean("preloadFeaturedStickers", mj7Var2.o3);
                edit3.putInt("revokeTimeLimit", mj7Var2.V2);
                edit3.putInt("revokeTimePmLimit", mj7Var2.W2);
                edit3.putInt("mapProvider", mj7Var2.h3);
                String str8 = mj7Var2.k3;
                if (str8 != null) {
                    edit3.putString("pk", str8);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", mj7Var2.X2);
                edit3.putBoolean("fpnvAllowed", mj7Var2.G3);
                edit3.putBoolean("blockedCountry", mj7Var2.n3);
                edit3.putString("gifSearchBot", mj7Var2.r3);
                edit3.putString("imageSearchBot", mj7Var2.s3);
                edit3.putString("dcDomainName2", mj7Var2.t3);
                edit3.putInt("webFileDatacenterId", mj7Var2.u3);
                edit3.putString("suggestedLangCode", mj7Var2.v3);
                edit3.putBoolean("forceTryIpV6", z);
                String str9 = tL_config.autologin_token;
                mj7Var2.C3 = str9;
                edit3.putString("autologinToken", str9);
                edit3.commit();
                mj7Var2.getConnectionsManager().setForceTryIpV6(z);
                ii6 D02 = ii6.D0();
                int i6 = mj7Var2.currentAccount;
                int i7 = tL_config.lang_pack_version;
                int i8 = tL_config.base_lang_pack_version;
                fi6 fi6Var = D02.B;
                if (fi6Var != null && (fi6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i9 = D02.B.i;
                        if (i9 < i8) {
                            cg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i9 + ", remote is " + i8 + ")");
                            D02.P = true;
                            fi6 fi6Var2 = D02.B;
                            D02.f(fi6Var2, fi6Var2.e, false, i6, new xh6(D02, i6, (byte) 0));
                        } else {
                            cg4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i9 + ", remote is " + i8 + ")");
                        }
                    }
                    int i10 = D02.B.h;
                    if (i10 < i7) {
                        cg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i10 + ", remote is " + i7 + ")");
                        D02.P = true;
                        fi6 fi6Var3 = D02.B;
                        D02.f(fi6Var3, fi6Var3.c, false, i6, new xh6(D02, i6, (byte) 1));
                    } else {
                        cg4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i10 + ", remote is " + i7 + ")");
                    }
                }
                mj7Var2.getNotificationCenter().k(181, new Object[0]);
                return;
            case 9:
                mj7 mj7Var3 = (mj7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                mj7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                mj7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    mj7Var3.getNotificationCenter().k(31, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    dk.f(mj7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    return;
                }
                mj7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 10:
                am7 am7Var = (am7) obj2;
                bb7 bb7Var = (bb7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bb7Var.k.getObjectSize());
                    bb7Var.k.serializeToStream(nativeByteBuffer);
                    if (bb7Var.a == 2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (bb7Var.f) {
                        i |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = am7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, bb7.B0(bb7Var.k));
                    executeFast2.bindInteger(2, bb7Var.f1());
                    executeFast2.bindLong(3, bb7Var.k.random_id);
                    executeFast2.bindInteger(4, bb7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = bb7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str10 = bb7Var.b;
                    if (str10 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str10);
                    }
                    String str11 = bb7Var.c;
                    if (str11 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str11);
                    }
                    executeFast2.bindInteger(9, i);
                    executeFast2.bindLong(10, bb7.c2(am7Var.currentAccount, bb7Var.k, false, false));
                    executeFast2.bindInteger(11, (bb7Var.I ? 1 : 0) + (bb7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e3) {
                    am7Var.p(e3, true);
                    return;
                }
            case 11:
                e7b.v(((rga) obj2).currentAccount, false).e0((ArrayList) obj);
                return;
            case 12:
                b9c b9cVar = (b9c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (zl7 zl7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(zl7Var)).intValue();
                    TLRPC.TL_forumTopic f3 = b9cVar.f(-zl7Var.a, zl7Var.b);
                    if (f3 != null) {
                        f3.read_outbox_max_id = Math.max(f3.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-zl7Var.a));
                        TLRPC.Message message2 = f3.topMessage;
                        if (message2 != null && f3.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sv7.f(b9cVar.currentAccount).k(325, (Long) it.next(), Boolean.TRUE);
                }
                return;
            case 13:
                b9c b9cVar2 = (b9c) obj2;
                List list2 = (List) obj;
                uo6 uo6Var = b9cVar2.e;
                HashSet hashSet2 = new HashSet();
                uo6 uo6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    y8c y8cVar = (y8c) list2.get(i11);
                    if (y8cVar.i) {
                        if (uo6Var2 == null) {
                            uo6Var2 = new uo6();
                        }
                        ArrayList arrayList3 = (ArrayList) uo6Var2.f(y8cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            uo6Var2.k(y8cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (bf2.o0(b9cVar2.currentAccount, y8cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = y8cVar.c;
                        } else {
                            tL_forumTopic.id = (int) y8cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f4 = b9cVar2.f(-y8cVar.b, y8cVar.c);
                        if (f4 != null) {
                            if (y8cVar.j) {
                                int i12 = y8cVar.e;
                                if (i12 >= 0) {
                                    f4.unread_count = i12;
                                }
                                int i13 = y8cVar.d;
                                if (i13 >= 0) {
                                    f4.unread_mentions_count = i13;
                                }
                            } else {
                                uo6Var.l(b9c.p(f4.top_message, -y8cVar.b));
                                f4.topMessage = y8cVar.g;
                                f4.groupedMessages = y8cVar.h;
                                int i14 = y8cVar.f;
                                f4.top_message = i14;
                                f4.unread_count = y8cVar.e;
                                f4.unread_mentions_count = y8cVar.d;
                                uo6Var.k(b9c.p(i14, -y8cVar.b), f4);
                            }
                            int i15 = y8cVar.a;
                            if (i15 > 0) {
                                f4.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-y8cVar.b));
                        }
                        if (f4 != null && y8cVar.k) {
                            f4.totalMessagesCount = 0;
                            b9cVar2.k(y8cVar.b, y8cVar.c);
                        }
                    }
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    b9cVar2.y(((Long) it2.next()).longValue(), true);
                }
                if (uo6Var2 != null) {
                    for (int i16 = 0; i16 < uo6Var2.m(); i16++) {
                        b9cVar2.v(-uo6Var2.j(i16), (ArrayList) uo6Var2.n(i16), null);
                    }
                    return;
                }
                return;
            case 14:
                b9c b9cVar3 = (b9c) obj2;
                e eVar = (e) obj;
                b9cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = ii6.M0(2131748696, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.a0(null, null, 2131748666, Integer.valueOf(mj7.s1(b9cVar3.currentAccount).n4.y1.f()));
                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                eVar.showDialog(deVar);
                return;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                uc ucVar = ((b1) obj2).n2;
                ucVar.b.remove(tL_aiComposeTone);
                ucVar.d();
                ucVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(ucVar.a).sendRequest(savetone, null);
                return;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    return;
                }
                return;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                return;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((k7a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.F1 != z2) {
                    ValueAnimator valueAnimator = aVar.H1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f5 = aVar.G1;
                    aVar.F1 = z2;
                    if (!canScrollVertically) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f);
                    aVar.H1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, (byte) 4));
                    aVar.H1.addListener(new t5(aVar, z2, (byte) 1));
                    aVar.H1.setDuration(320L);
                    aVar.H1.setInterpolator(f73.h);
                    aVar.H1.start();
                    return;
                }
                return;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.F1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.H1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f6 = aVar2.G1;
                    aVar2.F1 = z3;
                    if (!canScrollVertically2) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f6, f);
                    aVar2.H1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, (byte) 3));
                    aVar2.H1.addListener(new t5(aVar2, z3, (byte) 0));
                    aVar2.H1.setDuration(320L);
                    aVar2.H1.setInterpolator(f73.h);
                    aVar2.H1.start();
                    return;
                }
                return;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.w1;
                actionBarLayout.c0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.I0;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.w1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                return;
            case 22:
                fc fcVar = (fc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    fcVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    fcVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        fcVar.Z = true;
                        fcVar.b0 = fcVar.F0();
                        fcVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        fcVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = fcVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                fcVar.L0(true);
                return;
            case 23:
                ((View) obj2).postOnAnimation((be) obj);
                return;
            case 24:
                hl8 hl8Var = (hl8) obj;
                if (((boolean[]) obj2)[0]) {
                    hl8Var.run();
                    return;
                }
                return;
            case 25:
                ((gt) obj2).d0((TLRPC.TL_messages_archivedStickers) obj);
                return;
            case 26:
                o oVar = (o) obj2;
                su suVar = (su) obj;
                px pxVar = oVar.L;
                if (pxVar != null) {
                    pxVar.a(true);
                }
                if (oVar.O0 == suVar) {
                    oVar.O0 = null;
                    return;
                }
                return;
            case 27:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                return;
            case 28:
                ((dw) obj2).b((SpannableString) obj);
                return;
            default:
                q10.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((eu2) obj).e();
                return;
        }
    }
}
