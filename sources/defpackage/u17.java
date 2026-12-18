package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class u17 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public u17(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        l47 l47Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize y;
        boolean z2;
        final boolean z3;
        int i;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        long j = this.b;
        int i2 = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                l47 l47Var2 = (l47) obj6;
                lbc lbcVar = (lbc) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                cu6 cu6Var = (cu6) obj2;
                Runnable runnable2 = (Runnable) obj;
                lbc.a((kbc) obj5);
                kbc d = lbc.d(lbcVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = l47Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (next) {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, l47Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) cu6Var.f(longValue);
                                cu6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    ug7 ug7Var = new ug7(l47Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(ug7Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        ug7 ug7Var2 = (ug7) arrayList3.get(i3);
                                        ug7Var2.C = ug7Var;
                                        ug7Var2.m();
                                        ug7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = ug7Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = ug7Var.M1();
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                z = r6;
                                runnable = runnable2;
                            }
                            runnable2 = runnable;
                            r6 = z;
                        } else {
                            int i4 = r6;
                            Runnable runnable3 = runnable2;
                            queryFinalized.dispose();
                            if (cu6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < cu6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) cu6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((ug7) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            l47Var = l47Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            l47Var = l47Var2;
                                        }
                                        i6++;
                                        l47Var2 = l47Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            lbc.a(d);
                            cm.f3(new jm7(l47Var2, lbc.d(lbcVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TL_phone.getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                r46 r46Var = (r46) obj6;
                ((ee) obj5).b(400L);
                r46.B0((Context) obj4, r46Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, r46Var.K0);
                return;
            case 3:
                zw1 zw1Var = (zw1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User X1 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = kj4.x(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize x2 = kj4.x(arrayList5, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        y = null;
                    } else {
                        y = kj4.y(1000, tL_photos_photo.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x != null && fileLocationArr[0] != null) {
                        kj4.H(zw1Var.getCurrentAccount());
                        File L = kj4.L(x, null, true, true);
                        kj4.H(zw1Var.getCurrentAccount());
                        kj4.L(fileLocationArr[0], null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String h = cyb.h(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                        z2 = true;
                        py5.z().P(h, h2, qy5.m(zw1Var.getCurrentAccount(), 1, X1));
                    } else {
                        z2 = true;
                    }
                    if (y != null && str != null) {
                        kj4.H(zw1Var.getCurrentAccount());
                        new File(str).renameTo(kj4.L(y, "mp4", z2, z2));
                    } else if (x2 != null && fileLocationArr2[0] != null) {
                        kj4.H(zw1Var.getCurrentAccount());
                        File L2 = kj4.L(x2, null, true, true);
                        kj4.H(zw1Var.getCurrentAccount());
                        kj4.L(fileLocationArr2[0], null, true, true).renameTo(L2);
                    }
                    zw1Var.getMessagesController().U0(X1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(X1);
                    zw1Var.getMessagesStorage().q1(arrayList6, null, false, true);
                    TLRPC.UserFull Y1 = zw1Var.getMessagesController().Y1(j);
                    Y1.profile_photo = tL_photos_photo.photo;
                    zw1Var.getMessagesStorage().p2(Y1, false);
                    d51.b0(zw1Var).V(Collections.singletonList(X1), cm.V2(on6.M0(2131754204, null)), cm.Q2(on6.M0(2131754205, null), -1, 0, new wp0(j, zw1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                f6c f6cVar = (f6c) obj4;
                or9 or9Var = new or9(activity, f6cVar, this.b, (byte[]) obj3);
                or9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                or9Var.t1 = new zjd((zw1) obj2, activity, f6cVar, (ug7) obj, (byte) 14);
                or9Var.show();
                return;
            case 5:
                khc khcVar = (khc) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                g50 g50Var = (g50) obj;
                khcVar.getMessagesController().k4(tL_messages_savedDialogs.users, false);
                khcVar.getMessagesController().d4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                khcVar.u(j3, arrayList7, (cu6) obj2, false, 2, -1);
                long j4 = -j3;
                khcVar.getMessagesStorage().G1(khcVar.getConnectionsManager().getCurrentTime(), j4, (List) khcVar.a.f(j3), true);
                khcVar.getMessagesStorage().n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(gl3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    sr7 messagesStorage = khcVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new xp7(messagesStorage, j5, longValue2, (byte) 2));
                    khcVar.s(j3, longValue2);
                }
                if (g50Var != null) {
                    g50Var.run();
                    return;
                }
                return;
            default:
                final ekc ekcVar = (ekc) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final y56 y56Var = (y56) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c8Var.setVisibility(0);
                if (z3) {
                    i = 2131743434;
                } else {
                    i = 2131753712;
                }
                c8Var.setText(on6.M0(i, null));
                final long j6 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        ekc ekcVar2 = ekc.this;
                        int i7 = ekcVar2.e;
                        y56Var.v();
                        boolean z4 = z3;
                        TLRPC.User user2 = user;
                        if (!z4) {
                            ep7.s1(i7).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                        tL_channels_editBanned.participant = ep7.n1(user2);
                        tL_channels_editBanned.channel = ep7.i1(chat);
                        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tL_channels_editBanned, new u2a(ekcVar2, (byte) 17));
                    }
                });
                return;
        }
    }

    public u17(khc khcVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, cu6 cu6Var, HashSet hashSet, g50 g50Var) {
        this.a = (byte) 5;
        this.c = khcVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = cu6Var;
        this.e = hashSet;
        this.n = g50Var;
    }

    public u17(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public u17(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public u17(TLRPC.TL_error tL_error, zw1 zw1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = zw1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
