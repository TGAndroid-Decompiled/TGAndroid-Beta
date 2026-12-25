package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
public final class ob4 extends li0 {
    public static volatile ob4[] a = new ob4[4];

    public static TLRPC.TL_message b(TL_ephemeral.EphemeralMessage ephemeralMessage) {
        int i;
        int i2;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = ephemeralMessage.out;
        tL_message.id = (ephemeralMessage.id & (-1879048193)) | 1610612736;
        TLRPC.Peer peer = ephemeralMessage.from_id;
        if (peer != null) {
            tL_message.from_id = peer;
            tL_message.flags |= 256;
        }
        tL_message.peer_id = ephemeralMessage.peer_id;
        int i3 = ephemeralMessage.anchor_msg_id;
        tL_message.ephemeralAnchorMsgId = i3;
        if (!ephemeralMessage.welcome && i3 == 0) {
            tL_message.ephemeralReceiverBotId = ephemeralMessage.receiver_id;
        } else {
            tL_message.ephemeralReceiverBotId = -1L;
        }
        tL_message.date = ephemeralMessage.date;
        tL_message.message = ephemeralMessage.message;
        tL_message.transcribed = ephemeralMessage.transcribed;
        tL_message.transcription_timestamps = ephemeralMessage.transcription_timestamps;
        if (ephemeralMessage.noforwards) {
            tL_message.noforwards = true;
            tL_message.flags |= 67108864;
        }
        if (ephemeralMessage.invert_media) {
            tL_message.invert_media = true;
            tL_message.flags |= 134217728;
        }
        TL_iv.RichMessage richMessage = ephemeralMessage.rich_message;
        if (richMessage != null) {
            tL_message.rich_message = richMessage;
            tL_message.flags2 |= 8192;
        }
        ArrayList<TLRPC.MessageEntity> arrayList = ephemeralMessage.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_message.entities = ephemeralMessage.entities;
            tL_message.flags |= 128;
        }
        TLRPC.MessageMedia messageMedia = ephemeralMessage.media;
        if (messageMedia != null && ephemeralMessage.rich_message == null) {
            tL_message.media = messageMedia;
            tL_message.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = ephemeralMessage.reply_markup;
        if (replyMarkup != null) {
            tL_message.reply_markup = replyMarkup;
            tL_message.flags |= 64;
        }
        long j = ephemeralMessage.via_bot_id;
        if (j != 0) {
            tL_message.via_bot_id = j;
            tL_message.flags |= 2048;
        }
        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
        if (messageReplyHeader != null) {
            TLRPC.MessageReplyHeader messageReplyHeader2 = (TLRPC.MessageReplyHeader) TLObject.deepCopy(messageReplyHeader, new fv3((byte) 15));
            tL_message.reply_to = messageReplyHeader2;
            if (ephemeralMessage.reply_to.reply_to_ephemeral && (i2 = messageReplyHeader2.reply_to_msg_id) != 0) {
                messageReplyHeader2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (messageReplyHeader2.reply_to_top_id == 0 && (i = ephemeralMessage.top_msg_id) != 0) {
                messageReplyHeader2.reply_to_top_id = i;
                messageReplyHeader2.forum_topic = true;
                messageReplyHeader2.flags |= 2;
            }
            tL_message.flags |= 8;
        } else if (ephemeralMessage.top_msg_id != 0) {
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.reply_to_top_id = ephemeralMessage.top_msg_id;
            tL_messageReplyHeader.forum_topic = true;
            tL_messageReplyHeader.flags |= 2;
            tL_message.flags |= 8;
        }
        qh7.E0(tL_message);
        return tL_message;
    }

    public static TL_ephemeral.TL_ephemeralMessage c(int i, TLRPC.Message message) {
        TL_ephemeral.TL_ephemeralMessage tL_ephemeralMessage = new TL_ephemeral.TL_ephemeralMessage();
        tL_ephemeralMessage.out = message.out;
        tL_ephemeralMessage.invert_media = message.invert_media;
        tL_ephemeralMessage.noforwards = message.noforwards;
        tL_ephemeralMessage.id = qh7.T(message.id);
        tL_ephemeralMessage.from_id = message.from_id;
        tL_ephemeralMessage.peer_id = message.peer_id;
        tL_ephemeralMessage.receiver_id = message.ephemeralReceiverBotId;
        if (i != 0) {
            tL_ephemeralMessage.top_msg_id = i;
            tL_ephemeralMessage.flags |= 2;
        }
        tL_ephemeralMessage.date = message.date;
        tL_ephemeralMessage.message = message.message;
        tL_ephemeralMessage.transcribed = message.transcribed;
        tL_ephemeralMessage.transcription_timestamps = message.transcription_timestamps;
        tL_ephemeralMessage.entities = message.entities;
        tL_ephemeralMessage.media = message.media;
        tL_ephemeralMessage.reply_markup = message.reply_markup;
        tL_ephemeralMessage.reply_to = message.reply_to;
        tL_ephemeralMessage.rich_message = message.rich_message;
        tL_ephemeralMessage.via_bot_id = message.via_bot_id;
        tL_ephemeralMessage.anchor_msg_id = message.ephemeralAnchorMsgId;
        return tL_ephemeralMessage;
    }

    public static ob4 g(int i) {
        ob4 ob4Var;
        ob4 ob4Var2 = a[i];
        if (ob4Var2 == null) {
            synchronized (ob4.class) {
                ob4Var = a[i];
                if (ob4Var == null) {
                    ?? r0 = a;
                    ?? li0Var = new li0(i);
                    r0[i] = li0Var;
                    ob4Var = li0Var;
                }
            }
            return ob4Var;
        }
        return ob4Var2;
    }

    public final boolean a(TLMethod tLMethod, List list, cxc cxcVar) {
        TLRPC.ChatFull P0;
        TLRPC.ChatFull P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof TLMethod_ephemeral_sendMessage)) {
            return true;
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
            TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod;
            if (tL_messages_sendMessage.ephemeralReceiverBotId != 0) {
                TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage = new TLMethod_ephemeral_sendMessage();
                tLMethod_ephemeral_sendMessage.peer = tL_messages_sendMessage.peer;
                if (tL_messages_sendMessage.ephemeralReceiverBotId == -1) {
                    tLMethod_ephemeral_sendMessage.receiver_id = new TLRPC.TL_inputUserEmpty();
                    tLMethod_ephemeral_sendMessage.welcome = true;
                } else {
                    tLMethod_ephemeral_sendMessage.receiver_id = getMessagesController().s1(tL_messages_sendMessage.ephemeralReceiverBotId);
                }
                tLMethod_ephemeral_sendMessage.query_id = 0L;
                tLMethod_ephemeral_sendMessage.message = tL_messages_sendMessage.message;
                tLMethod_ephemeral_sendMessage.entities = tL_messages_sendMessage.entities;
                tLMethod_ephemeral_sendMessage.media = null;
                tLMethod_ephemeral_sendMessage.reply_markup = tL_messages_sendMessage.reply_markup;
                tLMethod_ephemeral_sendMessage.rich_message = tL_messages_sendMessage.rich_message;
                tLMethod_ephemeral_sendMessage.random_id = tL_messages_sendMessage.random_id;
                TLRPC.InputReplyTo inputReplyTo = tL_messages_sendMessage.reply_to;
                boolean z = inputReplyTo instanceof TLRPC.TL_inputReplyToMessage;
                TLRPC.TL_inputReplyToEphemeralMessage tL_inputReplyToEphemeralMessage = inputReplyTo;
                if (z) {
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = (TLRPC.TL_inputReplyToMessage) inputReplyTo;
                    tL_inputReplyToEphemeralMessage = inputReplyTo;
                    if (qh7.r3(tL_inputReplyToMessage.reply_to_msg_id)) {
                        TLRPC.TL_inputReplyToEphemeralMessage tL_inputReplyToEphemeralMessage2 = new TLRPC.TL_inputReplyToEphemeralMessage();
                        tL_inputReplyToEphemeralMessage2.id = qh7.T(tL_inputReplyToMessage.reply_to_msg_id);
                        tL_inputReplyToEphemeralMessage = tL_inputReplyToEphemeralMessage2;
                    }
                }
                tLMethod_ephemeral_sendMessage.reply_to = tL_inputReplyToEphemeralMessage;
                tLMethod_ephemeral_sendMessage.rich_message = tL_messages_sendMessage.rich_message;
                tLMethod_ephemeral_sendMessage.invert_media = tL_messages_sendMessage.invert_media;
                cxcVar.a(tLMethod_ephemeral_sendMessage);
                return false;
            }
            long m = im3.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, cxcVar);
                }
            }
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            if (tL_messages_sendMedia.ephemeralReceiverBotId != 0) {
                TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage2 = new TLMethod_ephemeral_sendMessage();
                tLMethod_ephemeral_sendMessage2.peer = tL_messages_sendMedia.peer;
                if (tL_messages_sendMedia.ephemeralReceiverBotId == -1) {
                    tLMethod_ephemeral_sendMessage2.receiver_id = new TLRPC.TL_inputUserEmpty();
                    tLMethod_ephemeral_sendMessage2.welcome = true;
                } else {
                    tLMethod_ephemeral_sendMessage2.receiver_id = getMessagesController().s1(tL_messages_sendMedia.ephemeralReceiverBotId);
                }
                tLMethod_ephemeral_sendMessage2.query_id = 0L;
                tLMethod_ephemeral_sendMessage2.message = tL_messages_sendMedia.message;
                tLMethod_ephemeral_sendMessage2.entities = tL_messages_sendMedia.entities;
                tLMethod_ephemeral_sendMessage2.media = tL_messages_sendMedia.media;
                if (tL_messages_sendMedia.transcribed && !tLMethod_ephemeral_sendMessage2.welcome) {
                    tLMethod_ephemeral_sendMessage2.transcribed = true;
                    tLMethod_ephemeral_sendMessage2.transcription_timestamps = tL_messages_sendMedia.transcription_timestamps;
                }
                tLMethod_ephemeral_sendMessage2.reply_markup = tL_messages_sendMedia.reply_markup;
                tLMethod_ephemeral_sendMessage2.rich_message = null;
                tLMethod_ephemeral_sendMessage2.random_id = tL_messages_sendMedia.random_id;
                TLRPC.InputReplyTo inputReplyTo2 = tL_messages_sendMedia.reply_to;
                boolean z2 = inputReplyTo2 instanceof TLRPC.TL_inputReplyToMessage;
                TLRPC.TL_inputReplyToEphemeralMessage tL_inputReplyToEphemeralMessage3 = inputReplyTo2;
                if (z2) {
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage2 = (TLRPC.TL_inputReplyToMessage) inputReplyTo2;
                    tL_inputReplyToEphemeralMessage3 = inputReplyTo2;
                    if (qh7.r3(tL_inputReplyToMessage2.reply_to_msg_id)) {
                        TLRPC.TL_inputReplyToEphemeralMessage tL_inputReplyToEphemeralMessage4 = new TLRPC.TL_inputReplyToEphemeralMessage();
                        tL_inputReplyToEphemeralMessage4.id = qh7.T(tL_inputReplyToMessage2.reply_to_msg_id);
                        tL_inputReplyToEphemeralMessage3 = tL_inputReplyToEphemeralMessage4;
                    }
                }
                tLMethod_ephemeral_sendMessage2.reply_to = tL_inputReplyToEphemeralMessage3;
                tLMethod_ephemeral_sendMessage2.invert_media = tL_messages_sendMedia.invert_media;
                cxcVar.a(tLMethod_ephemeral_sendMessage2);
                return false;
            }
            long m2 = im3.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, cxcVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        TLRPC.ChatFull P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, jv6 jv6Var) {
        String substring;
        String str2;
        if (str != null && jv6Var != null && !jv6Var.i() && str.startsWith("/") && str.length() >= 2) {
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
                for (int i = 0; i < jv6Var.m(); i++) {
                    TL_bots.BotInfo botInfo = (TL_bots.BotInfo) jv6Var.n(i);
                    if (lvc.t(str2, getMessagesController().b2(Long.valueOf(botInfo.user_id)))) {
                        ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            TLRPC.BotCommand botCommand = arrayList.get(i2);
                            i2++;
                            TLRPC.BotCommand botCommand2 = botCommand;
                            if (botCommand2.command.equalsIgnoreCase(substring)) {
                                if (!botCommand2.ephemeral) {
                                    return 0L;
                                }
                                return botInfo.user_id;
                            }
                        }
                        continue;
                    }
                }
                return 0L;
            }
            long j = 0;
            boolean z = false;
            for (int i3 = 0; i3 < jv6Var.m(); i3++) {
                TL_bots.BotInfo botInfo2 = (TL_bots.BotInfo) jv6Var.n(i3);
                ArrayList<TLRPC.BotCommand> arrayList2 = botInfo2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    TLRPC.BotCommand botCommand3 = arrayList2.get(i4);
                    i4++;
                    TLRPC.BotCommand botCommand4 = botCommand3;
                    if (botCommand4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = botInfo2.user_id;
                        z = botCommand4.ephemeral;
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
            jv6 jv6Var = new jv6(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) obj;
                jv6Var.k(botInfo.user_id, botInfo);
            }
            return e(str, jv6Var);
        }
        return 0L;
    }
}
