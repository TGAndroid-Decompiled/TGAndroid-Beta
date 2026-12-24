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
import org.telegram.tlgen.TLMethod_channels_editBanned;
import org.telegram.tlgen.TLMethod_phone_getGroupCallChainBlocks;
public final class ax6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ax6(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TLMethod_phone_getGroupCallChainBlocks tLMethod_phone_getGroupCallChainBlocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = tLMethod_phone_getGroupCallChainBlocks;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    @Override
    public final void run() {
        uz6 uz6Var;
        boolean z;
        Runnable runnable;
        TLRPC.VideoSize z2;
        boolean z3;
        final boolean z4;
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
                uz6 uz6Var2 = (uz6) obj6;
                s5c s5cVar = (s5c) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                kp6 kp6Var = (kp6) obj2;
                Runnable runnable2 = (Runnable) obj;
                s5c.a((r5c) obj5);
                r5c d = s5c.d(s5cVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = uz6Var2.getMessagesStorage().b;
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
                                TLdeserialize.readAttachPath(byteBufferValue, uz6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList3 = (ArrayList) kp6Var.f(longValue);
                                kp6Var.l(longValue);
                                if (arrayList3 != null) {
                                    z = false;
                                    fc7 fc7Var = new fc7(uz6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(fc7Var);
                                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                        fc7 fc7Var2 = (fc7) arrayList3.get(i3);
                                        fc7Var2.C = fc7Var;
                                        fc7Var2.m();
                                        fc7Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader = fc7Var2.k.reply_to;
                                        messageReplyHeader.flags |= 16;
                                        messageReplyHeader.reply_to_msg_id = fc7Var.P1();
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
                            if (kp6Var.m() != 0) {
                                int i5 = i4;
                                while (i5 < kp6Var.m()) {
                                    ArrayList arrayList4 = (ArrayList) kp6Var.n(i5);
                                    int i6 = i4;
                                    while (i6 < arrayList4.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = ((fc7) arrayList4.get(i6)).k.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            uz6Var = uz6Var2;
                                            messageReplyHeader2.reply_to_random_id = 0L;
                                        } else {
                                            uz6Var = uz6Var2;
                                        }
                                        i6++;
                                        uz6Var2 = uz6Var;
                                    }
                                    i5++;
                                    i4 = 0;
                                }
                            }
                            s5c.a(d);
                            bm.g3(new ph7(uz6Var2, s5c.d(s5cVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                return;
                            }
                            return;
                        }
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TLMethod_phone_getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                return;
            case 2:
                a06 a06Var = (a06) obj6;
                ((de) obj5).b(400L);
                a06.C0((Context) obj4, a06Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, a06Var.H0);
                return;
            case 3:
                zv1 zv1Var = (zv1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize y = uf4.y(arrayList5, 150, false, null, false);
                    TLRPC.PhotoSize y2 = uf4.y(arrayList5, 800, false, null, false);
                    if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                        z2 = null;
                    } else {
                        z2 = uf4.z(1000, tL_photos_photo.photo.video_sizes);
                    }
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    Z1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y != null && fileLocationArr[0] != null) {
                        uf4.I(zv1Var.getCurrentAccount());
                        File M = uf4.M(y, null, true, true);
                        uf4.I(zv1Var.getCurrentAccount());
                        uf4.M(fileLocationArr[0], null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String l = nu9.l(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        String l2 = nu9.l(sb2, y.location.local_id, "@50_50");
                        z3 = true;
                        fu5.z().P(l, l2, gu5.m(zv1Var.getCurrentAccount(), 1, Z1));
                    } else {
                        z3 = true;
                    }
                    if (z2 != null && str != null) {
                        uf4.I(zv1Var.getCurrentAccount());
                        new File(str).renameTo(uf4.M(z2, "mp4", z3, z3));
                    } else if (y2 != null && fileLocationArr2[0] != null) {
                        uf4.I(zv1Var.getCurrentAccount());
                        File M2 = uf4.M(y2, null, true, true);
                        uf4.I(zv1Var.getCurrentAccount());
                        uf4.M(fileLocationArr2[0], null, true, true).renameTo(M2);
                    }
                    zv1Var.getMessagesController().U0(Z1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(Z1);
                    zv1Var.getMessagesStorage().q1(arrayList6, null, false, true);
                    TLRPC.UserFull a2 = zv1Var.getMessagesController().a2(j);
                    a2.profile_photo = tL_photos_photo.photo;
                    zv1Var.getMessagesStorage().p2(a2, false);
                    j41.b0(zv1Var).V(Collections.singletonList(Z1), bm.W2(wi6.M0(2131754204, null)), bm.R2(wi6.M0(2131754205, null), -1, 0, new ep0(j, zv1Var), null), null).j();
                    return;
                }
                return;
            case 4:
                Activity activity = (Activity) obj5;
                k0c k0cVar = (k0c) obj4;
                mm9 mm9Var = new mm9(activity, k0cVar, this.b, (byte[]) obj3);
                mm9Var.E0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                mm9Var.q1 = new yja((zv1) obj2, activity, k0cVar, (fc7) obj, false, (byte) 14);
                mm9Var.show();
                return;
            case 5:
                sbc sbcVar = (sbc) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                w40 w40Var = (w40) obj;
                sbcVar.getMessagesController().m4(tL_messages_savedDialogs.users, false);
                sbcVar.getMessagesController().f4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                sbcVar.v(j3, arrayList7, (kp6) obj2, false, 2, -1);
                long j4 = -j3;
                sbcVar.getMessagesStorage().G1(sbcVar.getConnectionsManager().getCurrentTime(), j4, (List) sbcVar.a.f(j3), true);
                sbcVar.getMessagesStorage().n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i2 < size) {
                    Object obj7 = arrayList7.get(i2);
                    i2++;
                    hashSet.remove(Long.valueOf(qi3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    en7 messagesStorage = sbcVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.b(new il7(messagesStorage, j5, longValue2, (byte) 2));
                    sbcVar.t(j3, longValue2);
                }
                if (w40Var != null) {
                    w40Var.run();
                    return;
                }
                return;
            default:
                final kec kecVar = (kec) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                c8 c8Var = (c8) obj4;
                final g16 g16Var = (g16) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                if ((channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c8Var.setVisibility(0);
                if (z4) {
                    i = 2131743389;
                } else {
                    i = 2131753712;
                }
                c8Var.setText(wi6.M0(i, null));
                final long j6 = this.b;
                c8Var.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        kec kecVar2 = kec.this;
                        int i7 = kecVar2.e;
                        g16Var.v();
                        boolean z5 = z4;
                        TLRPC.User user2 = user;
                        if (!z5) {
                            pk7.u1(i7).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLMethod_channels_editBanned tLMethod_channels_editBanned = new TLMethod_channels_editBanned();
                        tLMethod_channels_editBanned.participant = pk7.p1(user2);
                        tLMethod_channels_editBanned.channel = pk7.i1(chat);
                        tLMethod_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i7).sendRequest(tLMethod_channels_editBanned, new mca(kecVar2, (byte) 15));
                    }
                });
                return;
        }
    }

    public ax6(sbc sbcVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, kp6 kp6Var, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 5;
        this.c = sbcVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = kp6Var;
        this.e = hashSet;
        this.n = w40Var;
    }

    public ax6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public ax6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public ax6(TLRPC.TL_error tL_error, zv1 zv1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = zv1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
