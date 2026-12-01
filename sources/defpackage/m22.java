package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class m22 implements ohc {
    public final byte a;
    public final t22 b;
    public final fg7 c;
    public final int d;

    public m22(t22 t22Var, fg7 fg7Var, int i, byte b) {
        this.a = b;
        this.b = t22Var;
        this.c = fg7Var;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        fg7 fg7Var = this.c;
        t22 t22Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                t22Var.p0 = -1;
                t22Var.y0 = false;
                if (messages_botresults != null) {
                    fg7Var.j4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList = messages_botresults.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList.get(i2);
                        i2++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = t22Var.x0;
                                t22Var.x0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = dgc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                ?? obj3 = new Object();
                                z77 z77Var = new z77(i, tL_message, false, true);
                                obj3.e = z77Var;
                                TLRPC.Document F0 = z77Var.F0();
                                if (F0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < F0.attributes.size()) {
                                            if (F0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                                tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) F0.attributes.get(i4);
                                            } else {
                                                i4++;
                                            }
                                        } else {
                                            tL_documentAttributeAudio = null;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        obj3.a = tL_documentAttributeAudio.performer;
                                        obj3.b = tL_documentAttributeAudio.title;
                                        obj3.c = (int) tL_documentAttributeAudio.duration;
                                        t22Var.b0.add(obj3);
                                    }
                                }
                            }
                        }
                    }
                    t22Var.w0 = messages_botresults.next_offset;
                    t22Var.s0 = !TextUtils.isEmpty(str);
                    t22Var.g0();
                    return;
                }
                return;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList2 = t22Var.a0;
                t22Var.j0 = -1;
                t22Var.l0 = false;
                if (messages_messages != null) {
                    fg7Var.j4(messages_messages.users, false);
                    fg7Var.c4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        ?? obj4 = new Object();
                        z77 z77Var2 = new z77(i, message, false, true);
                        obj4.e = z77Var2;
                        TLRPC.Document F02 = z77Var2.F0();
                        if (F02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < F02.attributes.size()) {
                                    if (F02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                        tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) F02.attributes.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    tL_documentAttributeAudio2 = null;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                obj4.a = tL_documentAttributeAudio2.performer;
                                obj4.b = tL_documentAttributeAudio2.title;
                                obj4.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(obj4);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    t22Var.n0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    t22Var.o0 = z;
                    t22Var.g0();
                    return;
                }
                return;
        }
    }
}
