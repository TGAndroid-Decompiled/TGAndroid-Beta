package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g3c extends ai9 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final k3c f;

    public g3c(k3c k3cVar, Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        TLRPC.Chat chat;
        int i18;
        fc7 fc7Var;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = k3cVar;
        byte b = k3cVar.b;
        if (b == 0 && Utilities.b.nextInt(100) <= 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.c = context;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i27 = currentTimeMillis - 3600;
        if (b == 2) {
            if (k3cVar.L1 >= 0) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                if (k3cVar.D1 instanceof kad) {
                    tL_message.message = wi6.M0(2131753733, null);
                } else {
                    tL_message.message = wi6.M0(2131753725, null);
                }
                tL_message.date = currentTimeMillis - 3540;
                tL_message.dialog_id = 1L;
                tL_message.flags = 259;
                tL_message.id = 1;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.out = true;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                i24 = ((e) k3cVar).currentAccount;
                tL_peerUser.user_id = znc.h(i24).e();
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_message.peer_id = tL_peerUser2;
                i25 = ((e) k3cVar).currentAccount;
                tL_peerUser2.user_id = znc.h(i25).e();
                i26 = ((e) k3cVar).currentAccount;
                fc7 fc7Var2 = new fc7(i26, tL_message, true, false);
                fc7Var2.T = 1L;
                fc7Var2.S1 = false;
                arrayList.add(fc7Var2);
            }
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            if (k3cVar.L1 < 0) {
                chat = k3cVar.getMessagesController().M0(Long.valueOf(-k3cVar.L1));
            } else {
                chat = null;
            }
            if (chat != null) {
                tL_message2.message = wi6.M0(2131752424, null);
                TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                tL_message3.message = wi6.M0(2131752422, null);
                i23 = ((e) k3cVar).currentAccount;
                fc7 fc7Var3 = new fc7(i23, tL_message3, true, false);
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_message2.from_id = tL_peerChannel;
                tL_peerChannel.channel_id = chat.id;
                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                tL_message2.peer_id = tL_peerChannel2;
                tL_peerChannel2.channel_id = chat.id;
                fc7Var = fc7Var3;
            } else {
                if (k3cVar.L1 != 0) {
                    tL_message2.message = wi6.M0(2131753732, null);
                } else if (k3cVar.D1 instanceof kad) {
                    tL_message2.message = wi6.M0(2131753734, null);
                } else {
                    tL_message2.message = wi6.M0(2131753726, null);
                }
                tL_message2.from_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                tL_message2.peer_id = tL_peerUser3;
                i18 = ((e) k3cVar).currentAccount;
                tL_peerUser3.user_id = znc.h(i18).e();
                fc7Var = null;
            }
            int i28 = currentTimeMillis - 3540;
            tL_message2.date = i28;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = 265;
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            i19 = ((e) k3cVar).currentAccount;
            fc7 fc7Var4 = new fc7(i19, tL_message2, fc7Var, true, false);
            if (fc7Var != null) {
                fc7Var4.D0 = wi6.M0(2131752423, null);
            }
            fc7Var4.T = 1L;
            fc7Var4.S1 = false;
            arrayList.add(fc7Var4);
            if (k3cVar.L1 != 0 && k3cVar.s0 == null) {
                TLRPC.User Z1 = k3cVar.getMessagesController().Z1(Long.valueOf(k3cVar.L1));
                TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
                tL_message4.message = "";
                i20 = ((e) k3cVar).currentAccount;
                fc7 fc7Var5 = new fc7(i20, tL_message4, true, false);
                fc7Var5.T = 1L;
                fc7Var5.U = ac2.f;
                arrayList.add(fc7Var5);
                TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
                if (Z1 != null) {
                    tL_message5.message = wi6.a0(null, null, 2131752199, moc.k(Z1, true));
                } else {
                    tL_message5.message = wi6.M0(2131752425, null);
                }
                tL_message5.date = i28;
                tL_message5.dialog_id = 1L;
                tL_message5.flags = 265;
                tL_message5.from_id = new TLRPC.TL_peerUser();
                tL_message5.id = 1;
                tL_message5.media = new TLRPC.TL_messageMediaEmpty();
                tL_message5.out = false;
                TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
                tL_message5.peer_id = tL_peerUser4;
                i21 = ((e) k3cVar).currentAccount;
                tL_peerUser4.user_id = znc.h(i21).e();
                i22 = ((e) k3cVar).currentAccount;
                fc7 fc7Var6 = new fc7(i22, tL_message5, true, false);
                fc7Var6.T = 1L;
                fc7Var6.S1 = false;
                fc7Var6.U = ac2.b;
                arrayList.add(fc7Var6);
                return;
            }
            return;
        }
        boolean z2 = z;
        if (b == 1) {
            TLRPC.TL_message tL_message6 = new TLRPC.TL_message();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message6.media = tL_messageMediaDocument;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            TLRPC.Document document = tL_message6.media.document;
            document.mime_type = "audio/mp3";
            document.file_reference = new byte[0];
            document.id = -2147483648L;
            document.size = 2621440L;
            document.dc_id = Integer.MIN_VALUE;
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = wi6.M0(2131747915, null).concat(".mp3");
            tL_message6.media.document.attributes.add(tL_documentAttributeFilename);
            int i29 = currentTimeMillis - 3540;
            tL_message6.date = i29;
            tL_message6.dialog_id = 1L;
            tL_message6.flags = 259;
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message6.from_id = tL_peerUser5;
            tL_peerUser5.user_id = znc.h(znc.t0).e();
            tL_message6.id = 1;
            tL_message6.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message6.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            fc7 fc7Var7 = new fc7(znc.t0, tL_message6, true, false);
            boolean z3 = l21.a;
            TLRPC.TL_message tL_message7 = new TLRPC.TL_message();
            String M0 = wi6.M0(2131747918, null);
            StringBuilder sb = new StringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1) {
                sb.replace(lastIndexOf, lastIndexOf + 1, "");
                sb.replace(indexOf, indexOf + 1, "");
                TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                tL_messageEntityTextUrl.offset = indexOf;
                tL_messageEntityTextUrl.length = (lastIndexOf - indexOf) - 1;
                tL_messageEntityTextUrl.url = "https://telegram.org";
                tL_message7.entities.add(tL_messageEntityTextUrl);
            }
            tL_message7.message = sb.toString();
            tL_message7.date = currentTimeMillis - 2640;
            tL_message7.dialog_id = 1L;
            tL_message7.flags = 259;
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message7.from_id = tL_peerUser7;
            tL_peerUser7.user_id = znc.h(znc.t0).e();
            tL_message7.id = 1;
            tL_message7.media = new TLRPC.TL_messageMediaEmpty();
            tL_message7.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message7.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            fc7 fc7Var8 = new fc7(znc.t0, tL_message7, true, false);
            fc7Var8.S1 = false;
            fc7Var8.T = 1L;
            arrayList.add(fc7Var8);
            TLRPC.TL_message tL_message8 = new TLRPC.TL_message();
            tL_message8.message = wi6.M0(2131747919, null);
            tL_message8.date = i29;
            tL_message8.dialog_id = 1L;
            tL_message8.flags = 265;
            tL_message8.from_id = new TLRPC.TL_peerUser();
            tL_message8.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message8.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 16;
            tL_messageReplyHeader.reply_to_msg_id = 5;
            tL_message8.media = new TLRPC.TL_messageMediaEmpty();
            tL_message8.out = false;
            TLRPC.TL_peerUser tL_peerUser9 = new TLRPC.TL_peerUser();
            tL_message8.peer_id = tL_peerUser9;
            tL_peerUser9.user_id = znc.h(znc.t0).e();
            fc7 fc7Var9 = new fc7(znc.t0, tL_message8, true, false);
            fc7Var9.D0 = wi6.M0(2131747917, null);
            fc7Var8.D0 = "Test User";
            fc7Var9.T = 1L;
            fc7Var9.S1 = false;
            fc7Var9.C = fc7Var7;
            fc7Var8.C = fc7Var9;
            arrayList.add(fc7Var9);
            arrayList.add(fc7Var7);
            TLRPC.TL_message tL_message9 = new TLRPC.TL_message();
            tL_message9.date = currentTimeMillis - 3480;
            tL_message9.dialog_id = 1L;
            tL_message9.flags = 259;
            tL_message9.out = false;
            tL_message9.from_id = new TLRPC.TL_peerUser();
            tL_message9.id = 1;
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
            tL_message9.media = tL_messageMediaDocument2;
            tL_messageMediaDocument2.flags |= 3;
            tL_messageMediaDocument2.document = new TLRPC.TL_document();
            TLRPC.Document document2 = tL_message9.media.document;
            document2.mime_type = "audio/ogg";
            document2.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.flags = 1028;
            tL_documentAttributeAudio.duration = 3.0d;
            tL_documentAttributeAudio.voice = true;
            tL_documentAttributeAudio.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            tL_message9.media.document.attributes.add(tL_documentAttributeAudio);
            tL_message9.out = true;
            TLRPC.TL_peerUser tL_peerUser10 = new TLRPC.TL_peerUser();
            tL_message9.peer_id = tL_peerUser10;
            tL_peerUser10.user_id = 0L;
            i17 = ((e) k3cVar).currentAccount;
            fc7 fc7Var10 = new fc7(i17, tL_message9, true, false);
            fc7Var10.i0 = 1;
            fc7Var10.b0 = 0.3f;
            fc7Var10.E0 = true;
            arrayList.add(fc7Var10);
        } else if (z2) {
            TLRPC.TL_user tL_user = new TLRPC.TL_user();
            tL_user.id = 2147483647L;
            tL_user.first_name = "Me";
            TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
            tL_user2.id = 2147483646L;
            tL_user2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(tL_user);
            arrayList2.add(tL_user2);
            i13 = ((e) k3cVar).currentAccount;
            pk7.u1(i13).m4(arrayList2, true);
            TLRPC.TL_message tL_message10 = new TLRPC.TL_message();
            tL_message10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            tL_message10.date = i30;
            tL_message10.dialog_id = -1L;
            tL_message10.flags = 259;
            tL_message10.id = 2147483646;
            tL_message10.media = new TLRPC.TL_messageMediaEmpty();
            tL_message10.out = false;
            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
            tL_message10.peer_id = tL_peerChat;
            tL_peerChat.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser11 = new TLRPC.TL_peerUser();
            tL_message10.from_id = tL_peerUser11;
            tL_peerUser11.user_id = tL_user2.id;
            i14 = ((e) k3cVar).currentAccount;
            arrayList.add(new fc7(i14, tL_message10, true, false));
            TLRPC.TL_message tL_message11 = new TLRPC.TL_message();
            tL_message11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            tL_message11.date = i30;
            tL_message11.dialog_id = -1L;
            tL_message11.flags = 259;
            tL_message11.id = 1;
            tL_message11.media = new TLRPC.TL_messageMediaEmpty();
            tL_message11.out = false;
            TLRPC.TL_peerChat tL_peerChat2 = new TLRPC.TL_peerChat();
            tL_message11.peer_id = tL_peerChat2;
            tL_peerChat2.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser12 = new TLRPC.TL_peerUser();
            tL_message11.from_id = tL_peerUser12;
            tL_peerUser12.user_id = tL_user2.id;
            i15 = ((e) k3cVar).currentAccount;
            arrayList.add(new fc7(i15, tL_message11, true, false));
            TLRPC.TL_message tL_message12 = new TLRPC.TL_message();
            tL_message12.message = "Is source code for Android coming anytime soon?";
            tL_message12.date = currentTimeMillis - 3000;
            tL_message12.dialog_id = -1L;
            tL_message12.flags = 259;
            tL_message12.id = 1;
            tL_message12.media = new TLRPC.TL_messageMediaEmpty();
            tL_message12.out = false;
            TLRPC.TL_peerChat tL_peerChat3 = new TLRPC.TL_peerChat();
            tL_message12.peer_id = tL_peerChat3;
            tL_peerChat3.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser13 = new TLRPC.TL_peerUser();
            tL_message12.from_id = tL_peerUser13;
            tL_peerUser13.user_id = tL_user.id;
            i16 = ((e) k3cVar).currentAccount;
            arrayList.add(new fc7(i16, tL_message12, true, false));
        } else {
            TLRPC.TL_message tL_message13 = new TLRPC.TL_message();
            tL_message13.message = wi6.M0(2131743632, null);
            int i31 = currentTimeMillis - 3540;
            tL_message13.date = i31;
            tL_message13.dialog_id = 1L;
            tL_message13.flags = 259;
            TLRPC.TL_peerUser tL_peerUser14 = new TLRPC.TL_peerUser();
            tL_message13.from_id = tL_peerUser14;
            i = ((e) k3cVar).currentAccount;
            tL_peerUser14.user_id = znc.h(i).e();
            tL_message13.id = 1;
            tL_message13.media = new TLRPC.TL_messageMediaEmpty();
            tL_message13.out = true;
            TLRPC.TL_peerUser tL_peerUser15 = new TLRPC.TL_peerUser();
            tL_message13.peer_id = tL_peerUser15;
            tL_peerUser15.user_id = 0L;
            i2 = ((e) k3cVar).currentAccount;
            fc7 fc7Var11 = new fc7(i2, tL_message13, true, false);
            TLRPC.TL_message tL_message14 = new TLRPC.TL_message();
            tL_message14.message = wi6.M0(2131743631, null);
            tL_message14.date = currentTimeMillis - 2640;
            tL_message14.dialog_id = 1L;
            tL_message14.flags = 259;
            TLRPC.TL_peerUser tL_peerUser16 = new TLRPC.TL_peerUser();
            tL_message14.from_id = tL_peerUser16;
            i3 = ((e) k3cVar).currentAccount;
            tL_peerUser16.user_id = znc.h(i3).e();
            tL_message14.id = 1;
            tL_message14.media = new TLRPC.TL_messageMediaEmpty();
            tL_message14.out = true;
            TLRPC.TL_peerUser tL_peerUser17 = new TLRPC.TL_peerUser();
            tL_message14.peer_id = tL_peerUser17;
            tL_peerUser17.user_id = 0L;
            i4 = ((e) k3cVar).currentAccount;
            arrayList.add(new fc7(i4, tL_message14, true, false));
            TLRPC.TL_message tL_message15 = new TLRPC.TL_message();
            tL_message15.date = currentTimeMillis - 3470;
            tL_message15.dialog_id = 1L;
            tL_message15.flags = 259;
            tL_message15.from_id = new TLRPC.TL_peerUser();
            tL_message15.id = 5;
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument3 = new TLRPC.TL_messageMediaDocument();
            tL_message15.media = tL_messageMediaDocument3;
            tL_messageMediaDocument3.flags |= 3;
            tL_messageMediaDocument3.document = new TLRPC.TL_document();
            TLRPC.Document document3 = tL_message15.media.document;
            document3.mime_type = "audio/mp4";
            document3.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio2.duration = 243.0d;
            tL_documentAttributeAudio2.performer = wi6.M0(2131743627, null);
            tL_documentAttributeAudio2.title = wi6.M0(2131743626, null);
            tL_message15.media.document.attributes.add(tL_documentAttributeAudio2);
            tL_message15.out = false;
            TLRPC.TL_peerUser tL_peerUser18 = new TLRPC.TL_peerUser();
            tL_message15.peer_id = tL_peerUser18;
            i5 = ((e) k3cVar).currentAccount;
            tL_peerUser18.user_id = znc.h(i5).e();
            i6 = ((e) k3cVar).currentAccount;
            arrayList.add(new fc7(i6, tL_message15, true, false));
            TLRPC.TL_message tL_message16 = new TLRPC.TL_message();
            tL_message16.message = wi6.M0(2131743630, null);
            tL_message16.date = i31;
            tL_message16.dialog_id = 1L;
            tL_message16.flags = 265;
            tL_message16.from_id = new TLRPC.TL_peerUser();
            tL_message16.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message16.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message16.media = new TLRPC.TL_messageMediaEmpty();
            tL_message16.out = false;
            TLRPC.TL_peerUser tL_peerUser19 = new TLRPC.TL_peerUser();
            tL_message16.peer_id = tL_peerUser19;
            i7 = ((e) k3cVar).currentAccount;
            tL_peerUser19.user_id = znc.h(i7).e();
            i8 = ((e) k3cVar).currentAccount;
            fc7 fc7Var12 = new fc7(i8, tL_message16, true, false);
            fc7Var12.D0 = wi6.M0(2131743629, null);
            fc7Var12.C = fc7Var11;
            arrayList.add(fc7Var12);
            TLRPC.TL_message tL_message17 = new TLRPC.TL_message();
            tL_message17.date = currentTimeMillis - 3480;
            tL_message17.dialog_id = 1L;
            tL_message17.flags = 259;
            TLRPC.TL_peerUser tL_peerUser20 = new TLRPC.TL_peerUser();
            tL_message17.from_id = tL_peerUser20;
            i9 = ((e) k3cVar).currentAccount;
            tL_peerUser20.user_id = znc.h(i9).e();
            tL_message17.id = 1;
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument4 = new TLRPC.TL_messageMediaDocument();
            tL_message17.media = tL_messageMediaDocument4;
            tL_messageMediaDocument4.flags |= 3;
            tL_messageMediaDocument4.document = new TLRPC.TL_document();
            TLRPC.Document document4 = tL_message17.media.document;
            document4.mime_type = "audio/ogg";
            document4.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio3 = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio3.flags = 1028;
            tL_documentAttributeAudio3.duration = 3.0d;
            tL_documentAttributeAudio3.voice = true;
            tL_documentAttributeAudio3.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            tL_message17.media.document.attributes.add(tL_documentAttributeAudio3);
            tL_message17.out = true;
            TLRPC.TL_peerUser tL_peerUser21 = new TLRPC.TL_peerUser();
            tL_message17.peer_id = tL_peerUser21;
            tL_peerUser21.user_id = 0L;
            i10 = ((e) k3cVar).currentAccount;
            fc7 fc7Var13 = new fc7(i10, tL_message17, true, false);
            fc7Var13.i0 = 1;
            fc7Var13.b0 = 0.3f;
            fc7Var13.E0 = true;
            arrayList.add(fc7Var13);
            arrayList.add(fc7Var11);
            TLRPC.TL_message tL_message18 = new TLRPC.TL_message();
            tL_message18.date = currentTimeMillis - 3590;
            tL_message18.dialog_id = 1L;
            tL_message18.flags = 257;
            tL_message18.from_id = new TLRPC.TL_peerUser();
            tL_message18.id = 1;
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
            tL_message18.media = tL_messageMediaPhoto;
            tL_messageMediaPhoto.flags |= 3;
            tL_messageMediaPhoto.photo = new TLRPC.TL_photo();
            TLRPC.Photo photo = tL_message18.media.photo;
            photo.file_reference = new byte[0];
            photo.has_stickers = false;
            photo.id = 1L;
            photo.access_hash = 0L;
            photo.date = i27;
            TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
            tL_photoSize.size = 0;
            tL_photoSize.w = 500;
            tL_photoSize.h = 302;
            tL_photoSize.type = "s";
            tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
            tL_message18.media.photo.sizes.add(tL_photoSize);
            tL_message18.message = wi6.M0(2131743628, null);
            tL_message18.out = false;
            TLRPC.TL_peerUser tL_peerUser22 = new TLRPC.TL_peerUser();
            tL_message18.peer_id = tL_peerUser22;
            i11 = ((e) k3cVar).currentAccount;
            tL_peerUser22.user_id = znc.h(i11).e();
            i12 = ((e) k3cVar).currentAccount;
            fc7 fc7Var14 = new fc7(i12, tL_message18, true, false);
            fc7Var14.E0 = true;
            arrayList.add(fc7Var14);
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final boolean E() {
        k3c k3cVar = this.f;
        byte b = k3cVar.b;
        if (k3cVar.B0 == null || b != 1 || k3cVar.n != 3 || k3cVar.w.g == 0) {
            if (k3cVar.A0 != null) {
                if (b != 2 && (b != 1 || k3cVar.n != 2)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int b() {
        int size = this.d.size();
        if (E()) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (E()) {
            if (i == 0) {
                if (this.f.n == 3) {
                    ac2 ac2Var = ac2.a;
                    return 11;
                }
                ac2 ac2Var2 = ac2.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return ac2.c((fc7) arrayList.get(i)).ordinal();
            }
        }
        ac2 ac2Var3 = ac2.a;
        return 11;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        ac2 ac2Var = ac2.M[cj9Var.f];
        if (ac2Var != ac2.w && ac2Var != ac2.x) {
            if (E()) {
                i--;
            }
            ArrayList arrayList = this.d;
            fc7 fc7Var = (fc7) arrayList.get(i);
            View view = cj9Var.a;
            boolean z4 = view instanceof yd2;
            k3c k3cVar = this.f;
            if (z4) {
                yd2 yd2Var = (yd2) view;
                boolean z5 = false;
                yd2Var.i6 = false;
                int i2 = i - 1;
                int d = d(i2);
                int i3 = i + 1;
                int d2 = d(i3);
                if (!(fc7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == cj9Var.f) {
                    fc7 fc7Var2 = (fc7) arrayList.get(i2);
                    if (fc7Var2.Y3() == fc7Var.Y3() && Math.abs(fc7Var2.k.date - fc7Var.k.date) <= 300) {
                        z = true;
                        if (d2 != cj9Var.f && i3 < arrayList.size()) {
                            fc7 fc7Var3 = (fc7) arrayList.get(i3);
                            if (!(fc7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && fc7Var3.Y3() == fc7Var.Y3() && Math.abs(fc7Var3.k.date - fc7Var.k.date) <= 300) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z2 = z3;
                        } else {
                            z2 = false;
                        }
                        if (!this.e || k3cVar.L1 < 0) {
                            z5 = true;
                        }
                        yd2Var.i6 = z5;
                        yd2Var.setFullyDraw(true);
                        yd2Var.K3(fc7Var, null, z, z2, false);
                    }
                }
                z = false;
                if (d2 != cj9Var.f) {
                }
                z2 = false;
                if (!this.e) {
                }
                z5 = true;
                yd2Var.i6 = z5;
                yd2Var.setFullyDraw(true);
                yd2Var.K3(fc7Var, null, z, z2, false);
            } else if (view instanceof im1) {
                im1 im1Var = (im1) view;
                im1Var.setMessageObject(fc7Var);
                im1Var.setAlpha(1.0f);
                k3cVar.Y0();
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        y19 y19Var;
        yd2 yd2Var;
        int i2;
        ac2 ac2Var = ac2.M[i];
        ac2 ac2Var2 = ac2.a;
        k3c k3cVar = this.f;
        if (ac2Var == ac2Var2) {
            i2 = ((e) k3cVar).currentAccount;
            yd2 yd2Var2 = new yd2(this.c, i2, false, null, new zd(this, (byte) 4));
            yd2Var2.setDelegate(new llf((byte) 27));
            yd2Var = yd2Var2;
        } else {
            boolean b = ac2Var.b();
            Context context = this.c;
            if (b) {
                im1 B = im1.B(context, ac2Var, false, k3cVar.a);
                B.setDelegate(new rof((byte) 27));
                yd2Var = B;
            } else {
                if (ac2Var == ac2.w) {
                    if (k3cVar.A0.getParent() != null) {
                        ((ViewGroup) k3cVar.A0.getParent()).removeView(k3cVar.A0);
                    }
                    y19Var = new y19(context, (byte) 14);
                    y19Var.addView(k3cVar.A0, o6f.e(-1, 76, 17));
                } else if (ac2Var == ac2.f) {
                    yd2Var = new i82(k3cVar.getParentActivity(), (byte) 28);
                } else {
                    if (k3cVar.B0.getParent() != null) {
                        ((ViewGroup) k3cVar.B0.getParent()).removeView(k3cVar.B0);
                    }
                    y19Var = new y19(context, (byte) 15);
                    y19Var.addView(k3cVar.B0, o6f.e(-1, 76, 17));
                }
                yd2Var = y19Var;
            }
        }
        return j47.h(yd2Var, yd2Var, -1, -2);
    }
}
