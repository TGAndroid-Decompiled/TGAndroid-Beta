package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class loe extends bh9 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final ooe f;

    public loe(ooe ooeVar, Context context) {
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
        bxb bxbVar;
        int i18;
        dc7 dc7Var;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = ooeVar;
        byte b = ooeVar.b;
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
            if (ooeVar.O1 >= 0) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                if (ooeVar.G1 instanceof mxf) {
                    tL_message.message = fj6.M0(2131753701, null);
                } else {
                    tL_message.message = fj6.M0(2131753693, null);
                }
                tL_message.date = currentTimeMillis - 3540;
                tL_message.dialog_id = 1L;
                tL_message.flags = 259;
                tL_message.id = 1;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.out = true;
                ?? tLObject = new TLObject();
                tL_message.from_id = tLObject;
                i24 = ((e) ooeVar).currentAccount;
                tLObject.user_id = t9f.h(i24).e();
                ?? tLObject2 = new TLObject();
                tL_message.peer_id = tLObject2;
                i25 = ((e) ooeVar).currentAccount;
                tLObject2.user_id = t9f.h(i25).e();
                i26 = ((e) ooeVar).currentAccount;
                dc7 dc7Var2 = new dc7(i26, tL_message, true, false);
                dc7Var2.T = 1L;
                dc7Var2.S1 = false;
                arrayList.add(dc7Var2);
            }
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            if (ooeVar.O1 < 0) {
                bxbVar = ooeVar.getMessagesController().O0(Long.valueOf(-ooeVar.O1));
            } else {
                bxbVar = null;
            }
            if (bxbVar != null) {
                tL_message2.message = fj6.M0(2131752392, null);
                TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                tL_message3.message = fj6.M0(2131752390, null);
                i23 = ((e) ooeVar).currentAccount;
                dc7 dc7Var3 = new dc7(i23, tL_message3, true, false);
                ?? tLObject3 = new TLObject();
                tL_message2.from_id = tLObject3;
                tLObject3.channel_id = bxbVar.id;
                ?? tLObject4 = new TLObject();
                tL_message2.peer_id = tLObject4;
                tLObject4.channel_id = bxbVar.id;
                dc7Var = dc7Var3;
            } else {
                if (ooeVar.O1 != 0) {
                    tL_message2.message = fj6.M0(2131753700, null);
                } else if (ooeVar.G1 instanceof mxf) {
                    tL_message2.message = fj6.M0(2131753702, null);
                } else {
                    tL_message2.message = fj6.M0(2131753694, null);
                }
                tL_message2.from_id = new TLObject();
                ?? tLObject5 = new TLObject();
                tL_message2.peer_id = tLObject5;
                i18 = ((e) ooeVar).currentAccount;
                tLObject5.user_id = t9f.h(i18).e();
                dc7Var = null;
            }
            int i28 = currentTimeMillis - 3540;
            tL_message2.date = i28;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = 265;
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            i19 = ((e) ooeVar).currentAccount;
            dc7 dc7Var4 = new dc7(i19, tL_message2, dc7Var, true, false);
            if (dc7Var != null) {
                dc7Var4.D0 = fj6.M0(2131752391, null);
            }
            dc7Var4.T = 1L;
            dc7Var4.S1 = false;
            arrayList.add(dc7Var4);
            if (ooeVar.O1 != 0 && ooeVar.v0 == null) {
                k2d b2 = ooeVar.getMessagesController().b2(Long.valueOf(ooeVar.O1));
                TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
                tL_message4.message = "";
                i20 = ((e) ooeVar).currentAccount;
                dc7 dc7Var5 = new dc7(i20, tL_message4, true, false);
                dc7Var5.T = 1L;
                dc7Var5.U = vb2.f;
                arrayList.add(dc7Var5);
                TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
                if (b2 != null) {
                    tL_message5.message = fj6.a0(null, null, 2131752167, faf.k(b2, true));
                } else {
                    tL_message5.message = fj6.M0(2131752393, null);
                }
                tL_message5.date = i28;
                tL_message5.dialog_id = 1L;
                tL_message5.flags = 265;
                tL_message5.from_id = new TLObject();
                tL_message5.id = 1;
                tL_message5.media = new TLRPC.TL_messageMediaEmpty();
                tL_message5.out = false;
                ?? tLObject6 = new TLObject();
                tL_message5.peer_id = tLObject6;
                i21 = ((e) ooeVar).currentAccount;
                tLObject6.user_id = t9f.h(i21).e();
                i22 = ((e) ooeVar).currentAccount;
                dc7 dc7Var6 = new dc7(i22, tL_message5, true, false);
                dc7Var6.T = 1L;
                dc7Var6.S1 = false;
                dc7Var6.U = vb2.b;
                arrayList.add(dc7Var6);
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
            ?? tLObject7 = new TLObject();
            tLObject7.file_name = fj6.M0(2131747854, null).concat(".mp3");
            tL_message6.media.document.attributes.add(tLObject7);
            int i29 = currentTimeMillis - 3540;
            tL_message6.date = i29;
            tL_message6.dialog_id = 1L;
            tL_message6.flags = 259;
            ?? tLObject8 = new TLObject();
            tL_message6.from_id = tLObject8;
            tLObject8.user_id = t9f.h(t9f.w0).e();
            tL_message6.id = 1;
            tL_message6.out = true;
            ?? tLObject9 = new TLObject();
            tL_message6.peer_id = tLObject9;
            tLObject9.user_id = 0L;
            dc7 dc7Var7 = new dc7(t9f.w0, tL_message6, true, false);
            boolean z3 = z21.a;
            TLRPC.TL_message tL_message7 = new TLRPC.TL_message();
            String M0 = fj6.M0(2131747857, null);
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
            ?? tLObject10 = new TLObject();
            tL_message7.from_id = tLObject10;
            tLObject10.user_id = t9f.h(t9f.w0).e();
            tL_message7.id = 1;
            tL_message7.media = new TLRPC.TL_messageMediaEmpty();
            tL_message7.out = true;
            ?? tLObject11 = new TLObject();
            tL_message7.peer_id = tLObject11;
            tLObject11.user_id = 0L;
            dc7 dc7Var8 = new dc7(t9f.w0, tL_message7, true, false);
            dc7Var8.S1 = false;
            dc7Var8.T = 1L;
            arrayList.add(dc7Var8);
            TLRPC.TL_message tL_message8 = new TLRPC.TL_message();
            tL_message8.message = fj6.M0(2131747858, null);
            tL_message8.date = i29;
            tL_message8.dialog_id = 1L;
            tL_message8.flags = 265;
            tL_message8.from_id = new TLObject();
            tL_message8.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message8.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 16;
            tL_messageReplyHeader.reply_to_msg_id = 5;
            tL_message8.media = new TLRPC.TL_messageMediaEmpty();
            tL_message8.out = false;
            ?? tLObject12 = new TLObject();
            tL_message8.peer_id = tLObject12;
            tLObject12.user_id = t9f.h(t9f.w0).e();
            dc7 dc7Var9 = new dc7(t9f.w0, tL_message8, true, false);
            dc7Var9.D0 = fj6.M0(2131747856, null);
            dc7Var8.D0 = "Test User";
            dc7Var9.T = 1L;
            dc7Var9.S1 = false;
            dc7Var9.C = dc7Var7;
            dc7Var8.C = dc7Var9;
            arrayList.add(dc7Var9);
            arrayList.add(dc7Var7);
            TLRPC.TL_message tL_message9 = new TLRPC.TL_message();
            tL_message9.date = currentTimeMillis - 3480;
            tL_message9.dialog_id = 1L;
            tL_message9.flags = 259;
            tL_message9.out = false;
            tL_message9.from_id = new TLObject();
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
            ?? tLObject13 = new TLObject();
            tL_message9.peer_id = tLObject13;
            tLObject13.user_id = 0L;
            i17 = ((e) ooeVar).currentAccount;
            dc7 dc7Var10 = new dc7(i17, tL_message9, true, false);
            dc7Var10.i0 = 1;
            dc7Var10.b0 = 0.3f;
            dc7Var10.E0 = true;
            arrayList.add(dc7Var10);
        } else if (z2) {
            k2d k2dVar = new k2d();
            k2dVar.id = 2147483647L;
            k2dVar.first_name = "Me";
            k2d k2dVar2 = new k2d();
            k2dVar2.id = 2147483646L;
            k2dVar2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(k2dVar);
            arrayList2.add(k2dVar2);
            i13 = ((e) ooeVar).currentAccount;
            mk7.w1(i13).o4(arrayList2, true);
            TLRPC.TL_message tL_message10 = new TLRPC.TL_message();
            tL_message10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            tL_message10.date = i30;
            tL_message10.dialog_id = -1L;
            tL_message10.flags = 259;
            tL_message10.id = 2147483646;
            tL_message10.media = new TLRPC.TL_messageMediaEmpty();
            tL_message10.out = false;
            ?? tLObject14 = new TLObject();
            tL_message10.peer_id = tLObject14;
            tLObject14.chat_id = 1L;
            ?? tLObject15 = new TLObject();
            tL_message10.from_id = tLObject15;
            tLObject15.user_id = k2dVar2.id;
            i14 = ((e) ooeVar).currentAccount;
            arrayList.add(new dc7(i14, tL_message10, true, false));
            TLRPC.TL_message tL_message11 = new TLRPC.TL_message();
            tL_message11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            tL_message11.date = i30;
            tL_message11.dialog_id = -1L;
            tL_message11.flags = 259;
            tL_message11.id = 1;
            tL_message11.media = new TLRPC.TL_messageMediaEmpty();
            tL_message11.out = false;
            ?? tLObject16 = new TLObject();
            tL_message11.peer_id = tLObject16;
            tLObject16.chat_id = 1L;
            ?? tLObject17 = new TLObject();
            tL_message11.from_id = tLObject17;
            tLObject17.user_id = k2dVar2.id;
            i15 = ((e) ooeVar).currentAccount;
            arrayList.add(new dc7(i15, tL_message11, true, false));
            TLRPC.TL_message tL_message12 = new TLRPC.TL_message();
            tL_message12.message = "Is source code for Android coming anytime soon?";
            tL_message12.date = currentTimeMillis - 3000;
            tL_message12.dialog_id = -1L;
            tL_message12.flags = 259;
            tL_message12.id = 1;
            tL_message12.media = new TLRPC.TL_messageMediaEmpty();
            tL_message12.out = false;
            ?? tLObject18 = new TLObject();
            tL_message12.peer_id = tLObject18;
            tLObject18.chat_id = 1L;
            ?? tLObject19 = new TLObject();
            tL_message12.from_id = tLObject19;
            tLObject19.user_id = k2dVar.id;
            i16 = ((e) ooeVar).currentAccount;
            arrayList.add(new dc7(i16, tL_message12, true, false));
        } else {
            TLRPC.TL_message tL_message13 = new TLRPC.TL_message();
            tL_message13.message = fj6.M0(2131743570, null);
            int i31 = currentTimeMillis - 3540;
            tL_message13.date = i31;
            tL_message13.dialog_id = 1L;
            tL_message13.flags = 259;
            ?? tLObject20 = new TLObject();
            tL_message13.from_id = tLObject20;
            i = ((e) ooeVar).currentAccount;
            tLObject20.user_id = t9f.h(i).e();
            tL_message13.id = 1;
            tL_message13.media = new TLRPC.TL_messageMediaEmpty();
            tL_message13.out = true;
            ?? tLObject21 = new TLObject();
            tL_message13.peer_id = tLObject21;
            tLObject21.user_id = 0L;
            i2 = ((e) ooeVar).currentAccount;
            dc7 dc7Var11 = new dc7(i2, tL_message13, true, false);
            TLRPC.TL_message tL_message14 = new TLRPC.TL_message();
            tL_message14.message = fj6.M0(2131743569, null);
            tL_message14.date = currentTimeMillis - 2640;
            tL_message14.dialog_id = 1L;
            tL_message14.flags = 259;
            ?? tLObject22 = new TLObject();
            tL_message14.from_id = tLObject22;
            i3 = ((e) ooeVar).currentAccount;
            tLObject22.user_id = t9f.h(i3).e();
            tL_message14.id = 1;
            tL_message14.media = new TLRPC.TL_messageMediaEmpty();
            tL_message14.out = true;
            ?? tLObject23 = new TLObject();
            tL_message14.peer_id = tLObject23;
            tLObject23.user_id = 0L;
            i4 = ((e) ooeVar).currentAccount;
            arrayList.add(new dc7(i4, tL_message14, true, false));
            TLRPC.TL_message tL_message15 = new TLRPC.TL_message();
            tL_message15.date = currentTimeMillis - 3470;
            tL_message15.dialog_id = 1L;
            tL_message15.flags = 259;
            tL_message15.from_id = new TLObject();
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
            tL_documentAttributeAudio2.performer = fj6.M0(2131743565, null);
            tL_documentAttributeAudio2.title = fj6.M0(2131743564, null);
            tL_message15.media.document.attributes.add(tL_documentAttributeAudio2);
            tL_message15.out = false;
            ?? tLObject24 = new TLObject();
            tL_message15.peer_id = tLObject24;
            i5 = ((e) ooeVar).currentAccount;
            tLObject24.user_id = t9f.h(i5).e();
            i6 = ((e) ooeVar).currentAccount;
            arrayList.add(new dc7(i6, tL_message15, true, false));
            TLRPC.TL_message tL_message16 = new TLRPC.TL_message();
            tL_message16.message = fj6.M0(2131743568, null);
            tL_message16.date = i31;
            tL_message16.dialog_id = 1L;
            tL_message16.flags = 265;
            tL_message16.from_id = new TLObject();
            tL_message16.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
            tL_message16.reply_to = tL_messageReplyHeader2;
            tL_messageReplyHeader2.flags |= 16;
            tL_messageReplyHeader2.reply_to_msg_id = 5;
            tL_message16.media = new TLRPC.TL_messageMediaEmpty();
            tL_message16.out = false;
            ?? tLObject25 = new TLObject();
            tL_message16.peer_id = tLObject25;
            i7 = ((e) ooeVar).currentAccount;
            tLObject25.user_id = t9f.h(i7).e();
            i8 = ((e) ooeVar).currentAccount;
            dc7 dc7Var12 = new dc7(i8, tL_message16, true, false);
            dc7Var12.D0 = fj6.M0(2131743567, null);
            dc7Var12.C = dc7Var11;
            arrayList.add(dc7Var12);
            TLRPC.TL_message tL_message17 = new TLRPC.TL_message();
            tL_message17.date = currentTimeMillis - 3480;
            tL_message17.dialog_id = 1L;
            tL_message17.flags = 259;
            ?? tLObject26 = new TLObject();
            tL_message17.from_id = tLObject26;
            i9 = ((e) ooeVar).currentAccount;
            tLObject26.user_id = t9f.h(i9).e();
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
            ?? tLObject27 = new TLObject();
            tL_message17.peer_id = tLObject27;
            tLObject27.user_id = 0L;
            i10 = ((e) ooeVar).currentAccount;
            dc7 dc7Var13 = new dc7(i10, tL_message17, true, false);
            dc7Var13.i0 = 1;
            dc7Var13.b0 = 0.3f;
            dc7Var13.E0 = true;
            arrayList.add(dc7Var13);
            arrayList.add(dc7Var11);
            TLRPC.TL_message tL_message18 = new TLRPC.TL_message();
            tL_message18.date = currentTimeMillis - 3590;
            tL_message18.dialog_id = 1L;
            tL_message18.flags = 257;
            tL_message18.from_id = new TLObject();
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
            tL_message18.message = fj6.M0(2131743566, null);
            tL_message18.out = false;
            ?? tLObject28 = new TLObject();
            tL_message18.peer_id = tLObject28;
            i11 = ((e) ooeVar).currentAccount;
            tLObject28.user_id = t9f.h(i11).e();
            i12 = ((e) ooeVar).currentAccount;
            dc7 dc7Var14 = new dc7(i12, tL_message18, true, false);
            dc7Var14.E0 = true;
            arrayList.add(dc7Var14);
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final boolean E() {
        ooe ooeVar = this.f;
        byte b = ooeVar.b;
        if (ooeVar.E0 == null || b != 1 || ooeVar.n != 3 || ooeVar.w.g == 0) {
            if (ooeVar.D0 != null) {
                if (b != 2 && (b != 1 || ooeVar.n != 2)) {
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
                    vb2 vb2Var = vb2.a;
                    return 11;
                }
                vb2 vb2Var2 = vb2.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return vb2.c((dc7) arrayList.get(i)).ordinal();
            }
        }
        vb2 vb2Var3 = vb2.a;
        return 11;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        vb2 vb2Var = vb2.P[ci9Var.f];
        if (vb2Var != vb2.w && vb2Var != vb2.x) {
            if (E()) {
                i--;
            }
            ArrayList arrayList = this.d;
            dc7 dc7Var = (dc7) arrayList.get(i);
            View view = ci9Var.a;
            boolean z4 = view instanceof pd2;
            ooe ooeVar = this.f;
            if (z4) {
                pd2 pd2Var = (pd2) view;
                boolean z5 = false;
                pd2Var.l6 = false;
                int i2 = i - 1;
                int d = d(i2);
                int i3 = i + 1;
                int d2 = d(i3);
                if (!(dc7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == ci9Var.f) {
                    dc7 dc7Var2 = (dc7) arrayList.get(i2);
                    if (dc7Var2.c4() == dc7Var.c4() && Math.abs(dc7Var2.k.date - dc7Var.k.date) <= 300) {
                        z = true;
                        if (d2 != ci9Var.f && i3 < arrayList.size()) {
                            dc7 dc7Var3 = (dc7) arrayList.get(i3);
                            if (!(dc7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && dc7Var3.c4() == dc7Var.c4() && Math.abs(dc7Var3.k.date - dc7Var.k.date) <= 300) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z2 = z3;
                        } else {
                            z2 = false;
                        }
                        if (!this.e || ooeVar.O1 < 0) {
                            z5 = true;
                        }
                        pd2Var.l6 = z5;
                        pd2Var.setFullyDraw(true);
                        pd2Var.O3(dc7Var, null, z, z2, false);
                    }
                }
                z = false;
                if (d2 != ci9Var.f) {
                }
                z2 = false;
                if (!this.e) {
                }
                z5 = true;
                pd2Var.l6 = z5;
                pd2Var.setFullyDraw(true);
                pd2Var.O3(dc7Var, null, z, z2, false);
            } else if (view instanceof pm1) {
                pm1 pm1Var = (pm1) view;
                pm1Var.setMessageObject(dc7Var);
                pm1Var.setAlpha(1.0f);
                ooeVar.f1();
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        sn8 sn8Var;
        pd2 pd2Var;
        int i2;
        vb2 vb2Var = vb2.P[i];
        vb2 vb2Var2 = vb2.a;
        ooe ooeVar = this.f;
        if (vb2Var == vb2Var2) {
            i2 = ((e) ooeVar).currentAccount;
            pd2 pd2Var2 = new pd2(this.c, i2, false, null, new ve(this, (byte) 4));
            pd2Var2.setDelegate(new yji((byte) 28));
            pd2Var = pd2Var2;
        } else {
            boolean b = vb2Var.b();
            Context context = this.c;
            if (b) {
                pm1 z = pm1.z(context, vb2Var, false, ooeVar.a);
                z.setDelegate(new wki((byte) 28));
                pd2Var = z;
            } else {
                if (vb2Var == vb2.w) {
                    if (ooeVar.D0.getParent() != null) {
                        ((ViewGroup) ooeVar.D0.getParent()).removeView(ooeVar.D0);
                    }
                    sn8Var = new sn8(context, (byte) 20);
                    sn8Var.addView(ooeVar.D0, euh.e(-1, 76, 17));
                } else if (vb2Var == vb2.f) {
                    pd2Var = new h82(ooeVar.getParentActivity(), (byte) 29);
                } else {
                    if (ooeVar.E0.getParent() != null) {
                        ((ViewGroup) ooeVar.E0.getParent()).removeView(ooeVar.E0);
                    }
                    sn8Var = new sn8(context, (byte) 21);
                    sn8Var.addView(ooeVar.E0, euh.e(-1, 76, 17));
                }
                pd2Var = sn8Var;
            }
        }
        return zt6.i(pd2Var, pd2Var, -1, -2);
    }
}
