package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u54 extends jh0 {
    public static volatile u54[] a = new u54[4];

    public static thc b(fxb fxbVar) {
        int i;
        int i2;
        ?? facVar = new fac();
        facVar.out = fxbVar.out;
        facVar.id = (fxbVar.id & (-1879048193)) | 1610612736;
        bnc bncVar = fxbVar.from_id;
        if (bncVar != null) {
            facVar.from_id = bncVar;
            facVar.flags |= 256;
        }
        facVar.peer_id = fxbVar.peer_id;
        int i3 = fxbVar.anchor_msg_id;
        facVar.ephemeralAnchorMsgId = i3;
        if (!fxbVar.welcome && i3 == 0) {
            facVar.ephemeralReceiverBotId = fxbVar.receiver_id;
        } else {
            facVar.ephemeralReceiverBotId = -1L;
        }
        facVar.date = fxbVar.date;
        facVar.message = fxbVar.message;
        facVar.transcribed = fxbVar.transcribed;
        facVar.transcription_timestamps = fxbVar.transcription_timestamps;
        if (fxbVar.noforwards) {
            facVar.noforwards = true;
            facVar.flags |= 67108864;
        }
        if (fxbVar.invert_media) {
            facVar.invert_media = true;
            facVar.flags |= 134217728;
        }
        trc trcVar = fxbVar.rich_message;
        if (trcVar != null) {
            facVar.rich_message = trcVar;
            facVar.flags2 |= 8192;
        }
        ArrayList<fec> arrayList = fxbVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            facVar.entities = fxbVar.entities;
            facVar.flags |= 128;
        }
        mfc mfcVar = fxbVar.media;
        if (mfcVar != null && fxbVar.rich_message == null) {
            facVar.media = mfcVar;
            facVar.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = fxbVar.reply_markup;
        if (replyMarkup != null) {
            facVar.reply_markup = replyMarkup;
            facVar.flags |= 64;
        }
        long j = fxbVar.via_bot_id;
        if (j != 0) {
            facVar.via_bot_id = j;
            facVar.flags |= 2048;
        }
        ihc ihcVar = fxbVar.reply_to;
        if (ihcVar != null) {
            ihc ihcVar2 = (ihc) TLObject.deepCopy(ihcVar, new lq3((byte) 14));
            facVar.reply_to = ihcVar2;
            if (fxbVar.reply_to.reply_to_ephemeral && (i2 = ihcVar2.reply_to_msg_id) != 0) {
                ihcVar2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (ihcVar2.reply_to_top_id == 0 && (i = fxbVar.top_msg_id) != 0) {
                ihcVar2.reply_to_top_id = i;
                ihcVar2.forum_topic = true;
                ihcVar2.flags |= 2;
            }
            facVar.flags |= 8;
        } else if (fxbVar.top_msg_id != 0) {
            ihc ihcVar3 = new ihc();
            facVar.reply_to = ihcVar3;
            ihcVar3.reply_to_top_id = fxbVar.top_msg_id;
            ihcVar3.forum_topic = true;
            ihcVar3.flags |= 2;
            facVar.flags |= 8;
        }
        z77.E0(facVar);
        return facVar;
    }

    public static gxb c(int i, fac facVar) {
        ?? tLObject = new TLObject();
        tLObject.out = facVar.out;
        tLObject.invert_media = facVar.invert_media;
        tLObject.noforwards = facVar.noforwards;
        tLObject.id = z77.T(facVar.id);
        tLObject.from_id = facVar.from_id;
        tLObject.peer_id = facVar.peer_id;
        tLObject.receiver_id = facVar.ephemeralReceiverBotId;
        if (i != 0) {
            tLObject.top_msg_id = i;
            tLObject.flags |= 2;
        }
        tLObject.date = facVar.date;
        tLObject.message = facVar.message;
        tLObject.transcribed = facVar.transcribed;
        tLObject.transcription_timestamps = facVar.transcription_timestamps;
        tLObject.entities = facVar.entities;
        tLObject.media = facVar.media;
        tLObject.reply_markup = facVar.reply_markup;
        tLObject.reply_to = facVar.reply_to;
        tLObject.rich_message = facVar.rich_message;
        tLObject.via_bot_id = facVar.via_bot_id;
        tLObject.anchor_msg_id = facVar.ephemeralAnchorMsgId;
        return tLObject;
    }

    public static u54 g(int i) {
        u54 u54Var;
        u54 u54Var2 = a[i];
        if (u54Var2 == null) {
            synchronized (u54.class) {
                u54Var = a[i];
                if (u54Var == null) {
                    ?? r0 = a;
                    ?? jh0Var = new jh0(i);
                    r0[i] = jh0Var;
                    u54Var = jh0Var;
                }
            }
            return u54Var;
        }
        return u54Var2;
    }

    public final boolean a(TLMethod tLMethod, List list, yjf yjfVar) {
        lqb P0;
        lqb P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof y5e)) {
            return true;
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
            TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod;
            if (tL_messages_sendMessage.ephemeralReceiverBotId != 0) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = tL_messages_sendMessage.peer;
                if (tL_messages_sendMessage.ephemeralReceiverBotId == -1) {
                    tLMethod2.receiver_id = new TLObject();
                    tLMethod2.welcome = true;
                } else {
                    tLMethod2.receiver_id = getMessagesController().s1(tL_messages_sendMessage.ephemeralReceiverBotId);
                }
                tLMethod2.query_id = 0L;
                tLMethod2.message = tL_messages_sendMessage.message;
                tLMethod2.entities = tL_messages_sendMessage.entities;
                tLMethod2.media = null;
                tLMethod2.reply_markup = tL_messages_sendMessage.reply_markup;
                tLMethod2.rich_message = tL_messages_sendMessage.rich_message;
                tLMethod2.random_id = tL_messages_sendMessage.random_id;
                l5c l5cVar = tL_messages_sendMessage.reply_to;
                boolean z = l5cVar instanceof n5c;
                l5c l5cVar2 = l5cVar;
                if (z) {
                    n5c n5cVar = (n5c) l5cVar;
                    l5cVar2 = l5cVar;
                    if (z77.t3(n5cVar.reply_to_msg_id)) {
                        ?? l5cVar3 = new l5c();
                        l5cVar3.id = z77.T(n5cVar.reply_to_msg_id);
                        l5cVar2 = l5cVar3;
                    }
                }
                tLMethod2.reply_to = l5cVar2;
                tLMethod2.rich_message = tL_messages_sendMessage.rich_message;
                tLMethod2.invert_media = tL_messages_sendMessage.invert_media;
                yjfVar.a(tLMethod2);
                return false;
            }
            long m = nth.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, yjfVar);
                }
            }
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            if (tL_messages_sendMedia.ephemeralReceiverBotId != 0) {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = tL_messages_sendMedia.peer;
                if (tL_messages_sendMedia.ephemeralReceiverBotId == -1) {
                    tLMethod3.receiver_id = new TLObject();
                    tLMethod3.welcome = true;
                } else {
                    tLMethod3.receiver_id = getMessagesController().s1(tL_messages_sendMedia.ephemeralReceiverBotId);
                }
                tLMethod3.query_id = 0L;
                tLMethod3.message = tL_messages_sendMedia.message;
                tLMethod3.entities = tL_messages_sendMedia.entities;
                tLMethod3.media = tL_messages_sendMedia.media;
                if (tL_messages_sendMedia.transcribed && !tLMethod3.welcome) {
                    tLMethod3.transcribed = true;
                    tLMethod3.transcription_timestamps = tL_messages_sendMedia.transcription_timestamps;
                }
                tLMethod3.reply_markup = tL_messages_sendMedia.reply_markup;
                tLMethod3.rich_message = null;
                tLMethod3.random_id = tL_messages_sendMedia.random_id;
                l5c l5cVar4 = tL_messages_sendMedia.reply_to;
                boolean z2 = l5cVar4 instanceof n5c;
                l5c l5cVar5 = l5cVar4;
                if (z2) {
                    n5c n5cVar2 = (n5c) l5cVar4;
                    l5cVar5 = l5cVar4;
                    if (z77.t3(n5cVar2.reply_to_msg_id)) {
                        ?? l5cVar6 = new l5c();
                        l5cVar6.id = z77.T(n5cVar2.reply_to_msg_id);
                        l5cVar5 = l5cVar6;
                    }
                }
                tLMethod3.reply_to = l5cVar5;
                tLMethod3.invert_media = tL_messages_sendMedia.invert_media;
                yjfVar.a(tLMethod3);
                return false;
            }
            long m2 = nth.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, yjfVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        lqb P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, bm6 bm6Var) {
        String substring;
        String str2;
        if (str != null && bm6Var != null && !bm6Var.i() && str.startsWith("/") && str.length() >= 2) {
            int indexOf = str.indexOf(32);
            if (indexOf != -1) {
                substring = str.substring(1, indexOf);
            } else {
                substring = str.substring(1);
            }
            int indexOf2 = substring.indexOf(64);
            if (indexOf2 != -1) {
                String substring2 = substring.substring(0, indexOf2);
                str2 = substring.substring(indexOf2 + 1);
                substring = substring2;
            } else {
                str2 = null;
            }
            if (substring.isEmpty()) {
                return 0L;
            }
            if (str2 != null) {
                for (int i = 0; i < bm6Var.m(); i++) {
                    qlb qlbVar = (qlb) bm6Var.n(i);
                    if (iif.t(getMessagesController().b2(Long.valueOf(qlbVar.user_id)), str2)) {
                        ArrayList<nlb> arrayList = qlbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            nlb nlbVar = arrayList.get(i2);
                            i2++;
                            nlb nlbVar2 = nlbVar;
                            if (nlbVar2.command.equalsIgnoreCase(substring)) {
                                if (!nlbVar2.ephemeral) {
                                    return 0L;
                                }
                                return qlbVar.user_id;
                            }
                        }
                        continue;
                    }
                }
                return 0L;
            }
            long j = 0;
            boolean z = false;
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                qlb qlbVar2 = (qlb) bm6Var.n(i3);
                ArrayList<nlb> arrayList2 = qlbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    nlb nlbVar3 = arrayList2.get(i4);
                    i4++;
                    nlb nlbVar4 = nlbVar3;
                    if (nlbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = qlbVar2.user_id;
                        z = nlbVar4.ephemeral;
                    }
                }
            }
            if (z) {
                return j;
            }
        }
        return 0L;
    }

    public final long f(String str, ArrayList arrayList) {
        if (str != null && arrayList != null && !arrayList.isEmpty() && str.startsWith("/") && str.length() >= 2) {
            bm6 bm6Var = new bm6(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qlb qlbVar = (qlb) obj;
                bm6Var.k(qlbVar.user_id, qlbVar);
            }
            return e(str, bm6Var);
        }
        return 0L;
    }
}
