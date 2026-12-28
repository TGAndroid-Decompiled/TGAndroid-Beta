package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u74 extends ph0 {
    public static volatile u74[] a = new u74[4];

    public static TLRPC.TL_message b(tzb tzbVar) {
        int i;
        int i2;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = tzbVar.out;
        tL_message.id = (tzbVar.id & (-1879048193)) | 1610612736;
        cic cicVar = tzbVar.from_id;
        if (cicVar != null) {
            tL_message.from_id = cicVar;
            tL_message.flags |= 256;
        }
        tL_message.peer_id = tzbVar.peer_id;
        int i3 = tzbVar.anchor_msg_id;
        tL_message.ephemeralAnchorMsgId = i3;
        if (!tzbVar.welcome && i3 == 0) {
            tL_message.ephemeralReceiverBotId = tzbVar.receiver_id;
        } else {
            tL_message.ephemeralReceiverBotId = -1L;
        }
        tL_message.date = tzbVar.date;
        tL_message.message = tzbVar.message;
        tL_message.transcribed = tzbVar.transcribed;
        tL_message.transcription_timestamps = tzbVar.transcription_timestamps;
        if (tzbVar.noforwards) {
            tL_message.noforwards = true;
            tL_message.flags |= 67108864;
        }
        if (tzbVar.invert_media) {
            tL_message.invert_media = true;
            tL_message.flags |= 134217728;
        }
        ylc ylcVar = tzbVar.rich_message;
        if (ylcVar != null) {
            tL_message.rich_message = ylcVar;
            tL_message.flags2 |= 8192;
        }
        ArrayList<TLRPC.MessageEntity> arrayList = tzbVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_message.entities = tzbVar.entities;
            tL_message.flags |= 128;
        }
        TLRPC.MessageMedia messageMedia = tzbVar.media;
        if (messageMedia != null && tzbVar.rich_message == null) {
            tL_message.media = messageMedia;
            tL_message.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = tzbVar.reply_markup;
        if (replyMarkup != null) {
            tL_message.reply_markup = replyMarkup;
            tL_message.flags |= 64;
        }
        long j = tzbVar.via_bot_id;
        if (j != 0) {
            tL_message.via_bot_id = j;
            tL_message.flags |= 2048;
        }
        TLRPC.MessageReplyHeader messageReplyHeader = tzbVar.reply_to;
        if (messageReplyHeader != null) {
            TLRPC.MessageReplyHeader messageReplyHeader2 = (TLRPC.MessageReplyHeader) TLObject.deepCopy(messageReplyHeader, new as3((byte) 15));
            tL_message.reply_to = messageReplyHeader2;
            if (tzbVar.reply_to.reply_to_ephemeral && (i2 = messageReplyHeader2.reply_to_msg_id) != 0) {
                messageReplyHeader2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (messageReplyHeader2.reply_to_top_id == 0 && (i = tzbVar.top_msg_id) != 0) {
                messageReplyHeader2.reply_to_top_id = i;
                messageReplyHeader2.forum_topic = true;
                messageReplyHeader2.flags |= 2;
            }
            tL_message.flags |= 8;
        } else if (tzbVar.top_msg_id != 0) {
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.reply_to_top_id = tzbVar.top_msg_id;
            tL_messageReplyHeader.forum_topic = true;
            tL_messageReplyHeader.flags |= 2;
            tL_message.flags |= 8;
        }
        xa7.E0(tL_message);
        return tL_message;
    }

    public static uzb c(int i, TLRPC.Message message) {
        ?? tLObject = new TLObject();
        tLObject.out = message.out;
        tLObject.invert_media = message.invert_media;
        tLObject.noforwards = message.noforwards;
        tLObject.id = xa7.T(message.id);
        tLObject.from_id = message.from_id;
        tLObject.peer_id = message.peer_id;
        tLObject.receiver_id = message.ephemeralReceiverBotId;
        if (i != 0) {
            tLObject.top_msg_id = i;
            tLObject.flags |= 2;
        }
        tLObject.date = message.date;
        tLObject.message = message.message;
        tLObject.transcribed = message.transcribed;
        tLObject.transcription_timestamps = message.transcription_timestamps;
        tLObject.entities = message.entities;
        tLObject.media = message.media;
        tLObject.reply_markup = message.reply_markup;
        tLObject.reply_to = message.reply_to;
        tLObject.rich_message = message.rich_message;
        tLObject.via_bot_id = message.via_bot_id;
        tLObject.anchor_msg_id = message.ephemeralAnchorMsgId;
        return tLObject;
    }

    public static u74 g(int i) {
        u74 u74Var;
        u74 u74Var2 = a[i];
        if (u74Var2 == null) {
            synchronized (u74.class) {
                u74Var = a[i];
                if (u74Var == null) {
                    ?? r0 = a;
                    ?? ph0Var = new ph0(i);
                    r0[i] = ph0Var;
                    u74Var = ph0Var;
                }
            }
            return u74Var;
        }
        return u74Var2;
    }

    public final boolean a(TLMethod tLMethod, List list, d8f d8fVar) {
        vub P0;
        vub P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof bud)) {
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
                t6c t6cVar = tL_messages_sendMessage.reply_to;
                boolean z = t6cVar instanceof v6c;
                t6c t6cVar2 = t6cVar;
                if (z) {
                    v6c v6cVar = (v6c) t6cVar;
                    t6cVar2 = t6cVar;
                    if (xa7.s3(v6cVar.reply_to_msg_id)) {
                        ?? t6cVar3 = new t6c();
                        t6cVar3.id = xa7.T(v6cVar.reply_to_msg_id);
                        t6cVar2 = t6cVar3;
                    }
                }
                tLMethod2.reply_to = t6cVar2;
                tLMethod2.rich_message = tL_messages_sendMessage.rich_message;
                tLMethod2.invert_media = tL_messages_sendMessage.invert_media;
                d8fVar.a(tLMethod2);
                return false;
            }
            long m = fj3.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, d8fVar);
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
                t6c t6cVar4 = tL_messages_sendMedia.reply_to;
                boolean z2 = t6cVar4 instanceof v6c;
                t6c t6cVar5 = t6cVar4;
                if (z2) {
                    v6c v6cVar2 = (v6c) t6cVar4;
                    t6cVar5 = t6cVar4;
                    if (xa7.s3(v6cVar2.reply_to_msg_id)) {
                        ?? t6cVar6 = new t6c();
                        t6cVar6.id = xa7.T(v6cVar2.reply_to_msg_id);
                        t6cVar5 = t6cVar6;
                    }
                }
                tLMethod3.reply_to = t6cVar5;
                tLMethod3.invert_media = tL_messages_sendMedia.invert_media;
                d8fVar.a(tLMethod3);
                return false;
            }
            long m2 = fj3.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, d8fVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        vub P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, xo6 xo6Var) {
        String substring;
        String str2;
        if (str != null && xo6Var != null && !xo6Var.i() && str.startsWith("/") && str.length() >= 2) {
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
                for (int i = 0; i < xo6Var.m(); i++) {
                    oqb oqbVar = (oqb) xo6Var.n(i);
                    if (n6f.t(getMessagesController().b2(Long.valueOf(oqbVar.user_id)), str2)) {
                        ArrayList<lqb> arrayList = oqbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            lqb lqbVar = arrayList.get(i2);
                            i2++;
                            lqb lqbVar2 = lqbVar;
                            if (lqbVar2.command.equalsIgnoreCase(substring)) {
                                if (!lqbVar2.ephemeral) {
                                    return 0L;
                                }
                                return oqbVar.user_id;
                            }
                        }
                        continue;
                    }
                }
                return 0L;
            }
            long j = 0;
            boolean z = false;
            for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                oqb oqbVar2 = (oqb) xo6Var.n(i3);
                ArrayList<lqb> arrayList2 = oqbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    lqb lqbVar3 = arrayList2.get(i4);
                    i4++;
                    lqb lqbVar4 = lqbVar3;
                    if (lqbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = oqbVar2.user_id;
                        z = lqbVar4.ephemeral;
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
            xo6 xo6Var = new xo6(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oqb oqbVar = (oqb) obj;
                xo6Var.k(oqbVar.user_id, oqbVar);
            }
            return e(str, xo6Var);
        }
        return 0L;
    }
}
